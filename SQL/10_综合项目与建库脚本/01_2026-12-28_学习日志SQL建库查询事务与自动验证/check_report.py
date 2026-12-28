import sqlite3
from pathlib import Path


def run_checks() -> None:
    base = Path(__file__).resolve().parent
    seed_file = base / "01_seed.sql"
    schema_file = next(
        (
            base / name
            for name in ("00_schema.sql", "02_schema.sql", "schema.sql")
            if (base / name).exists()
        ),
        None,
    )
    if schema_file is None:
        schema_file = next(
            (
                p
                for p in sorted(base.glob("*.sql"))
                if "CREATE TABLE" in p.read_text(encoding="utf-8").upper()
            ),
            None,
        )
    if schema_file is None:
        raise FileNotFoundError(f"未在 {base} 中找到包含 CREATE TABLE 的建表脚本")

    schema_sql = schema_file.read_text(encoding="utf-8")
    seed_sql = seed_file.read_text(encoding="utf-8")
    report_sql = (base / "06_report.sql").read_text(encoding="utf-8")

    expected = [(1, "Java", 2, 75), (2, "SQL", 2, 20), (3, "Python", 0, 0)]
    cases = [
        ("base", "", expected),
        ("empty", "DELETE FROM study_log", [(i, k, 0, 0) for i, k, _, _ in expected]),
        (
            "tie",
            "INSERT INTO study_log (id, subject_id, minutes) VALUES (105, 2, 55)",
            [expected[0], (2, "SQL", 3, 75), expected[2]],
        ),
        (
            "zero",
            "INSERT INTO study_log (id, subject_id, minutes) VALUES (106, 3, 0)",
            expected[:2] + [(3, "Python", 1, 0)],
        ),
    ]

    for name, change, want in cases:
        db = sqlite3.connect(":memory:")
        try:
            db.execute("PRAGMA foreign_keys = ON")
            if schema_file != seed_file:
                db.executescript(schema_sql)
            db.executescript(seed_sql)
            if change:
                db.execute(change)
            got = db.execute(report_sql).fetchall()
            if got != want:
                raise AssertionError((name, got, want))
            print(name, "OK")
        finally:
            db.close()

    print("4/4")


if __name__ == "__main__":
    run_checks()

# ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
# # ============================================================================
# # 文件名：check_report.py
# # 运行环境：Python 3（仅使用内置标准库 sqlite3 与 pathlib，无需安装第三方包）
# # 前置依赖：同目录下需存在 01_seed.sql 和 06_report.sql（若另拆了独立建表文件如 00_schema.sql 也能自动识别）。
# # 本文件作用：使用 SQLite 内存数据库（:memory:）自动运行 4 组回归测试用例（base / empty / tie / zero），
# #   验证 06_report.sql 在基础数据、空日志表、同分并列排序和 0 分钟打卡四种场景下输出是否全部精确符合预期。
# # 修复说明：
# #   1. 修复当建表语句就在 01_seed.sql 中时，原脚本将 schema_file 也匹配到 01_seed.sql 并连续执行两遍导致报错的缺陷；
# #   2. 当找不到包含 CREATE TABLE 的脚本时，抛出带清晰中文提示的 FileNotFoundError，取代晦涩的 StopIteration；
# #   3. 使用 try ... finally 包裹数据库操作，保证任意用例失败抛异常时也能安全关闭连接（避免资源泄漏）；
# #   4. 封装为 run_checks() 并加上 if __name__ == "__main__": 入口保护，且测试用例 INSERT 补全显式列名。
# # ============================================================================
#
# # import（导入）Python 内置的 sqlite3 模块，无需单独安装即可在内存中直接创建和运行 SQLite 关系型数据库。
# import sqlite3
#
# # from pathlib import Path 表示从内置路径处理库 pathlib 中导入 Path 类，
# # 用它拼接和读取文件路径时会自动适配 macOS / Linux / Windows 斜杠差异，比手拼字符串路径安全得多。
# from pathlib import Path
#
#
# # def（define 的缩写）用来定义一个函数；run_checks 是函数名（运行全部检查）；
# # -> None 是类型提示（Type Hint），告诉读者这个函数执行检查并打印结果，不返回具体数值；冒号 : 表示函数体开始。
# def run_checks() -> None:
#     # Path(__file__) 获取当前正在执行的 check_report.py 文件的路径；
#     # .resolve() 把它解析成真实绝对路径；.parent 取出它所在的“父目录”存到变量 base 中。
#     # 好处：不管你在终端的哪个目录执行 python3 .../check_report.py，都能精准找到同目录下的 SQL 文件！
#     base = Path(__file__).resolve().parent
#
#     # 用斜杠 / 运算符（Path 对象重载了 / 来拼接子路径）指向同目录下的初始化脚本 01_seed.sql，存入变量 seed_file。
#     seed_file = base / "01_seed.sql"
#
#     # 查找可能存在的“独立建表文件”：使用内置函数 next(生成器, 默认值 None)。
#     # 逻辑：按顺序检查 00_schema.sql、02_schema.sql、schema.sql 是否真实存在（.exists()），
#     # 如果找到第一个存在的文件就返回它的 Path 对象；如果三个都不存在，就返回默认值 None（空值）。
#     schema_file = next(
#         # 括号内是一个生成器表达式：逐个遍历候选文件名，过滤出磁盘上确实存在的文件路径。
#         (
#             # 把目录 base 与候选文件名 name 拼成完整文件路径。
#             base / name
#             # 遍历三个常见的独立建表脚本命名约定（元组 tuple）。
#             for name in ("00_schema.sql", "02_schema.sql", "schema.sql")
#             # 条件筛选：只有文件真实存在时才产出该路径。
#             if (base / name).exists()
#         # 生成器表达式结束。
#         ),
#         # 第二个参数 None 是兜底默认值，避免找不到独立建表文件时直接抛出 StopIteration 异常。
#         None,
#     # next() 函数调用结束，结果赋给 schema_file。
#     )
#
#     # 如果上面没找到独立建表文件（is None 是 Python 判断空值的标准写法，比 == None 更规范），
#     # 就改为扫描同目录下所有 .sql 文件，寻找第一个正文里包含 "CREATE TABLE" 的文件（本套件中会匹配到 01_seed.sql）。
#     if schema_file is None:
#         # 再次使用 next(..., None) 兜底查找，防止目录里根本没有建表脚本时报错信息晦涩难懂。
#         schema_file = next(
#             # 生成器表达式：按文件名排序（sorted）遍历所有以 .sql 结尾的文件。
#             (
#                 # 产出匹配到的文件路径 p。
#                 p
#                 # base.glob("*.sql") 查找当前目录所有 .sql 文件；sorted() 保证不同操作系统下扫描顺序一致。
#                 for p in sorted(base.glob("*.sql"))
#                 # 以 UTF-8 编码读取全文并转成全大写（.upper()），检查是否包含 "CREATE TABLE" 建表关键字。
#                 if "CREATE TABLE" in p.read_text(encoding="utf-8").upper()
#             # 生成器表达式结束。
#             ),
#             # 如果所有 .sql 文件里都没有 CREATE TABLE，返回 None。
#             None,
#         # next() 调用结束。
#         )
#
#     # 防御性检查：如果经过两轮查找 schema_file 仍然是 None，说明缺少必需的建表脚本，无法继续测试。
#     if schema_file is None:
#         # raise（主动抛出异常）抛出 FileNotFoundError（文件未找到错误），并用 f-string（f"..."）把目录路径嵌入清晰提示中。
#         raise FileNotFoundError(f"未在 {base} 中找到包含 CREATE TABLE 的建表脚本")
#
#     # 读取建表脚本全文（UTF-8 编码，防止中文注释在部分系统默认编码下乱码），存为字符串 schema_sql。
#     schema_sql = schema_file.read_text(encoding="utf-8")
#
#     # 读取初始化数据脚本 01_seed.sql 全文，存为字符串 seed_sql。
#     seed_sql = seed_file.read_text(encoding="utf-8")
#
#     # 读取待测试的核心报表查询脚本 06_report.sql 全文，存为字符串 report_sql。
#     report_sql = (base / "06_report.sql").read_text(encoding="utf-8")
#
#     # 定义基础数据下的预期结果列表 expected：每个元组代表报表中的一行 (科目id, 科目名, 打卡次数n, 总时长total)。
#     # 顺序要求：按总时长降序（75 > 20 > 0），Java 2 次 75 分、SQL 2 次 20 分（含 0 分那次）、Python 0 次 0 分。
#     expected = [(1, "Java", 2, 75), (2, "SQL", 2, 20), (3, "Python", 0, 0)]
#
#     # 定义 4 组自动化测试用例列表 cases；每项是一个三元组：(用例名称, 额外变更SQL, 预期查询结果列表)。
#     cases = [
#         # 用例 1（base）：不执行额外变更（空字符串 ""），直接验证初始数据下的基础报表结果。
#         ("base", "", expected),
#         # 用例 2（empty）：先执行 DELETE FROM study_log 清空全部学习日志，验证空日志表时 3 门科目依然全部保留且次数与时长都为 0（而非 NULL）！
#         # 右边使用了列表推导式 [(i, k, 0, 0) for i, k, _, _ in expected]，复用每门科目的 id 和 name，把统计列统一置 0。
#         ("empty", "DELETE FROM study_log", [(i, k, 0, 0) for i, k, _, _ in expected]),
#         # 用例 3（tie，平局/并列测试）：给科目 2（SQL）再加 55 分钟，使其总时长达到 20 + 55 = 75，与 Java（75）打平！
#         (
#             # 用例名称字符串 "tie"。
#             "tie",
#             # 插入记录 105（显式写出列名更规范），使 SQL 科目变成 3 次打卡、总时长 75 分钟。
#             "INSERT INTO study_log (id, subject_id, minutes) VALUES (105, 2, 55)",
#             # 预期结果：Java (id=1, 75) 仍排在 SQL (id=2, 75) 前面，精准验证 ORDER BY total DESC, s.id ASC 的次级排序生效！
#             [expected[0], (2, "SQL", 3, 75), expected[2]],
#         # 第 3 组用例元组结束。
#         ),
#         # 用例 4（zero，0 分钟边界测试）：给原本无记录的科目 3（Python）插入 1 条 0 分钟记录 (106, 3, 0)。
#         (
#             # 用例名称字符串 "zero"。
#             "zero",
#             # 显式列名插入 0 分钟打卡，同时验证了 CHECK (minutes >= 0) 约束允许 0 分钟！
#             "INSERT INTO study_log (id, subject_id, minutes) VALUES (106, 3, 0)",
#             # 预期结果：Python 计数 n 变成 1（说明 COUNT(l.id) 统计了真实存在的 0 分钟行），总时长仍为 0！
#             expected[:2] + [(3, "Python", 1, 0)],
#         # 第 4 组用例元组结束。
#         ),
#     # 全部 4 组测试用例列表定义结束。
#     ]
#
#     # for 循环依次取出每组用例的名称 name、变更语句 change 和预期结果 want，在全新的隔离内存库中独立运行测试。
#     for name, change, want in cases:
#         # sqlite3.connect(":memory:") 在计算机内存中创建一个全新的临时数据库：
#         # 特点是极快、彼此完全隔离、关闭后自动消失，绝不会在硬盘上残留临时 .db 文件，也不会污染真实数据库！
#         db = sqlite3.connect(":memory:")
#
#         # try ... finally 是资源安全保护结构：无论 try 里测试通过还是抛 AssertionError 失败，finally 里的 db.close() 都必定执行。
#         # 注意：Python sqlite3 的 with db: 只负责提交/回滚事务，并不会关闭连接，因此显式 try ... finally: db.close() 最安全！
#         try:
#             # 开启 SQLite 的外键约束强制检查（SQLite 默认关闭外键校验，测试时必须手动打开以防漏测外键错误）。
#             db.execute("PRAGMA foreign_keys = ON")
#
#             # 【关键修复点！】只有当 schema_file 与 seed_file 不是同一个文件时，才先单独执行建表脚本 schema_sql。
#             # 原代码没做这个判断，当建表语句就在 01_seed.sql 时会把 01_seed.sql 连续执行两遍，导致表已存在/主键冲突报错！
#             if schema_file != seed_file:
#                 # executescript() 可以一次性执行包含多条以分号分隔的 SQL 语句的完整脚本。
#                 db.executescript(schema_sql)
#
#             # 执行初始化脚本 01_seed.sql，建立表结构并写入 3 门科目与 4 条初始学习日志。
#             db.executescript(seed_sql)
#
#             # 如果当前测试用例包含额外的变更 SQL（非空字符串在 Python 布尔判断中为 True），就执行这条准备语句。
#             if change:
#                 # execute() 执行单条 SQL 语句（如清空日志表，或插入一条测试记录）。
#                 db.execute(change)
#
#             # 执行核心待测脚本 06_report.sql，并用 .fetchall() 一次性取出查询返回的全部行（格式为元组列表）存入 got。
#             got = db.execute(report_sql).fetchall()
#
#             # 断言比对：检查实际查到的结果 got 是否与预期结果 want 完全一致（包括行顺序、列值和数据类型）。
#             if got != want:
#                 # 如果不相等，主动抛出 AssertionError（断言失败错误），并附带用例名、实际值和预期值，方便立刻定位问题！
#                 raise AssertionError((name, got, want))
#
#             # 如果一致，在控制台打印当前用例通过提示（如 "base OK"）。
#             print(name, "OK")
#
#         # finally 分支无论是否发生异常都会执行，确保数据库连接被及时释放。
#         finally:
#             # 关闭当前用例对应的临时内存数据库连接，立即回收内存。
#             db.close()
#
#     # 4 组测试全部无异常通过后，打印总通过数 "4/4"，表示全部自动化回归测试通过！
#     print("4/4")
#
#
# # 这是 Python 脚本的标准主入口保护写法：
# # 当你直接运行 python3 check_report.py 时，特殊变量 __name__ 的值是 "__main__"，因此会自动调用 run_checks()；
# # 如果以后别的 Python 文件 import check_report 来复用函数，它就不会在导入瞬间意外直接跑测试。
# if __name__ == "__main__":
#     # 调用上面定义好的测试主函数。
#     run_checks()
