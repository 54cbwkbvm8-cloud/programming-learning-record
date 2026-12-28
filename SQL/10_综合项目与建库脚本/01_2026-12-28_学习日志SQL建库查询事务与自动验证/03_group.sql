SELECT subject_id, COUNT(*) AS n, SUM(minutes) AS total
FROM study_log
GROUP BY subject_id
HAVING SUM(minutes) >= 20
ORDER BY total DESC, subject_id ASC;

-- ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
-- -- ============================================================================
-- -- 文件名：03_group.sql（原附件名为 03_group.SQL，入库规范为小写 .sql）
-- -- 适用方言：标准 SQL（兼容 SQLite、MySQL、PostgreSQL）
-- -- 前置依赖：需先执行 01_seed.sql 建立并初始化 study_log 表。
-- -- 本文件作用：按科目编号 subject_id 分组，统计每门科目的打卡次数 n 和总时长 total，
-- --   只保留总时长 >= 20 分钟的科目，并按总时长降序展示。
-- -- 修复说明：
-- --   1. 删除原第 4 行 GROUP BY subject_id 后多余的分号 ;（原分号把 HAVING 与 ORDER BY 截断报错）；
-- --   2. 修复原第 6 行把列名 minutes 拼错成 mintues 导致的“列不存在”错误。
-- -- 逻辑执行顺序：FROM -> GROUP BY -> HAVING -> SELECT -> ORDER BY。
-- -- ============================================================================
--
-- -- SELECT（逻辑第 4 步）决定最终输出的 3 列：
-- --   subject_id：分组依据列（每组一个唯一的科目编号）；
-- --   COUNT(*) AS n：聚合函数 COUNT(*) 统计该分组内一共有多少行记录（含 minutes = 0 的行），并用 AS 起别名为 n；
-- --   SUM(minutes) AS total：聚合函数 SUM() 把该分组内所有行的 minutes 相加，起别名为 total（总分钟数）。
-- -- 规范提醒：在 MySQL 严格模式（ONLY_FULL_GROUP_BY）下，SELECT 中出现的普通列必须全部写在 GROUP BY 中。
-- SELECT subject_id, COUNT(*) AS n, SUM(minutes) AS total
-- -- FROM（逻辑第 1 步）从 study_log 表读取全部 4 条学习记录。
-- FROM study_log
-- -- GROUP BY（逻辑第 2 步）把 subject_id 值相同的行归并到同一组中：
-- --   组 1（subject_id = 1）：包含记录 101(30分) 和 103(45分) -> 共 2 条，合计 75 分钟；
-- --   组 2（subject_id = 2）：包含记录 102(20分) 和 104(0分) -> 共 2 条，合计 20 分钟。
-- -- 注意：科目 3（Python）在 study_log 表里没有任何记录，所以单表分组查询中不会出现科目 3。
-- -- 原文件在此行末尾误加了分号 ;，把后面的 HAVING 和 ORDER BY 截断成语法错误，现已删除。
-- GROUP BY subject_id
-- -- HAVING（逻辑第 3 步）专门用来对“分组聚合之后的结果”进行条件过滤（WHERE 只能过滤分组前的单行，不能直接写 SUM()）。
-- -- SUM(minutes) >= 20 表示只保留总学习时长大于等于 20 分钟的科目分组（组 1 合计 75、组 2 合计 20，均满足条件保留）。
-- -- 原文件此处把列名 minutes 错拼成 mintues，会导致数据库报 no such column / Unknown column 错误，现已修正。
-- HAVING SUM(minutes) >= 20
-- -- ORDER BY（逻辑第 5 步）对最终结果按总时长 total 降序（DESC）排列；若两门科目总时长相同，再按 subject_id 升序（ASC）排。
-- -- 注意：ORDER BY 执行在 SELECT 之后，因此可以直接使用 SELECT 里定义的列别名 total。
-- -- 末尾分号 ; 结束整条分组汇总查询。
-- ORDER BY total DESC, subject_id ASC;
