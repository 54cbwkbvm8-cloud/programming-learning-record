SELECT id, minutes
FROM study_log
WHERE minutes > 20
ORDER BY minutes DESC, id ASC
LIMIT 3;

-- ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
-- -- ============================================================================
-- -- 文件名：02_detail_strict.sql（原附件名为 02_detail_strict.SQL，入库规范为小写 .sql）
-- -- 适用方言：标准 SQL（兼容 SQLite、MySQL、PostgreSQL）
-- -- 前置依赖：需先执行 01_seed.sql 建立并初始化 study_log 表。
-- -- 本文件作用：与 02_detail.sql 做边界对照，查询学习时长“严格大于 20 分钟”（不包含 20）的前 3 条记录。
-- -- 修复说明：原文件在 WHERE minutes > 20 后多写了一个分号 ;，把整条 SELECT 语句强行截断，
-- --   导致下一行 ORDER BY ... LIMIT 3; 变成非法孤立语句而报语法错误；本版本已删除多余分号并规范折行。
-- -- 逻辑执行顺序：FROM -> WHERE -> SELECT -> ORDER BY -> LIMIT。
-- -- ============================================================================
--
-- -- SELECT（逻辑第 3 步）指定输出 id（记录编号）和 minutes（学习分钟数）两列。
-- SELECT id, minutes
-- -- FROM（逻辑第 1 步）从 study_log 表读取全部 4 条学习日志作为查询数据源。
-- FROM study_log
-- -- WHERE（逻辑第 2 步）逐行筛选 minutes > 20（严格大于 20）的记录。
-- -- 与 02_detail.sql 的 >= 20 不同：这里 id = 102（minutes = 20）和 id = 104（minutes = 0）都会被淘汰，只剩 101 和 103。
-- -- 初学者常见错误：像原文件那样在 WHERE 子句末尾提前打分号 ;，会让数据库以为查询已经结束，后面的 ORDER BY 会直接语法报错！
-- WHERE minutes > 20
-- -- ORDER BY（逻辑第 4 步）按分钟数降序（DESC）排列，若分钟数相同则按 id 升序（ASC）打破并列，保证结果顺序确定。
-- ORDER BY minutes DESC, id ASC
-- -- LIMIT 3（逻辑第 5 步）最多返回前 3 行；当前满足条件的数据只有 2 行，因此返回 (103, 45) 和 (101, 30)，不会因为不足 3 行而报错。
-- -- 末尾分号 ; 是整条查询语句唯一且正确的结束标志。
-- LIMIT 3;
