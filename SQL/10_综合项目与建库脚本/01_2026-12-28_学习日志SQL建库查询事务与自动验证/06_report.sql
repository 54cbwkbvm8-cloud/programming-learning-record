SELECT s.id, s.name, COUNT(l.id) AS n, COALESCE(SUM(l.minutes), 0) AS total
FROM subject AS s
    LEFT JOIN study_log AS l ON l.subject_id = s.id
GROUP BY s.id, s.name
ORDER BY total DESC, s.id ASC;

-- ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
-- -- ============================================================================
-- -- 文件名：06_report.sql
-- -- 适用方言：标准 SQL（兼容 SQLite、MySQL、PostgreSQL）
-- -- 前置依赖：需先执行 01_seed.sql 建立并初始化 subject 和 study_log 两张表；本脚本同时被 check_report.py 自动验证。
-- -- 本文件作用：生成完整的“全科目学习统计报表”——即使某门科目从未学过（如 Python），也要显示在报表中，
-- --   且打卡次数显示为 0（而非错数成 1）、总时长显示为 0（而非 NULL），按总时长降序、同分按科目编号升序排列。
-- -- 修复说明：原文件第 7 行末尾缺少语句结束分号 ;，已补齐以符合完整 SQL 脚本规范并兼容 CLI 多脚本拼接执行。
-- -- 逻辑执行顺序：FROM -> LEFT JOIN / ON -> GROUP BY -> SELECT -> ORDER BY。
-- -- ============================================================================
--
-- -- SELECT（逻辑第 4 步）指定最终汇总报表要展示的 4 列，是全套 SQL 中最核心的“空值安全统计”写法：
-- SELECT
--     -- s.id：科目编号（来自主表 subject 别名 s），末尾逗号分隔下一列。
--     s.id,
--     -- s.name：科目名称（来自主表 subject 别名 s），末尾逗号分隔下一列。
--     s.name,
--     -- COUNT(l.id) AS n：统计右表非空主键 l.id 的个数，起别名为 n（有效打卡次数）。
--     -- 【核心易错点！】这里必须写 COUNT(l.id)，绝不能写成 COUNT(*)！
--     -- 原因：Python 左连接后会保留 1 行 (3, 'Python', NULL, NULL)；
--     --   COUNT(*) 会数“总行数”，把 Python 错统计成 1 次打卡！
--     --   COUNT(l.id) 会自动跳过 l.id 为 NULL 的行，因此能准确统计出 Python 打卡次数为 0！
--     COUNT(l.id) AS n,
--     -- COALESCE(SUM(l.minutes), 0) AS total：计算该科目的总学习分钟数，起别名为 total。
--     -- 【核心易错点！】Python 组里所有行的 l.minutes 都是 NULL，此时 SUM(l.minutes) 的返回值不是 0，而是 NULL！
--     -- COALESCE(值1, 值2, ...) 是标准 SQL 函数，意思是“从左往右返回第一个不是 NULL 的值”：
--     --   当 SUM(l.minutes) 是正常数字（如 75、20）时直接返回该数字；当它是 NULL（如 Python 或空日志表）时，自动兜底返回 0！
--     -- 相比 MySQL 专属的 IFNULL()，COALESCE() 是 SQL 标准函数，在 SQLite、MySQL、PostgreSQL 中全部通用。
--     COALESCE(SUM(l.minutes), 0) AS total
-- -- FROM（逻辑第 1 步）以全部科目表 subject（别名 s）为主表，保证“一门科目都不能漏”。
-- FROM subject AS s
--     -- LEFT JOIN（逻辑第 2 步）左连接学习日志表 study_log（别名 l），按 l.subject_id = s.id 配对；
--     -- 没有学习记录的科目（Python）保留在结果中，右表列填 NULL，交给上面的 COUNT(l.id) 和 COALESCE 处理。
--     LEFT JOIN study_log AS l ON l.subject_id = s.id
-- -- GROUP BY（逻辑第 3 步）按 s.id 和 s.name 共同分组，把每门科目的多条记录合并成 1 行汇总数据。
-- -- 为什么要把 s.name 也放进 GROUP BY？
-- -- 虽然 s.id 是主键已经唯一确定了 s.name，但写全 GROUP BY s.id, s.name 可以同时严格通过 MySQL ONLY_FULL_GROUP_BY、PostgreSQL 与 SQLite 的所有检查！
-- GROUP BY s.id, s.name
-- -- ORDER BY（逻辑第 5 步）按总学习时长 total 降序（DESC，学得最多的排最前）；
-- -- 当两门科目总时长打平（例如 check_report.py 的 tie 测试中 Java 与 SQL 同为 75 分钟）时，按 s.id 升序（ASC）决定先后，保证排序完全稳定！
-- -- 末尾补齐分号 ; 正式结束这条查询语句（原文件漏写此分号）。
-- ORDER BY total DESC, s.id ASC;
