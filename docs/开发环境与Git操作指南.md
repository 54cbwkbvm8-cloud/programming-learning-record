# 开发环境与 Git 操作指南

这份指南集中说明 macOS 下运行本仓库所需的工具、安装检查、编译运行、调试和 Git/GitHub 操作。其他学习文档遇到环境问题时直接链接到这里，不再重复维护安装步骤。

## 工具优先级

| 工具 | 优先级 | 用途 |
| --- | --- | --- |
| Python 3 | 必需 | 运行仓库中的 Python 脚本 |
| C 编译器 | 必需 | 编译 C17 程序，本机可用 `clang` |
| JDK | Java 学习时必需 | 提供 `javac` 与 `java`，运行 Java 源码 |
| SQLite 3 | SQL 学习时必需 | macOS 自带 `sqlite3`，用于在隔离内存库中运行标准 SQL 与 SQLite 脚本 |
| MySQL / PostgreSQL | SQL 进阶按需 | 验证专属方言脚本（如 `START TRANSACTION`、严格分组模式）；须使用独立本地测试库 |
| 终端 | 必需 | 进入目录、运行程序、执行 Git |
| Git | 必需 | 检查差异、提交和同步仓库 |
| VS Code / DBeaver | 推荐 | 阅读代码、终端运行、调试程序及按需查看本地测试表 |
| NumPy、Matplotlib | 特定场景 | 运行 3D 莲花可视化项目 |

## macOS 环境检查

先打开“终端”，依次运行：

```bash
python3 --version
clang --version
java -version
javac -version
sqlite3 --version
git --version
xcode-select -p
```

检查结果应包含 Python 版本、Apple clang 版本、SQLite 版本、Git 版本和命令行工具目录。

本文档编写时，在本机实际观察到：

```text
Python 3.14.7
Apple clang 21.0.0
openjdk version "21.0.13" 2026-10-20 LTS
javac 21.0.13
sqlite3 3.54.0
git version 2.54.0 (Apple Git-157)
macOS 27.0.1
```

这些版本只代表当前电脑，不是必须安装同样版本。

## 安装 C 编译器

### 是否必需

学习 C 语言必须能够编译 C 源文件。macOS 通常可通过 Apple Command Line Tools 获得 `clang`。

### 官方参考

- Apple Xcode 资源页：[developer.apple.com/xcode/resources](https://developer.apple.com/xcode/resources/)
- 安装命令由 macOS 自带工具提供：

```bash
xcode-select --install
```

安装完成后验证：

```bash
xcode-select -p
clang --version
```

### 编译 C 程序

在仓库根目录执行：

```bash
clang -std=c17 -Wall -Wextra -Wpedantic \
  "C/01_基础语法/01_2026-09-28_基础语法综合练习.c" \
  -o /tmp/c_practice
/tmp/c_practice
```

各选项的含义：

- `-std=c17`：使用 C17 标准。
- `-Wall -Wextra -Wpedantic`：开启常用警告，尽早发现可疑写法。
- `-o /tmp/c_practice`：把可执行文件放到临时目录，不污染仓库。

### 调试 C 程序

需要逐行调试时添加 `-g`：

```bash
clang -std=c17 -g -Wall -Wextra -Wpedantic program.c -o /tmp/program
lldb /tmp/program
```

在 `lldb` 中可以先使用：

```text
run
next
step
frame variable
quit
```

当前学习阶段优先使用编译警告、打印中间变量和边界输入定位问题。

## 安装与使用 Java

### 是否必需

运行本仓库的 Java 练习必须有 JDK。JDK 同时包含编译器 `javac` 和运行器 `java`，只安装 JRE 不足以编译源码。

当前电脑已经实际检测到 Temurin OpenJDK 21.0.13 LTS，因此不需要重复安装。其他电脑可从 [Eclipse Temurin](https://adoptium.net/temurin/releases/?os=mac) 选择 macOS 安装包，或者按课程要求安装兼容 JDK。

验证：

```bash
java -version
javac -version
which java
which javac
```

`java -version` 和 `javac -version` 两个版本最好一致。

### 编译与运行 Java 程序

在仓库根目录运行：

```bash
java_dir=$(mktemp -d /tmp/java-practice.XXXXXX)
javac -encoding UTF-8 -Xlint:all -d "$java_dir" "Java/01_基础语法/hellojava.java"
java -cp "$java_dir" hellojava
```

运行基本类型程序：

```bash
java_dir=$(mktemp -d /tmp/java-practice.XXXXXX)
javac -encoding UTF-8 -Xlint:all -d "$java_dir" "Java/01_基础语法/BasicTypes.java"
java -cp "$java_dir" BasicTypes
```

运行带输入的分支程序：

```bash
java_dir=$(mktemp -d /tmp/java-practice.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/02_分支与循环/GradeLevel.java"
printf '90\n' | java -cp "$java_dir" GradeLevel
```

运行不需要输入的循环基础程序：

```bash
java_dir=$(mktemp -d /tmp/java-loop.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/02_分支与循环/LoopBasics.java"
java -cp "$java_dir" LoopBasics
```

运行带输入重试的循环程序：

```bash
java_dir=$(mktemp -d /tmp/java-star.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/02_分支与循环/StarTriangle.java"
printf 'abc\n0\n3\n' | java -cp "$java_dir" StarTriangle
```

上面的测试依次提供非整数 `abc`、非法范围 `0` 和合法行数 `3`，可以验证输入缓冲区清理与正数校验。学习循环时，先在纸上写出每一轮变量值，再用输入管道验证预期输出。

运行方法与数组综合练习：

```bash
java_dir=$(mktemp -d /tmp/java-array.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/03_方法与数组/ArrayAndBubbleSort.java"
java -cp "$java_dir" ArrayAndBubbleSort
```

程序使用固定数据，不需要输入。先观察输出中的数组默认值、引用复制和排序过程，再查看末尾 18 条教学检查。`check()` 失败时只打印 `[失败]`，不会改变退出码，因此不能把退出码 0 单独当作所有检查通过的证据。

运行方法定义、重载和值传递练习：

```bash
java_dir=$(mktemp -d /tmp/java-method.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/03_方法与数组/MethodBasic.java" \
  "Java/03_方法与数组/MaxOverload.java" \
  "Java/03_方法与数组/PassByValue.java"
java -cp "$java_dir" MethodBasic
java -cp "$java_dir" MaxOverload
java -cp "$java_dir" PassByValue
```

`SecondLargest.java` 的早期版本存在读取漏下标 0 和输出分支写反的问题，当前版本已于 2026-11-16 修正；输入 `5 / 8 3 8 6 1` 应输出 `6`。编译成功只证明语法和静态检查通过，不代表算法结果正确；历史调试顺序见 [第二大不同值零基础教程](../Java/03_方法与数组/22_2026-11-08_Java第二大不同值_零基础教程.md)。

运行菜单式成绩管理系统：

```bash
java_dir=$(mktemp -d /tmp/java-grade.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/04_综合项目/GradeManager.java"
printf '1\n1001\n张三\n88.5\n2\n1001\n3\n4\n5\n0\n' |
  java -cp "$java_dir" GradeManager
```

该程序读取多轮菜单输入。自动化测试时可以用 `printf` 一次送入完整流程；如果输入提前用完，`exitIfNoInput()` 会打印退出提示并调用 `System.exit(0)`。这不同于正常选择 0 的菜单退出路径，但当前退出码同样是 0。

运行面向对象重构版成绩管理系统：

```bash
java_dir=$(mktemp -d /tmp/java-sms.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/04_综合项目/StudentManagementSystem.java"
printf '3\n1\n1001\n张三\n88\n3\n4\n5\n0\n' |
  java -cp "$java_dir" StudentManagementSystem
```

该文件内部定义了包级的 `Student` 和 `StudentManager`，必须单独编译，不能和 05、06 的 `Student.java` 放进同一次 `javac` 调用。它没有 `hasNext()` 保护，输入提前结束时会在 `scanner.nextLine()` 处抛出 `NoSuchElementException`。

运行数组实现的栈与括号匹配：

```bash
java_dir=$(mktemp -d /tmp/java-stack.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/07_数据结构/StackDemo.java"
java -cp "$java_dir" StackDemo
```

程序不需要输入，正常输出以 `共 13 项测试，通过 13 项` 结束。

运行类、对象、构造方法与引用练习：

```bash
java_dir=$(mktemp -d /tmp/java-object.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/05_面向对象/Student.java" \
  "Java/05_面向对象/StudentTest.java"
java -cp "$java_dir" StudentTest
```

`StudentTest.java` 依赖 `Student.java`，两个文件必须一起编译。运行入口是带 `main` 的 `StudentTest`，不是 `Student`。

运行封装、`this` 与 static 演示：

```bash
java_dir=$(mktemp -d /tmp/java-encapsulation.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/05_面向对象/EncapsulationStaticDemo.java"
java -cp "$java_dir" EncapsulationStaticDemo
```

这个文件还包含 `SafeStudent`、`OpenStudent`、`NoThisStudent` 和 `CounterWrong` 四个包级类。一个 `.java` 文件最多只能有一个 `public` 类，当前只有文件名相同的 `EncapsulationStaticDemo` 是公开类。

运行继承与多态练习时，每个子目录使用独立临时输出目录：

```bash
java_dir=$(mktemp -d /tmp/java-inheritance.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/08_继承与多态/01_继承与重写演示/InheritanceDemo.java"
java -cp "$java_dir" InheritanceDemo

java_dir=$(mktemp -d /tmp/java-polymorphism.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/08_继承与多态/02_多态与类型转换/PolymorphismDemo.java" \
  "Java/08_继承与多态/02_多态与类型转换/CastErrorDemo.java"
java -cp "$java_dir" PolymorphismDemo
java -cp "$java_dir" CastErrorDemo
```

`CastErrorDemo` 按设计在第 7 行抛出 `ClassCastException`，退出码 1。40、41 号没有 `main`，只编译对应目录中的源文件；完整命令见各自简介，不宣称已经运行。

运行抽象类与接口、评测算法题和校园管理系统时同样使用独立临时目录：

```bash
java_dir=$(mktemp -d /tmp/java-abstract.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/08_继承与多态/05_抽象类与接口/AbstractAndInterface.java"
java -cp "$java_dir" AbstractAndInterface

java_dir=$(mktemp -d /tmp/java-algo3.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/09_算法练习/P1_BinarySearch.java" \
  "Java/09_算法练习/P2_BubbleSort.java" \
  "Java/09_算法练习/P3_KthLargest.java" \
  "Java/09_算法练习/P4_DistinctCount.java" \
  "Java/09_算法练习/P5_FrequencyFixed.java"
printf '5\n1 3 5 7 9\n5\n' | java -cp "$java_dir" P1_BinarySearch

java_dir=$(mktemp -d /tmp/java-campus.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/04_综合项目/CampusManager.java"
printf '1\n张三\n20\n1\n2026001\n2\n张三\n4\n0\n' |
  java -cp "$java_dir" CampusManager
```

`Java/09_算法练习/P5_Frequency.java`（原始版）按附件原样保存，**当前无法编译**：第 14 行循环初始化丢失 `0;`、第 20 行 `for` 误写为 `f`。编译它得到的两条报错本身就是 46 号的学习内容；修正版 `P5_FrequencyFixed.java` 只修复这两处并已通过 `-Werror` 严格编译。`CampusManager.java` 内含包级 `Person`、`Student`、`Teacher`，必须单独编译。

运行循环队列、常用类与异常、集合版校园管理：

```bash
java_dir=$(mktemp -d /tmp/java-queue.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/07_数据结构/MyQueue.java"
java -cp "$java_dir" MyQueue

java_dir=$(mktemp -d /tmp/java-core.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/10_常用类与异常/StringLesson.java" \
  "Java/10_常用类与异常/BuilderLesson.java" \
  "Java/10_常用类与异常/CommonClasses.java" \
  "Java/10_常用类与异常/ExceptionDemo.java"
printf 'Hello World 123!\n' | java -cp "$java_dir" StringLesson
printf '42\n' | java -cp "$java_dir" BuilderLesson
java -cp "$java_dir" CommonClasses
java -cp "$java_dir" ExceptionDemo
java -DcrashMode=1 -cp "$java_dir" ExceptionDemo

java_dir=$(mktemp -d /tmp/java-campus2.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/04_综合项目/CampusPersonManager.java"
printf '1\n张三\n20\n2\n张三\n0\n' | java -cp "$java_dir" CampusPersonManager
```

系统属性开关必须写在类名之前：`java -DcrashMode=1 -cp ... ExceptionDemo` 会故意抛出未捕获异常、退出码 1；写成类名之后则被当作程序参数，`crashMode` 仍为 0。`CommonClasses` 的随机数、随机姓名、日期差与时间戳每次都不同，核对输出时只看稳定部分。

运行 C 链式栈并检查内存：

```bash
clang -std=c17 -Wall -Wextra -Wpedantic -g \
  "C/12_数据结构/49_2026-11-27_链式栈实现与边界测试.c" \
  -o /tmp/linked_stack
/tmp/linked_stack

# 内存检查一：ASan/UBSan（macOS 上必须关闭 detect_leaks）
clang -std=c17 -Wall -Wextra -Wpedantic -g \
  -fsanitize=address,undefined -fno-omit-frame-pointer \
  "C/12_数据结构/49_2026-11-27_链式栈实现与边界测试.c" \
  -o /tmp/linked_stack_san
ASAN_OPTIONS=detect_leaks=0 /tmp/linked_stack_san

# 内存检查二：普通构建 + leaks
leaks --atExit -- /tmp/linked_stack
```

macOS 的 AddressSanitizer **不支持** `detect_leaks=1`，设置该选项会在程序启动前直接中止（退出码 134）并提示 `detect_leaks is not supported on this platform`。泄漏检查应使用普通构建配合 `leaks --atExit`；ASan 也不能与 `leaks` 同时使用（ASan 替换了内存分配器）。

`printf '90\n'` 把 `90` 和换行送进标准输入，效果相当于手动输入后按回车。`SwitchBreakDemo.java` 故意展示漏写 `break` 的穿透，因此 `-Xlint:all` 会报告预期警告，加 `-Werror` 会失败；具体原因见 [同目录简介](../Java/02_分支与循环/04_2026-11-04_Java-switch与break穿透_简介与学习建议.md)。

参数说明：

- `-encoding UTF-8`：源文件含中文，显式按 UTF-8 读取。
- `-Xlint:all`：开启完整常用编译器提示。
- `-d "$java_dir"`：把 `.class` 写到临时目录。
- `-cp "$java_dir"`：让 Java 到同一临时目录查找类。
- `java` 后面写类名，不写 `.java` 或 `.class` 后缀。

### Java 文件名与类名

如果源码声明 `public class BasicTypes`，文件名必须是 `BasicTypes.java`。文件名、类名和 `java` 启动时使用的类名都区分大小写。

当前 `hellojava.java` 的类没有声明为 `public`，因此保留这个历史文件名仍能编译；运行时仍然写：

```bash
java -cp "$java_dir" hellojava
```

正式新写练习时，类名建议使用 `HelloJava` 这类大驼峰命名，文件相应叫 `HelloJava.java`。

### 多个类与同名类

一个程序可以拆成多个 `.java` 文件。编译时把需要的文件一起列出，例如：

```bash
java_dir=$(mktemp -d /tmp/java-multi.XXXXXX)
javac -encoding UTF-8 -Xlint:all -Werror -d "$java_dir" \
  "Java/06_Object方法与对象数组/Student.java" \
  "Java/06_Object方法与对象数组/RawStudent.java" \
  "Java/06_Object方法与对象数组/ToStringPredictDemo.java"
java -cp "$java_dir" ToStringPredictDemo
```

只有被一起编译、且被程序引用的类才需要列出。`StudentArrayDemo` 只用 `Student`，不必把 `RawStudent` 也编进去。

同一个编译范围不能出现两个全名相同的类。本仓库已有多处 `Student` 定义：

- `Java/05_面向对象/Student.java`：学号、姓名、成绩；
- `Java/06_Object方法与对象数组/Student.java`：姓名、成绩，并重写 `toString` / `equals` / `hashCode`；
- `Java/04_综合项目/StudentManagementSystem.java` 内部的包级 `Student`：学号、姓名、整数成绩，并保护成绩范围；
- `Java/04_综合项目/CampusManager.java` 内部的包级 `Person`、`Student`、`Teacher`：姓名、年龄的继承体系，学生加学号、教师加工号；
- `Java/08_继承与多态/` 的五个子目录还分别包含独立的 `Person`、`Student` 或 `Teacher` 定义（05 组的 `Shape`、`Flyable` 等内部类不与其他目录冲突）。

各组源码必须分别编译，不能在同一条 `javac` 命令里同时传入，也不要把它们编到同一个 `-d` 目录后混用。否则会报 `duplicate class: Student`，或者运行时加载到另一个版本。遇到这种错误时，先检查类名是否重复，而不是修改源码或删除文件。

### 调试 Java 程序

需要调试信息时在编译时添加 `-g`：

```bash
javac -g -encoding UTF-8 -Xlint:all -d "$java_dir" HelloJava.java
jdb -classpath "$java_dir" HelloJava
```

初学阶段更建议先读编译器给出的文件名、行号、符号和错误信息，再用临时输出验证变量。不要因为程序“能运行”就跳过逻辑核对。

## 安装与使用 Python

### 是否必需

仓库大多数脚本使用 Python 标准库。macOS 一般自带 `python3`，但版本可能较旧；也可以在 Python 官网安装新版。

官方下载页：[Python for macOS](https://www.python.org/downloads/macos/)

验证：

```bash
python3 --version
which python3
```

### 运行普通脚本

在仓库根目录：

```bash
python3 "Python/01_基础语法/01_2026-08-23_输出偶数.py"
python3 "Python/13_综合项目/02_2026-09-09_简易计算器_函数版.py"
```

### 创建虚拟环境

只有需要第三方依赖时才建议创建虚拟环境：

```bash
python3 -m venv .venv
source .venv/bin/activate
python3 -m pip install -r requirements.txt
```

`requirements.txt` 当前用于 3D 莲花动画，包含 NumPy 和 Matplotlib。

运行可视化项目：

```bash
python3 "Python/14_可视化项目/01_2026-09-09_3D莲花动画.py"
```

退出虚拟环境：

```bash
deactivate
```

### 调试 Python

查看完整异常时，先读最后一条错误和文件行号。需要交互调试时可以运行：

```bash
python3 -m pdb "Python/01_基础语法/01_2026-08-23_输出偶数.py"
```

初学阶段更常用的是：

- 在关键变量附近使用 `print()` 检查值。
- 输入非法数据验证校验分支。
- 从最小可运行片段开始缩小问题。

## 使用 SQLite 与数据库脚本

### 是否必需

学习仓库中的 `SQL/` 脚本需要数据库运行环境。macOS 默认自带命令行工具 `sqlite3`，且 Python 3 内置 `sqlite3` 标准库，零安装即可在内存隔离库中完成学习与回归测试。

验证：

```bash
sqlite3 --version
which sqlite3
```

### 在隔离内存库中运行 SQL 脚本（推荐）

始终优先使用 `:memory:` 内存库或 `/tmp/` 下的临时数据库文件，**严禁直接连接个人真实数据库，也不要在仓库目录内生成临时 `.db` / `.sqlite` 文件**：

```bash
cd "SQL/10_综合项目与建库脚本/01_2026-12-28_学习日志SQL建库查询事务与自动验证"

# 串联建表初始化与查询脚本，并开启外键约束检查
{ echo "PRAGMA foreign_keys = ON;"; cat 01_seed.sql 06_report.sql; } | sqlite3 -header -column :memory:

# 运行 SQLite 事务回滚演示
{ echo "PRAGMA foreign_keys = ON;"; cat 01_seed.sql 04_rollback_sqlite.sql; } | sqlite3 -header -column :memory:

# 运行 Python + SQLite 自动回归验证（预期输出 4/4）
python3 check_report.py
```

### SQL 常见报错排错

- **`near "START": syntax error`**：说明你在 SQLite 中执行了 MySQL / 标准 SQL 专属的 `START TRANSACTION;`（例如 `04_rollback.sql`）。在 SQLite 下请改跑对应的 `04_rollback_sqlite.sql`（使用 `BEGIN;`）。
- **`FOREIGN KEY constraint failed` 或未拦截非法外键**：SQLite 默认关闭外键检查，须在每个新会话开头执行 `PRAGMA foreign_keys = ON;`；删表必须先删子表再删父表，建表与插入则先父表后子表。
- **`syntax error` 紧跟在 `ORDER BY` 或 `HAVING` 前**：多半是在前一行 `WHERE` 或 `GROUP BY` 末尾误加了分号 `;` 截断了语句。
- **MySQL 报注释语法错误**：MySQL 要求单行注释 `-- ` 后面必须跟一个空格，写成 `--注释` 会报错。

## 安装 VS Code

### 是否必需

不是必需工具，但推荐用于阅读多文件项目、打开终端和调试程序。

官方 macOS 安装说明：[Visual Studio Code on macOS](https://code.visualstudio.com/docs/setup/mac)

安装后验证：

```bash
code --version
```

如果终端找不到 `code`，在 VS Code 命令面板中执行 “Shell Command: Install 'code' command in PATH”。

### 推荐扩展

- Python：官方说明见 [Python in Visual Studio Code](https://code.visualstudio.com/docs/languages/python)。
- C/C++：官方说明见 [C++ programming with Visual Studio Code](https://code.visualstudio.com/docs/languages/cpp)。
- Java：可使用 Microsoft Java 扩展包，扩展 ID 为 `vscjava.vscode-java-pack`，其中包含语言支持和调试入口。

扩展 ID：

```text
ms-python.python
ms-vscode.cpptools
vscjava.vscode-java-pack
```

命令行安装示例：

```bash
code --install-extension ms-python.python
code --install-extension ms-vscode.cpptools
code --install-extension vscjava.vscode-java-pack
```

不要求安装所有主题、格式化器或其他扩展。先保证代码显示、终端运行和调试可用。

## Git 与 GitHub

### 是否必需

把学习记录保存到 GitHub 就需要 Git。Git 官方下载与安装说明：[Git Downloads](https://git-scm.com/download/mac)。

验证：

```bash
git --version
git config --get user.name
git config --get user.email
```

没有配置身份时，用你自己的信息设置：

```bash
git config --global user.name "你的名字"
git config --global user.email "你的 GitHub 邮箱"
```

不要把他人的身份信息写入仓库。

### 查看仓库状态

```bash
git status
git diff
git log --oneline -5
```

中文路径较多时，可以先设置：

```bash
git config core.quotepath false
```

### 检查后再提交

```bash
git status
git diff
git add "具体文件或目录"
git diff --cached
git commit -m "一句具体的提交说明"
git push
```

安全原则：

- 不用 `git add .` 代替检查，尤其仓库里存在临时文件时。
- 提交前确认没有密码、令牌、私钥和个人数据。
- `git diff --cached` 没看过的内容不要提交。
- 不使用 `git reset --hard` 或强制推送来掩盖问题。
- 推送失败时先保留本地修改，阅读错误信息，再处理冲突或认证。

GitHub 基础操作官方文档：[GitHub Hello World](https://docs.github.com/en/get-started/start-your-journey/hello-world)。

### 本仓库推荐检查顺序

```bash
python3 -m py_compile <修改过的 Python 文件>
clang -std=c17 -Wall -Wextra -Wpedantic -fsyntax-only <修改过的 C 文件>
javac -encoding UTF-8 -Xlint:all -d <临时目录> <修改过的 Java 文件>
sqlite3 :memory: < <独立或串联后的 SQLite 兼容 SQL 脚本>
git status
git diff --check
git diff --cached --stat
```

如果任务只应修改文档，再执行：

```bash
git diff --name-only
```

确认列表中没有意外的 `.py`、`.c`、数据或配置文件。

## 终端基础操作

```bash
pwd                 # 显示当前目录
ls                  # 查看当前目录内容
cd C                # 进入 C 目录
cd ..               # 返回上一级
cd "目录名"          # 目录名含空格时加引号
```

路径含中文或空格时始终加引号。编译输出建议放到 `/tmp`，避免把可执行文件提交进仓库。

## 常见问题

### `command not found: python3`

确认 Python 已安装，重新打开终端，并检查 `which python3`。如果从官网安装，按安装器提示配置 PATH。

### `command not found: clang`

运行 `xcode-select --install`，安装完成后重新打开终端，再检查 `xcode-select -p`。

### 编译提示找不到文件

先运行 `pwd` 确认当前目录，再检查路径中的中文、空格和引号。仓库根目录执行命令时，路径应以 `C/`、`Python/` 或 `Java/` 开头。

### `javac` 提示类名与文件名不匹配

检查是否出现 `public class Name`。public 类名必须和文件名大小写完全一致。例如 `BasicTypes` 不能随便改成带日期前缀的文件名；如需记录日期，写在配套 Markdown 文档和导航中。

### `java` 提示找不到主类

先确认 `javac -d` 和 `java -cp` 指向同一个临时目录，再确认启动时写的是类名。当前第一个程序应运行：

```bash
java -cp "$java_dir" hellojava
```

不是 `java hellojava.java`，也不是 `java HelloWord`。

### Java 源码中的中文乱码或编译错误

本仓库 Java 文件按 UTF-8 保存。编译时明确加入：

```bash
javac -encoding UTF-8 ...
```

不要在 Windows 与 macOS 间来回保存时混用不同编码。

### Python 找不到数据文件

文件练习可能依赖同目录的 `学生信息.json` 或 `学生成绩示例.txt`。进入脚本所在目录执行，或检查脚本是否使用 `Path(__file__)`。

### 运行后生成 `students.txt` 或 `students.json`

这是程序的输出文件，已被 `.gitignore` 忽略。不要手动提交运行产物；需要示例数据时确认文件是否本来就是仓库跟踪的数据文件。

### Git 显示很多中文路径转义

执行 `git config core.quotepath false` 后重新查看状态。

## 验证状态

- 本文引用的 Python、VS Code、Git、GitHub 和 Apple 官方链接在 2026-10-19 检查返回 HTTP 200。
- 当前机器的 `python3`、`clang`、`java`、`javac` 和 `git` 命令已实际运行验证。
- 仓库中的 Python 文件已通过 `compileall`，C 文件已通过 C17 语法检查。
- 2026-11-02 新增的两份 Java 文件已使用 OpenJDK 21.0.13、UTF-8 和 `-Xlint:all` 编译，并实际运行。
- 2026-11-04 新增的四份 Java 文件已使用同一环境检查；其余三份通过 `-Werror`，`SwitchBreakDemo.java` 按设计保留 11 条穿透警告并已实际运行。
- 2026-11-07 新增的 `ArrayAndBubbleSort.java` 已在 OpenJDK 21.0.13 下通过 `-Xlint:all -Werror` 编译并运行，18 条教学检查全部显示通过。
- 2026-11-08 新增的九份 Java 文件全部通过 OpenJDK 21.0.13 的 `-Xlint:all -Werror` 编译，并完成代表性运行；源码字节与上传附件一致。`SecondLargest.java` 的运行错误已记录为教学案例，没有把编译通过误报为功能正确。
- 2026-11-09 新增的 `GradeManager.java` 已使用同一 JDK 严格编译并运行；验证了正常流程、空名单、重复学号、非法成绩、并列最高分、降序排序、50 人容量上限和 EOF 退出。
- 2026-11-11 新增的 47 号单链表练习已通过 C17 严格编译、ASan/UBSan、Clang Static Analyzer 和 macOS `leaks --atExit`；6 组删除分支输出符合预期，泄漏检查结果为 0 leaks。
- 2026-11-12 新增的 `Student.java`、`StudentTest.java` 和 `EncapsulationStaticDemo.java` 已使用 OpenJDK 21.0.13 通过 `-Xlint:all -Werror`；`StudentTest` 输出 8 行，封装与 static 演示输出 20 行，结果符合预期。
- 2026-11-16 新增的十一份 Java 文件已在 OpenJDK 11.0.32.1 下通过 `-Xlint:all -Werror` 编译（源码只使用 Java 8 兼容语法），并完成代表性运行：五份算法练习输出符合预期；`ToStringPredictDemo` 与 `EqualsDemo` 输出稳定；`NullPointerDemo` 按设计在末尾抛出 `NullPointerException`、退出码 1；`StudentArrayDemo` 验证了正常录入、非整数成绩重试和平均分 `87.50`。
- 2026-11-21 新增的八份 Java 继承与多态源码已在 OpenJDK 21.0.13 下分组通过 `-Xlint:all -Werror` 编译。38 号和 `PolymorphismDemo` 已实际正常运行；`CastErrorDemo` 按设计抛出 `ClassCastException`、退出码 1；40、41 号没有 `main`，未宣称运行验证。
- 2026-11-21 新增的第二批 Java 源码（42～48 号共九份，含修正版）已在 OpenJDK 21.0.13 下分组通过 `-Xlint:all -Werror` 编译：P1～P4、`P5_FrequencyFixed`、`AbstractAndInterface` 均已实际运行，输出与简介记录一致；`P5_Frequency.java`（原始版）按预期编译失败并保留报错记录；`CampusManager` 完成综合运行测试（重名查找、按年龄排序、多态显示、非法菜单/年龄/类型、容量上限、EOF 退出），源码字节与上传附件一致。
- 2026-11-27 新增的八份 Java（49～56 号）与一份 C（C/12 的 49 号）已全部严格编译（Java 用 `-Xlint:all -Werror`，C 用 `-std=c17 -Wall -Wextra -Wpedantic`）。`MyQueue`、`StringLesson`、`BuilderLesson`、`CommonClasses`、`StringAlgorithms`、`TextAnalyzer`、`ExceptionDemo`（含 `-DcrashMode=1/2/3` 三种崩溃模式与未知模式 9）、`CampusPersonManager`（含非法输入、空列表、EOF）均已实际运行；C 链式栈 16/16 项通过，ASan/UBSan 无输出，`leaks` 结果为 `0 leaks for 0 total leaked bytes`。源码字节与上传附件一致。
- 2026-12-28 新增 Java 81 号 `BstFloor.java` 与首次新建的 `SQL/` 学习日志双表综合套件（9 份 `.sql` + `check_report.py`）：
  - `Java/07_数据结构/BstFloor.java` 已在 OpenJDK 21.0.13 下通过 `-Xlint:all -Werror` 严格编译并运行，同时完成空树、极值与单链树边界验证；
  - SQLite / 标准 SQL 兼容的 8 份脚本（`01_seed.sql`、`02_detail.sql`、`02_detail_strict.sql`、`03_group.sql`、`03_group_compare.sql`、`04_rollback_sqlite.sql`、`05_join.sql`、`06_report.sql`）均已在 macOS SQLite 3.54.0 `:memory:` 隔离内存库中通过语法、约束、边界与双段一致性实测；`check_report.py` 在 Python 3.14.7 下 `4/4` 全部通过；
  - `04_rollback.sql`（MySQL / 标准 SQL `START TRANSACTION` 方言版）因本机 MySQL 需独立账号密码认证未连接，仅完成静态语法审查、事务边界修复及等效逻辑核对，未在真实 MySQL 实例上实测；Windows 与 Linux 平台未复测。
- VS Code 扩展安装命令和可视化依赖安装未在本文档更新时重新执行，使用前应根据本机状态验证。
