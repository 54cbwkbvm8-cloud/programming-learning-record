SELECT * FROM study_log WHERE id = 104;

SELECT * FROM study_log WHERE id = 102;

SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
FROM study_log;

START TRANSACTION;

UPDATE study_log SET minutes = 5 WHERE id = 104;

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
-- -- 文件名：04_rollback.sql（原附件名为 04_rollback.SQL，入库规范为小写 .sql）
-- -- 适用方言：MySQL / PostgreSQL / 标准 SQL（使用 START TRANSACTION; 开启事务）
-- -- 方言对照提醒：SQLite 不支持 START TRANSACTION;，SQLite 专用版本见同系列 04_rollback_sqlite.sql（使用 BEGIN;）。
-- -- 前置依赖：需先在隔离测试库中执行 01_seed.sql 建表并灌入初始数据（4 行，总时长 95 分钟）。
-- -- 本文件作用：演示“数据库事务回滚（ROLLBACK）”如何安全撤销 UPDATE（修改）和 DELETE（删除）两步写操作，
-- --   让数据完整恢复到事务开始前的原始状态。
-- -- 修复说明：
-- --   1. 修复原第 10 行关键字 WHERE 误拼为 WHRER 的语法错误；
-- --   2. 修复致命事务边界与数据安全缺陷：原脚本把 ROLLBACK; 误放在 DELETE 之前，导致 DELETE 跑在事务外并永久删库数据；
-- --      现已将 UPDATE 与 DELETE 全部安全包裹在 START TRANSACTION; ... ROLLBACK; 事务块中；
-- --   3. 统一 4 个汇总观测点的列别名为 total_min，方便逐阶段对照观察行数与总时长的变化。
-- -- ============================================================================
--
-- -- ==================== 事务前准备：先查看将被修改和删除的两条目标记录 ====================
-- -- SELECT * 表示查询该行所有列（id、subject_id、minutes）；这里仅用于教学核对单条记录修改前的原貌。
-- -- FROM study_log 指定表名；WHERE id = 104 精准定位主键为 104 的行，预期结果：(104, 2, 0)。
-- SELECT * FROM study_log WHERE id = 104;
--
-- -- 同样在操作前确认主键为 102 的目标行是否存在及其原始值，预期结果：(102, 2, 20)。
-- -- 工程好习惯：执行 UPDATE 或 DELETE 之前，先用相同的 WHERE 条件跑一遍 SELECT，确认命中的确实是你想改的行！
-- SELECT * FROM study_log WHERE id = 102;
--
-- -- 记录“事务开始前的基线统计”：COUNT(*) AS row_cnt 统计当前总行数，SUM(minutes) AS total_min 统计当前总分钟数。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 从 study_log 表统计，预期基线结果：row_cnt = 4，total_min = 95（30 + 20 + 45 + 0）。
-- FROM study_log;
--
-- -- ==================== 开启事务：从这一行起，后续写操作先进入“可撤销的草稿状态” ====================
-- -- START TRANSACTION（开始事务）是 MySQL / PostgreSQL / 标准 SQL 开启显式事务的语句。
-- -- 开启事务后，数据库关闭自动提交（autocommit），后面的 UPDATE 和 DELETE 暂未永久定型，
-- -- 直到遇到 COMMIT（正式提交生效）或 ROLLBACK（全部撤销回滚）为止。
-- -- 注意：不要在 SQLite 中直接执行本句（SQLite 会报 syntax error，SQLite 请用 BEGIN;）。
-- START TRANSACTION;
--
-- -- UPDATE（更新/修改）是 DML 写操作；SET minutes = 5 表示把 minutes 列的新值改为 5。
-- -- WHERE id = 104 限定只修改主键为 104 的那 1 行（从 0 改为 5，总时长临时增加 5 分钟）。
-- -- 原文件把 WHERE 误拼为 WHRER 会直接触发语法报错！
-- -- 高危安全警告：千万不能漏写 WHERE 条件，否则整张 study_log 表所有行的 minutes 都会被改成 5！
-- UPDATE study_log SET minutes = 5 WHERE id = 104;
--
-- -- 第 1 次事务内观测（UPDATE 之后）：在当前事务会话中查询汇总，能看到本事务刚做的未提交修改。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 此时预期结果：row_cnt = 4（行数不变），total_min = 100（原 95 + 5）。
-- FROM study_log;
--
-- -- DELETE FROM（从……删除行）是高危 DML 写操作；WHERE id = 102 限定只删除主键为 102（20 分钟）的那 1 行。
-- -- 关键修复点：这条 DELETE 必须写在 ROLLBACK; 之前（即处于事务内部）才能被回滚撤销！
-- -- 原脚本把 ROLLBACK; 提前写在了这一行上方，导致 DELETE 在事务外自动提交，直接永久删掉了记录 102！
-- DELETE FROM study_log WHERE id = 102;
--
-- -- 第 2 次事务内观测（DELETE 之后）：检查删除 102 号记录后当前事务看到的临时状态。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 此时预期结果：row_cnt = 3（少了 102 号），total_min = 80（100 - 20）。
-- FROM study_log;
--
-- -- ==================== 撤销事务：一键回滚本事务内的所有修改与删除 ====================
-- -- ROLLBACK（回滚）是 TCL（事务控制语言）关键字，命令数据库引擎撤销自 START TRANSACTION 以来执行的所有写操作：
-- --   1. 记录 104 的 minutes 从 5 还原回 0；
-- --   2. 被删掉的记录 102 (102, 2, 20) 完整复活还原。
-- -- 分号 ; 结束事务，数据库恢复到自动提交状态。
-- ROLLBACK;
--
-- -- 最终回滚验收查询：再次统计行数与总时长，核对是否已 100% 恢复到事务开始前的基线状态。
-- SELECT COUNT(*) AS row_cnt, SUM(minutes) AS total_min
-- -- 预期结果：row_cnt = 4，total_min = 95（与事务前完全一致，证明事务原子性与回滚成功生效）。
-- FROM study_log;
