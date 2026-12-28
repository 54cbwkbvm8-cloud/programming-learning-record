SELECT * FROM study_log WHERE id = 104;

SELECT * FROM study_log WHERE id = 102;

SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
FROM study_log;

BEGIN;

UPDATE study_log SET minutes = 999 WHERE id = 104;

SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
FROM study_log;

DELETE FROM study_log WHERE id = 102;

SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
FROM study_log;

ROLLBACK;

SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
FROM study_log;

-- ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
-- -- ============================================================================
-- -- 文件名：04_rollback_sqlite.sql
-- -- 适用方言：SQLite（使用 BEGIN; 开启事务；同样兼容 PostgreSQL）
-- -- 方言对照说明：与 04_rollback.SQL（MySQL/标准 SQL 的 START TRANSACTION;）形成方言对照，
-- --   并把测试改动的数值加大到 999，让终端输出的数值跳变更加醒目直观。
-- -- 前置依赖：需先在同一 SQLite 会话中执行 01_seed.sql（例如：cat 01_seed.sql 04_rollback_sqlite.sql | sqlite3 :memory:）。
-- -- 本文件作用：在完全隔离的 SQLite 内存库中实测演示 BEGIN -> UPDATE -> DELETE -> ROLLBACK 全过程。
-- -- ============================================================================
--
-- -- ==================== 事务前准备：核对目标记录与基线汇总 ====================
-- -- 查看主键 id = 104 的初始记录内容（预期：(104, 2, 0)），养成“先查后改”的安全习惯。
-- SELECT * FROM study_log WHERE id = 104;
--
-- -- 查看主键 id = 102 的初始记录内容（预期：(102, 2, 20)），确认待删除目标准确无误。
-- SELECT * FROM study_log WHERE id = 102;
--
-- -- 查询事务开始前的总行数（row_cnt）和总学习分钟数（total_min），作为后续对比的原始基线。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 从 study_log 表计算基线，初始数据下预期结果：row_cnt = 4，total_min = 95。
-- FROM study_log;
--
-- -- ==================== 开启 SQLite 事务 ====================
-- -- BEGIN;（等价于 BEGIN TRANSACTION;）是 SQLite 开启显式事务的标准语法。
-- -- 从这一刻开始，后面所有 UPDATE / DELETE 变更都暂存在事务日志中，尚未真正永久落盘，随时可以 ROLLBACK 撤销。
-- BEGIN;
--
-- -- 将 id = 104 的学习分钟数从 0 临时改为一个很醒目的大数 999（总时长会立刻暴增 999）。
-- -- WHERE id = 104 严格限制只改这 1 行；若误删 WHERE 子句会把全表 4 行全部改成 999！
-- UPDATE study_log SET minutes = 999 WHERE id = 104;
--
-- -- 事务内第 1 次观测（UPDATE 后）：在同一事务连接里查询，能看到刚修改的临时数据。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 预期结果：row_cnt = 4，total_min = 1094（原 95 + 999 = 1094）。
-- FROM study_log;
--
-- -- 在同一个事务内继续执行删除操作：删掉 id = 102（minutes = 20）这条记录。
-- -- 因为还在 BEGIN 与 ROLLBACK 之间，这条删除同样处于“可后悔”的保护范围内。
-- DELETE FROM study_log WHERE id = 102;
--
-- -- 事务内第 2 次观测（DELETE 后）：验证记录数减少且总分钟数扣除了 20。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 预期结果：row_cnt = 3，total_min = 1074（1094 - 20 = 1074）。
-- FROM study_log;
--
-- -- ==================== 回滚事务：同时撤销 UPDATE 和 DELETE ====================
-- -- ROLLBACK; 通知 SQLite 引擎丢弃本事务中做的全部修改（包括把 104 改回 0，并把被删的 102 还原回来）。
-- -- 这体现了数据库事务 ACID 中的“原子性（Atomicity）”：要么全部生效（COMMIT），要么全部撤回（ROLLBACK）。
-- ROLLBACK;
--
-- -- 最终验收查询：在回滚完成后再次统计整张 study_log 表。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 预期结果：row_cnt = 4，total_min = 95，与事务开始前一模一样！
-- FROM study_log;
