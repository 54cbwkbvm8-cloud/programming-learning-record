SELECT s.name, l.id, l.minutes
FROM subject AS s
    LEFT JOIN study_log AS l ON s.id = l.subject_id
ORDER BY s.id ASC, l.id ASC;

SELECT s.id, s.name
FROM subject AS s
    LEFT JOIN study_log AS l ON s.id = l.subject_id
WHERE l.id IS NULL
ORDER BY s.id ASC;

SELECT s.name, l.id, l.minutes
FROM subject AS s
    INNER JOIN study_log AS l ON s.id = l.subject_id
ORDER BY s.id ASC, l.id ASC;

-- ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
-- -- ============================================================================
-- -- 文件名：05_join.sql
-- -- 适用方言：标准 SQL（兼容 SQLite、MySQL、PostgreSQL）
-- -- 前置依赖：需先执行 01_seed.sql 建立并初始化 subject（3 门科目）与 study_log（4 条记录）。
-- -- 本文件作用：通过三条递进查询，系统对比多表连接的三种高频场景：
-- --   查询 1：LEFT JOIN（左外连接）——保留全部科目，即使 Python 没学过也要显示（右表列补 NULL）；
-- --   查询 2：LEFT JOIN + WHERE 右表主键 IS NULL（反连接）——精准找出“从未有学习记录的科目”；
-- --   查询 3：INNER JOIN（内连接）——只保留两张表都成功配对的记录（自动剔除没有记录的 Python）。
-- -- 修复说明：修复原第 10 行 WHERE l.id IS NULL; 多写分号截断第 12 行 ORDER BY，以及第 12 行漏写分号粘连第 3 条 SELECT 的两处语法错误。
-- -- 逻辑执行顺序：FROM -> JOIN / ON -> WHERE -> SELECT -> ORDER BY。
-- -- ============================================================================
--
-- -- ==================== 第 1 条查询：LEFT JOIN（左连接，保留所有科目） ====================
-- -- SELECT（逻辑第 3 步，本条无 WHERE）从连接后的结果表中选出 3 列：
-- --   s.name（科目名，来自左表 subject 别名 s）、l.id（日志编号）、l.minutes（学习时长，来自右表 study_log 别名 l）。
-- -- 表别名加点号（如 s.id、l.id）能消除两张表都有 id 列时的命名歧义，避免报 ambiguous column name 错误。
-- SELECT s.name, l.id, l.minutes
-- -- FROM（逻辑第 1 步）以 subject 表作为左表（主表），用 AS s 给它起简短别名 s。
-- FROM subject AS s
--     -- LEFT JOIN（逻辑第 2 步）把右表 study_log（别名 l）按 ON 条件拼到左表右侧：
--     --   ON s.id = l.subject_id 表示当科目编号等于日志里的科目外键时，把两行横着拼成一行；
--     --   Java (id=1) 匹配到 2 行日志（101、103），SQL (id=2) 匹配到 2 行日志（102、104），
--     --   Python (id=3) 在右表找不到任何匹配，但 LEFT JOIN 仍会保留它，并把 l.id 和 l.minutes 填成 NULL（空值）！
--     LEFT JOIN study_log AS l ON s.id = l.subject_id
-- -- ORDER BY（逻辑第 4 步）先按科目编号 s.id 升序排列，同一科目内再按日志编号 l.id 升序排列，结果共 5 行。
-- -- 末尾分号 ; 结束第 1 条查询。
-- ORDER BY s.id ASC, l.id ASC;
--
-- -- ==================== 第 2 条查询：LEFT JOIN + IS NULL（反连接，找出零记录科目） ====================
-- -- SELECT（逻辑第 4 步）只输出没有学习记录的科目编号 s.id 和科目名称 s.name。
-- SELECT s.id, s.name
-- -- FROM（逻辑第 1 步）以 subject（别名 s）为主表。
-- FROM subject AS s
--     -- LEFT JOIN（逻辑第 2 步）左连接 study_log（别名 l），没有记录的科目其右表所有列都会被填为 NULL。
--     LEFT JOIN study_log AS l ON s.id = l.subject_id
-- -- WHERE（逻辑第 3 步）用 l.id IS NULL 专门挑出“右表没有匹配到任何记录”的左表行！
-- -- 空值陷阱提醒：判断空值必须用 IS NULL，绝对不能写成 l.id = NULL（在 SQL 三值逻辑中，任何值 = NULL 都返回 UNKNOWN，会查出 0 行！）。
-- -- 原文件在这行末尾多打了一个分号 ;，把下面的 ORDER BY 截断报错，现已删除。
-- WHERE l.id IS NULL
-- -- ORDER BY（逻辑第 5 步）按科目编号升序输出，最终精准返回 1 行：(3, 'Python')。
-- -- 原文件在这行末尾漏写了分号 ;，导致它和下面第 3 条 SELECT 粘连报错，现已补上分号 ; 正确结束第 2 条查询。
-- ORDER BY s.id ASC;
--
-- -- ==================== 第 3 条查询：INNER JOIN（内连接，只保留双方都匹配的行） ====================
-- -- SELECT（逻辑第 3 步）输出科目名、日志编号与学习时长。
-- SELECT s.name, l.id, l.minutes
-- -- FROM（逻辑第 1 步）读取左表 subject（别名 s）。
-- FROM subject AS s
--     -- INNER JOIN（内连接，逻辑第 2 步）要求左右两表必须在 ON 条件 s.id = l.subject_id 上同时配对成功才保留该行。
--     -- 因为 Python (id=3) 在 study_log 中找不到任何记录，所以 INNER JOIN 会直接把 Python 过滤掉，只剩 4 行。
--     -- 初学者易错提醒：绝对不能漏写 ON 连接条件，否则会产生“笛卡尔积”（3 门科目 × 4 条日志 = 12 条错误配对行）！
--     INNER JOIN study_log AS l ON s.id = l.subject_id
-- -- ORDER BY（逻辑第 4 步）按科目编号和日志编号升序排列，共返回 4 行（不含 Python）。
-- -- 末尾分号 ; 结束第 3 条查询。
-- ORDER BY s.id ASC, l.id ASC;
