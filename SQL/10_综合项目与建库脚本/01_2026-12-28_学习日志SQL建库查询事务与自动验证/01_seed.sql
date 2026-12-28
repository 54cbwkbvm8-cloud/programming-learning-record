DROP TABLE IF EXISTS study_log;

DROP TABLE IF EXISTS subject;

CREATE TABLE subject (
    id INT PRIMARY KEY,
    name VARCHAR(32) NOT NULL UNIQUE
);

CREATE TABLE study_log (
    id INT PRIMARY KEY,
    subject_id INT NOT NULL,
    minutes INT NOT NULL CHECK (minutes >= 0),
    FOREIGN KEY (subject_id) REFERENCES subject (id)
);

INSERT INTO subject (id, name)
VALUES
    (1, 'Java'),
    (2, 'SQL'),
    (3, 'Python');

INSERT INTO study_log (id, subject_id, minutes)
VALUES
    (101, 1, 30),
    (102, 2, 20),
    (103, 1, 45),
    (104, 2, 0);

-- ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
-- -- ============================================================================
-- -- 文件名：01_seed.sql
-- -- 适用方言：标准 SQL（兼容 SQLite、MySQL、PostgreSQL）
-- -- 本文件作用：创建“学习日志”案例的两张核心数据表（subject 科目表、study_log 学习记录表）
-- --   并插入初始样例数据，供后续 02～06 号查询、分组、事务、连接与报表脚本及 check_report.py 共同使用。
-- -- 修复说明：
-- --   1. 在顶部补加按外键依赖顺序（先子表后父表）的 DROP TABLE IF EXISTS，确保脚本可重复安全执行（幂等）；
-- --   2. 将 study_log.minutes 的检查约束从 CHECK (minutes > 0) 修复为 CHECK (minutes >= 0)，
-- --      以允许合法的 0 分钟记录 (104, 2, 0) 及自动化测试中的 (106, 3, 0)；
-- --   3. 为 INSERT INTO study_log 显式补全目标列名 (id, subject_id, minutes)；
-- --   4. 修复原第 23 行把逗号 , 误写成结束分号 ; 导致第 25 行 (104, 2, 0) 变成语法错误的缺陷。
-- -- ============================================================================
--
-- -- DROP TABLE IF EXISTS 表示“如果这张表已经存在就先删除它，不存在也不报错”。
-- -- 为什么必须先删 study_log（子表），再删 subject（父表）？
-- -- 因为 study_log 通过外键引用了 subject 的 id；在开启外键检查时，若先删父表 subject 会因被子表引用而被数据库拒绝！
-- -- 末尾分号 ; 表示这条 DDL（数据定义语言）语句结束。
-- DROP TABLE IF EXISTS study_log;
--
-- -- 子表删除完毕后，再安全删除可能残留的父表 subject，保证每次重跑本脚本都能从干净状态开始。
-- DROP TABLE IF EXISTS subject;
--
-- -- CREATE TABLE（创建表）用于定义一张新的二维数据表结构；subject（英语意为“科目”）是父表表名。
-- -- 左圆括号 ( 表示开始列举这张表包含的所有列和约束；注意：建表顺序与删表相反，必须先建父表再建子表。
-- CREATE TABLE subject (
--     -- id 是科目编号列；INT（整数类型）保存整数。
--     -- PRIMARY KEY（主键约束）规定 id 既不能为 NULL（空），也不能重复，用来唯一标识每一门科目。
--     -- 末尾逗号 , 用于分隔下一列定义。
--     id INT PRIMARY KEY,
--     -- name 是科目名称列；VARCHAR(32) 表示最多存放 32 个字符的可变长度字符串。
--     -- NOT NULL 表示必填（禁止为空）；UNIQUE（唯一约束）保证不会出现两门同名的科目（例如重复插入两个 'Java'）。
--     -- 这是表内最后一个定义项，因此末尾不加逗号（初学者常见错误：最后一列多加逗号导致语法报错）。
--     name VARCHAR(32) NOT NULL UNIQUE
-- -- 右圆括号 ) 结束 subject 表的结构定义，分号 ; 结束整条 CREATE TABLE 语句。
-- );
--
-- -- 创建第二张表 study_log（学习日志表，子表），用于记录每一次具体学习了哪门科目以及学了多少分钟。
-- -- 左圆括号 ( 表示开始定义列与表级约束。
-- CREATE TABLE study_log (
--     -- id 是每条学习记录的唯一编号，INT 类型，PRIMARY KEY 主键约束保证记录编号唯一且非空。
--     id INT PRIMARY KEY,
--     -- subject_id 是外键列，用来记录这条学习日志属于 subject 表里的哪一门科目；NOT NULL 要求每条记录必须归属一个科目。
--     subject_id INT NOT NULL,
--     -- minutes（分钟数）保存本次学习时长；NOT NULL 禁止为空。
--     -- CHECK (minutes >= 0) 是“检查约束”，数据库在每次 INSERT 或 UPDATE 时自动检验 minutes 必须大于等于 0（拒绝负数）。
--     -- 原脚本误写为 CHECK (minutes > 0)，把合法的 0 分钟打卡记录 (104, 2, 0) 拦截报错，已修正为 >= 0。
--     minutes INT NOT NULL CHECK (minutes >= 0),
--     -- FOREIGN KEY (subject_id) REFERENCES subject (id) 是“外键约束”（参照完整性约束）：
--     -- 规定 study_log.subject_id 里填的编号，必须在 subject.id 中真实存在（例如不能插入不存在的科目 999）。
--     -- 提示：在 SQLite 中默认关闭外键校验，测试时需先执行 PRAGMA foreign_keys = ON; 才会强制生效。
--     FOREIGN KEY (subject_id) REFERENCES subject (id)
-- -- 右圆括号 ) 结束 study_log 表定义，分号 ; 结束建表语句。
-- );
--
-- -- INSERT INTO（向……插入数据）是 DML（数据操作语言）语句，用于向 subject 表写入初始科目行。
-- -- 括号内显式列出 (id, name)，明确指定后面每个值分别对应哪一列，避免受表结构列顺序变化影响。
-- INSERT INTO subject (id, name)
-- -- VALUES（值列表）后面紧跟要插入的一行或多行记录，每行用圆括号括起来，行与行之间用英文逗号 , 分隔。
-- VALUES
--     -- 插入第 1 门科目：编号 1，名称 'Java'（SQL 中字符串字面量统一用英文单引号 ' 包裹）；逗号表示后面还有下一行。
--     (1, 'Java'),
--     -- 插入第 2 门科目：编号 2，名称 'SQL'；逗号表示后面还有下一行。
--     (2, 'SQL'),
--     -- 插入第 3 门科目：编号 3，名称 'Python'（本科目刻意不插学习记录，专门用于后续测试 LEFT JOIN 和空分组 0 统计）。
--     -- 这是最后一行数据，因此用分号 ; 结束整条 INSERT 语句。
--     (3, 'Python');
--
-- -- 向子表 study_log 批量插入 4 条学习记录；显式列出 (id, subject_id, minutes) 提高清晰度与安全性。
-- -- 注意：必须先插入父表 subject，再插入子表 study_log，否则外键引用校验会失败。
-- INSERT INTO study_log (id, subject_id, minutes)
-- -- VALUES 引入 4 条初始学习日志记录。
-- VALUES
--     -- 记录 101：科目 1（Java），学习 30 分钟；末尾逗号 , 连接下一条记录。
--     (101, 1, 30),
--     -- 记录 102：科目 2（SQL），学习 20 分钟（正好处于 >= 20 与 > 20 的边界值，后续用于边界对比测试）。
--     (102, 2, 20),
--     -- 记录 103：科目 1（Java），学习 45 分钟。
--     -- 原脚本此处把逗号 , 误写成了分号 ;，导致下一行 (104, 2, 0); 脱离 INSERT 语句而触发语法错误！现已改为逗号。
--     (103, 1, 45),
--     -- 记录 104：科目 2（SQL），学习 0 分钟（用于测试 CHECK >= 0、WHERE minutes > 0 过滤及事务 UPDATE 目标行）。
--     -- 末尾分号 ; 正式结束这条批量插入语句。
--     (104, 2, 0);
