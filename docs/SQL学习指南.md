# SQL 学习指南

本指南面向零基础阶段，梳理关系型数据库与 SQL 的核心概念、学习顺序、方言差异、高频陷阱与掌握检查点。目录与脚本入口见 [SQL 学习区](../SQL/README.md)，终端与数据库环境检查见 [开发环境与 Git 操作指南](开发环境与Git操作指南.md)。

> **覆盖边界说明**：本文严格区分“**已有真实脚本支撑（本次新增覆盖）**”与“**未来待学内容**”，不因提及进阶概念就视为已经掌握。

## 先修知识

- 理解表格（行 = 一条记录，列 = 一个属性字段）与基本数据类型（整数、字符串）。
- 会在 macOS 终端中执行简单命令（`cd`、`cat`、管道 `|`），详见 [开发环境与 Git 操作指南](开发环境与Git操作指南.md)。
- 若需要阅读自动测试脚本 `check_report.py`，具备基础 Python 文件读取与列表/元组知识即可。

## 当前已有真实练习覆盖（阶段一～阶段五）

以下五个主题均已有真实可执行脚本与测试数据支撑（集中在首个套件 [学习日志 SQL 建库、查询、事务与自动验证](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/)）：

### 阶段一：建表、数据类型与约束（DDL）

- **真实资源**：[`01_seed.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/01_seed.sql)
- **学习目标**：理解 `CREATE TABLE`、主键 `PRIMARY KEY`、非空 `NOT NULL`、唯一 `UNIQUE`、检查约束 `CHECK (minutes >= 0)`、外键 `FOREIGN KEY ... REFERENCES`，以及先建父表后建子表、先删子表后删父表的依赖顺序。
- **重点难点**：SQLite 默认不强制校验外键，练习时必须先执行 `PRAGMA foreign_keys = ON;`；检查约束边界（`> 0` vs `>= 0`）必须与真实业务需求匹配。

### 阶段二：条件过滤、排序与分页（基础 DQL）

- **真实资源**：[`02_detail.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/02_detail.sql)、[`02_detail_strict.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/02_detail_strict.sql)
- **学习目标**：掌握 `SELECT`、`FROM`、`WHERE` 比较边界（`>=` 与 `>`）、多列排序 `ORDER BY ... DESC, ... ASC` 与 `LIMIT` 截取。
- **重点难点**：配合 `LIMIT` 时务必写明次级排序键（如 `id ASC`），避免并列记录返回顺序不稳定；语句中间切忌误加分号 `;` 截断子句。

### 阶段三：分组聚合与 `WHERE` / `HAVING` 区分

- **真实资源**：[`03_group.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/03_group.sql)、[`03_group_compare.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/03_group_compare.sql)
- **学习目标**：掌握 `GROUP BY`、`COUNT(*)`、`SUM()` 及 `HAVING`，牢记 SQL 逻辑执行顺序：
  `FROM / JOIN → WHERE → GROUP BY → HAVING → SELECT → DISTINCT → ORDER BY → LIMIT`。
- **重点难点**：`WHERE` 在分组前过滤单行（不能写聚合函数），`HAVING` 在分组后过滤整组；在严格模式（如 MySQL `ONLY_FULL_GROUP_BY`）下，`SELECT` 中的非聚合列必须出现在 `GROUP BY` 中。

### 阶段四：数据修改与事务回滚（DML / TCL 与方言对照）

- **真实资源**：[`04_rollback_sqlite.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/04_rollback_sqlite.sql)（SQLite 已实测）、[`04_rollback.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/04_rollback.sql)（MySQL/标准 SQL 方言对照，静态审查）
- **学习目标**：掌握 `UPDATE`、`DELETE` 的安全写法（先 `SELECT` 确认目标再修改，必须带 `WHERE`），理解事务原子性与 `ROLLBACK` 回滚。
- **方言差异**：SQLite 使用 `BEGIN;`（或 `BEGIN TRANSACTION;`）开启事务，不支持 `START TRANSACTION;`；MySQL / PostgreSQL 使用 `START TRANSACTION;`。

### 阶段五：多表连接、`NULL` 空值处理与自动化验证

- **真实资源**：[`05_join.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/05_join.sql)、[`06_report.sql`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/06_report.sql)、[`check_report.py`](../SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证/check_report.py)
- **学习目标**：区分 `LEFT JOIN` 与 `INNER JOIN`；用 `LEFT JOIN ... WHERE 右表主键 IS NULL` 实现反连接查找零记录主体；掌握 `COUNT(右表主键)` 与 `COALESCE(SUM(...), 0)` 避开 `NULL` 统计陷阱；学会用 Python `sqlite3` 内存库做回归断言测试。

## 常见错误速查

| 高频错误 | 后果 | 正确写法 |
| --- | --- | --- |
| 用 `= NULL` 或 `!= NULL` | 三值逻辑返回 UNKNOWN，查出 0 行 | 改用 `IS NULL` / `IS NOT NULL` |
| `LEFT JOIN` 后在 `WHERE` 过滤右表非空条件 | 过滤掉补 `NULL` 的行，退化为 `INNER JOIN` | 将右表关联过滤条件移入 `ON` |
| `LEFT JOIN` 分组统计误用 `COUNT(*)` | 零记录主体被错误统计为 1 次 | 改用 `COUNT(右表非空主键)` |
| `SUM()` 遇到空分组直接输出 | 返回 `NULL` 而非 `0` | 包裹 `COALESCE(SUM(col), 0)` |
| `UPDATE` / `DELETE` 漏写 `WHERE` 或放错 `ROLLBACK` 位置 | 全表被误改/清空或脱离事务永久删除 | 先 `SELECT` 验条件，确认在事务块内执行 |
| SQL 单行注释 `--` 后漏空格 | MySQL 报语法错误 | 统一写 `-- 注释内容`（双短横后必留空格） |

## 当前掌握检查点

完成首个学习日志套件后，至少应能独立做到：

1. 不查资料画出 SQL 逻辑执行顺序，并解释为什么 `SELECT` 里起的别名不能在 `WHERE` 中使用。
2. 说明 `03_group_compare.sql` 中 `WHERE minutes > 0` 为什么只改变科目 2 的 `COUNT(*)` 而不改变 `SUM(minutes)`。
3. 画出 `subject LEFT JOIN study_log` 的 5 行中间结果表，解释 `COUNT(l.id)` 与 `COUNT(*)` 在 `Python` 科目上的差别。
4. 独立在 `sqlite3 :memory:` 中运行建表、查询与回滚脚本，并能读懂 `check_report.py` 的 4 组测试意图。

## 未来待学内容（仓库尚无独立脚本支撑）

以下主题后续随课程与刷题逐步新增独立目录和练习，当前不视为已掌握：

- 子查询（标量/列/表/相关子查询、`EXISTS` vs `IN`、`NOT IN` 遇 `NULL` 陷阱）、集合运算（`UNION` / `UNION ALL`）与公用表表达式（`WITH` CTE）。
- 字符串/日期函数、`CASE WHEN` 条件聚合与窗口函数（`ROW_NUMBER` / `RANK` / `DENSE_RANK` / `OVER`）。
- 数据库范式拆解、索引原理（B+Tree）、`EXPLAIN` 执行计划分析与慢查询优化。
- 事务隔离级别（脏读、不可重复读、幻读）、锁机制与 MySQL / PostgreSQL 真实服务端实战。
- 应用代码与数据库安全集成（Java JDBC / Python 参数化查询防 SQL 注入与连接池管理）。
