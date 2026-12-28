SELECT subject_id, COUNT(*) AS n, SUM(minutes) AS total
FROM study_log
WHERE minutes > 0
GROUP BY subject_id
HAVING SUM(minutes) >= 20
ORDER BY total DESC, subject_id ASC;

SELECT subject_id, COUNT(*) AS n, SUM(minutes) AS total
FROM study_log
GROUP BY subject_id
HAVING SUM(minutes) >= 21
ORDER BY total DESC, subject_id ASC;

-- ===== 详细注释教学版（整段仅供阅读，不参与执行） =====
-- -- ============================================================================
-- -- 文件名：03_group_compare.sql
-- -- 适用方言：标准 SQL（兼容 SQLite、MySQL、PostgreSQL）
-- -- 前置依赖：需先执行 01_seed.sql 建立并初始化 study_log 表。
-- -- 本文件作用：用两条并列查询做经典对照，彻底讲透 WHERE（分组前行过滤）与 HAVING（分组后组过滤）的差别：
-- --   查询 1：先用 WHERE minutes > 0 剔除 0 分钟记录，再分组，观察科目 2 的计数 n 从 2 变成 1；
-- --   查询 2：不用 WHERE 剔除单行，直接分组后用 HAVING SUM(minutes) >= 21 过滤，观察整组被淘汰。
-- -- 逻辑执行顺序：FROM -> WHERE -> GROUP BY -> HAVING -> SELECT -> ORDER BY。
-- -- ============================================================================
--
-- -- ==================== 第 1 条查询：分组前用 WHERE 剔除 0 分钟记录 ====================
-- -- SELECT（逻辑第 5 步）输出科目编号、该组剩余记录条数 n，以及总时长 total。
-- SELECT subject_id, COUNT(*) AS n, SUM(minutes) AS total
-- -- FROM（逻辑第 1 步）读取 study_log 表的全部 4 行数据（101、102、103、104）。
-- FROM study_log
-- -- WHERE（逻辑第 2 步，在分组之前执行！）逐行过滤，只留下 minutes > 0 的有效学习记录。
-- -- 关键影响：记录 104（subject_id = 2, minutes = 0）在进入 GROUP BY 之前就被直接淘汰了！
-- -- 因此虽然总时长 SUM(minutes) 依然是 20（因为加 0 不变），但科目 2 的打卡次数 COUNT(*) 会从 2 精准变成 1！
-- WHERE minutes > 0
-- -- GROUP BY（逻辑第 3 步）对通过 WHERE 筛选剩下的 3 条记录（101、102、103）按 subject_id 分组：
-- --   科目 1：2 条，共 75 分钟；科目 2：1 条，共 20 分钟。
-- GROUP BY subject_id
-- -- HAVING（逻辑第 4 步，在分组之后执行）筛出总时长 >= 20 的分组，科目 1（75）和科目 2（20）都满足条件。
-- HAVING SUM(minutes) >= 20
-- -- ORDER BY（逻辑第 6 步）按总时长降序、同分按 subject_id 升序输出：(1, 2, 75) 和 (2, 1, 20)。
-- -- 分号 ; 结束第 1 条查询。
-- ORDER BY total DESC, subject_id ASC;
--
-- -- ==================== 第 2 条查询：不剔除 0 分钟行，改用更严格的 HAVING 阈值 ====================
-- -- SELECT（逻辑第 4 步，本条无 WHERE）输出科目编号、组内总记录数 n（此时仍把 0 分钟行计入在内）与总时长 total。
-- SELECT subject_id, COUNT(*) AS n, SUM(minutes) AS total
-- -- FROM（逻辑第 1 步）读取 study_log 表全部 4 行记录（包含 minutes = 0 的记录 104）。
-- FROM study_log
-- -- GROUP BY（逻辑第 2 步）按 subject_id 把全部 4 行分成两组：
-- --   科目 1：n = 2, total = 75；科目 2：n = 2, total = 20。
-- GROUP BY subject_id
-- -- HAVING（逻辑第 3 步）把门槛提高到 SUM(minutes) >= 21：
-- --   科目 1 的 75 >= 21 保留；科目 2 的 20 < 21，整组被直接过滤淘汰！
-- -- 初学者常见错误：试图写成 WHERE SUM(minutes) >= 21，这会直接报错，因为 WHERE 执行时还没分组，数据库还不知道每组的 SUM。
-- HAVING SUM(minutes) >= 21
-- -- ORDER BY（逻辑第 5 步）对保留下来的分组排序，最终只返回 1 行：(1, 2, 75)。
-- -- 末尾分号 ; 结束第 2 条查询。
-- ORDER BY total DESC, subject_id ASC;
