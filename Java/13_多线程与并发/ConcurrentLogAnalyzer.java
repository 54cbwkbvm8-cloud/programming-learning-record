import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentLogAnalyzer {
    static final class FileResult {
        private final String name;
        private final long minutes;

        FileResult(String name, long minutes) {
            this.name = name;
            this.minutes = minutes;
        }

        String name() {
            return name;
        }

        long minutes() {
            return minutes;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        if (args == null) {
            args = new String[0];
        }
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            List<Future<FileResult>> tickets = new ArrayList<>();
            for (String name : args) {
                tickets.add(pool.submit(() -> read(name)));
            }
            long total = 0;
            int ok = 0;
            boolean overflow = false;
            for (int i = 0; i < tickets.size(); i++) {
                try {
                    FileResult result = tickets.get(i).get();
                    ok++;
                    System.out.println(result.name() + " 成功 " + result.minutes());
                    if (!overflow) {
                        total = Math.addExact(total, result.minutes());
                    }
                } catch (ExecutionException e) {
                    System.out.println(args[i] + " 失败 " + formatError(e));
                } catch (ArithmeticException e) {
                    overflow = true;
                }
            }
            String value = overflow ? "溢出" : String.valueOf(total);
            System.out.println("合计 " + value + " 成功 " + ok + " 失败 " + (args.length - ok));
        } finally {
            pool.shutdown();
        }
    }

    private static String formatError(ExecutionException e) {
        Throwable cause = e.getCause();
        if (cause == null) {
            return e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
        }
        if (cause instanceof NoSuchFileException) {
            return "文件不存在: " + cause.getMessage();
        }
        if (cause.getMessage() != null && !cause.getMessage().isEmpty()) {
            return cause.getMessage();
        }
        return cause.getClass().getSimpleName();
    }

    private static FileResult read(String name) throws IOException {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("文件路径不能为空");
        }
        long minutes = 0;
        try (BufferedReader reader = Files.newBufferedReader(Path.of(name))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                long value;
                try {
                    value = Long.parseLong(line);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("无效行: " + line);
                }
                minutes = Math.addExact(minutes, value);
            }
        }
        return new FileResult(name, minutes);
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：ConcurrentLogAnalyzer.java
// // 本文件作用：一个贴近实战的“并发日志统计分析器”！
// // 使用方法：通过命令行传入任意多个文本文件路径（如 java ConcurrentLogAnalyzer a.txt b.txt），
// // 每个文件里每行写一个整数（表示分钟数，空行会被忽略）。
// // 程序会用 4 线程的线程池并发读取并统计每个文件的分钟总和，按传入顺序输出结果，
// // 最后汇总所有成功文件的总分钟数（并检测 64 位长整数 long 是否发生数值溢出）、成功数和失败数。
// // 本次修复内容：
// //   1. 用 BufferedReader 逐行流式读取替代 Files.readAllLines，避免大日志文件撑爆内存（OOM）；
// //   2. 抽取出 formatError 安全提取异常原因，防止空指针和“失败 null”，并对文件不存在给出清晰中文提示；
// //   3. 对 args == null 及空文件路径 "" / null 增加边界校验。
// // ============================================================================
//
// // 导入 BufferedReader（带缓冲区的字符流读取器），支持逐行读取大文件，占用内存极低。
// import java.io.BufferedReader;
//
// // 导入 IOException（输入输出异常，Input/Output Exception），读写文件失败时（如文件不存在、无权限、路径是文件夹）会抛出它。
// import java.io.IOException;
//
// // 导入 Files（Java NIO 文件工具类），提供打开文件读取器、操作文件等便捷静态方法。
// import java.nio.file.Files;
//
// // 导入 NoSuchFileException（文件不存在异常，是 IOException 的子类），用来专门识别“找不到该文件”并给出清晰中文提示。
// import java.nio.file.NoSuchFileException;
//
// // 导入 Path（路径对象），用标准化方式表示电脑里的文件路径，屏蔽 Windows（反斜杠）与 macOS/Linux（正斜杠）的差异。
// import java.nio.file.Path;
//
// // 导入 ArrayList（动态数组列表），用来按命令行传入顺序保存每个文件对应的 Future 凭证。
// import java.util.ArrayList;
//
// // 导入 List 接口，作为列表变量的标准抽象类型。
// import java.util.List;
//
// // 导入 ExecutionException（执行异常），当后台读文件任务抛出异常时，Future.get() 会用它包起来交给主线程。
// import java.util.concurrent.ExecutionException;
//
// // 导入 ExecutorService（线程池操控接口）。
// import java.util.concurrent.ExecutorService;
//
// // 导入 Executors（线程池工厂类），用来创建固定 4 线程的线程池。
// import java.util.concurrent.Executors;
//
// // 导入 Future（异步结果凭证），此处保存的是每个文件读取完成后产出的 FileResult 对象。
// import java.util.concurrent.Future;
//
// // public 表示公开类；class 表示定义类；ConcurrentLogAnalyzer（并发日志分析器）是类名，与文件名一致。
// // 左大括号 { 表示类定义开始。
// public class ConcurrentLogAnalyzer {
//     // static 表示静态内部类，无需外部实例即可直接创建；
//     // final（最终的）修饰类表示不允许别的类来继承修改它；
//     // FileResult（文件统计结果）是一个“不可变数据载体”，用来打包存放“单个文件的文件名 + 它里面的总分钟数”。
//     // 左大括号 { 表示 FileResult 内部类定义开始。
//     static final class FileResult {
//         // private（私有）+ final（一旦在构造方法里赋值就永不可变）+ String（字符串）保存文件路径名。
//         // 不可变对象在多线程之间传递天然是线程安全的，不怕被别的线程改坏！
//         private final String name;
//
//         // private final long（64 位长整数，范围约正负 922 亿亿，比 int 能存的 21 亿大得多）保存该文件累加出的总分钟数。
//         private final long minutes;
//
//         // FileResult 的构造方法，用于在文件统计完成后，把文件名和总分钟数打包封存进对象里。
//         // 左大括号 { 表示构造方法体开始。
//         FileResult(String name, long minutes) {
//             // 把参数 name 赋值给当前对象的成员变量 this.name。
//             this.name = name;
//
//             // 把参数 minutes 赋值给当前对象的成员变量 this.minutes。
//             this.minutes = minutes;
//
//         // 右大括号 } 表示 FileResult 构造方法结束。
//         }
//
//         // 读取方法 name()：由于字段 name 是 private 私有的，外部代码通过调用 result.name() 来安全获取文件名。
//         // 左大括号 { 表示 name() 方法开始。
//         String name() {
//             // 返回当前结果对象记录的文件名。
//             return name;
//
//         // 右大括号 } 表示 name() 方法结束。
//         }
//
//         // 读取方法 minutes()：外部代码通过调用 result.minutes() 获取这个文件统计出来的总分钟数。
//         // 左大括号 { 表示 minutes() 方法开始。
//         long minutes() {
//             // 返回当前结果对象记录的总分钟数。
//             return minutes;
//
//         // 右大括号 } 表示 minutes() 方法结束。
//         }
//
//     // 右大括号 } 表示 FileResult 静态内部类定义结束。
//     }
//
//     // 程序启动入口 main 方法；args 是命令行传入的文件路径数组（例如 ["log1.txt", "log2.txt"]）。
//     // throws InterruptedException 声明如果等待任务结果时线程被中断，将异常向上抛出。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) throws InterruptedException {
//         // 【边界防护】如果本类被其他 Java 程序通过 ConcurrentLogAnalyzer.main(null) 调用，args 可能是 null。
//         // 如果不判空，下面遍历 for (String name : args) 和计算 args.length 会立刻崩溃报 NullPointerException！
//         // 左大括号 { 表示 if 分支开始。
//         if (args == null) {
//             // 把 null 替换成长度为 0 的空字符串数组，使后续代码安全无误地输出“合计 0 成功 0 失败 0”。
//             args = new String[0];
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 创建一个最多同时启用 4 条工作线程的固定线程池，用来并发读取多个日志文件，提高多文件分析速度。
//         ExecutorService pool = Executors.newFixedThreadPool(4);
//
//         // try-finally 结构：确保无论中途发生什么异常，最终都会关闭线程池，不留后台僵尸线程。
//         // 左大括号 { 表示外层 try 块开始。
//         try {
//             // 创建 tickets 列表，按命令行参数的顺序存放每一个文件任务对应的 Future<FileResult> 凭证。
//             List<Future<FileResult>> tickets = new ArrayList<>();
//
//             // 增强 for 循环：把命令行传进来的每一个文件路径 name 依次提交给线程池去并发读取。
//             // 左大括号 { 表示提交循环体开始。
//             for (String name : args) {
//                 // pool.submit(() -> read(name)) 提交一个带返回值的任务：在后台线程中调用 read(name) 解析该文件。
//                 // 注意：read(name) 可能抛出受检异常 IOException，而 Callable 允许抛 Exception，所以可以直接放进 Lambda！
//                 // tickets.add(...) 把返回的凭证按顺序存起来。
//                 tickets.add(pool.submit(() -> read(name)));
//
//             // 右大括号 } 表示提交任务的 for 循环结束，此时所有文件任务都已经在线程池中并发跑起来了。
//             }
//
//             // 定义 64 位长整数 total（总计），初始化为 0，用来累加所有成功文件的总分钟数。
//             long total = 0;
//
//             // 定义整数 ok，初始化为 0，用来记录一共有多少个文件读取成功。
//             int ok = 0;
//
//             // 定义布尔变量（boolean，只有 true 真 / false 假 两种值）overflow（溢出），初始化为 false（尚未溢出）。
//             // 一旦总和超过 long 能表达的极限范围，就把它翻转为 true，最后汇总时改打印“溢出”而不是打印错误的回绕数字！
//             boolean overflow = false;
//
//             // 索引 for 循环：按命令行传入顺序，逐个取出每个文件的执行结果（下标 i 从 0 到 tickets.size() - 1）。
//             // 左大括号 { 表示汇总循环体开始。
//             for (int i = 0; i < tickets.size(); i++) {
//                 // 内层 try-catch 写在循环里，保证某一个文件损坏或不存在时，绝不会影响统计其他正常文件！
//                 // 左大括号 { 表示内层 try 块开始。
//                 try {
//                     // 等待并取出第 i 个文件的分析结果对象 FileResult。
//                     // 如果该文件在后台读取时失败（文件不存在、包含非数字行、单文件内部溢出等），这行会抛出 ExecutionException 跳入下方 catch！
//                     FileResult result = tickets.get(i).get();
//
//                     // 能执行到这里说明第 i 个文件解析完全成功！成功计数 ok 加 1。
//                     ok++;
//
//                     // 打印该文件的成功信息：文件名 + " 成功 " + 分钟数。
//                     System.out.println(result.name() + " 成功 " + result.minutes());
//
//                     // 感叹号 ! 是逻辑“非（取反）”，!overflow 意思是“如果目前总和还没有溢出”。
//                     // 左大括号 { 表示累加判断分支开始。
//                     if (!overflow) {
//                         // Math.addExact(a, b) 是 Java 8+ 提供的“带溢出检测的精准加法”！
//                         // 普通加号 total + x 超过 long 最大值（9223372036854775807）时会悄悄变成负数（数值回绕），非常隐蔽危险；
//                         // 而 Math.addExact 一旦检测到溢出，会立刻主动抛出 ArithmeticException（算术异常），被下方 catch 接住！
//                         total = Math.addExact(total, result.minutes());
//
//                     // 右大括号 } 表示 if (!overflow) 分支结束。
//                     }
//
//                 // } 结束 try 块；catch (ExecutionException e) 捕获后台读文件任务失败抛出的包装异常。
//                 // 左大括号 { 表示任务失败处理块开始。
//                 } catch (ExecutionException e) {
//                     // args[i] 是第 i 个原始文件路径（此时没有 result 对象，所以直接用 args[i]）；
//                     // 调用下方辅助方法 formatError(e) 安全提取易懂的失败原因并打印。
//                     System.out.println(args[i] + " 失败 " + formatError(e));
//
//                 // } 结束 ExecutionException 分支；catch (ArithmeticException e) 捕获上面 Math.addExact 抛出的总和溢出异常。
//                 // 注意：这里能走到 catch (ArithmeticException)，说明当前文件本身是成功的（ok 已经加过 1 了），只是跨文件汇总时超出了 long 上限！
//                 // 左大括号 { 表示溢出处理块开始。
//                 } catch (ArithmeticException e) {
//                     // 把溢出标记 overflow 设为 true，后续成功文件仍会正常计数和打印，但汇总行会显示“溢出”。
//                     overflow = true;
//
//                 // 右大括号 } 表示 catch (ArithmeticException) 块和整段内层 try-catch 结束。
//                 }
//
//             // 右大括号 } 表示汇总所有文件的 for 循环结束。
//             }
//
//             // 三元运算符（条件 ? 真时的值 : 假时的值）：
//             // 如果发生过溢出，最终显示文字为 "溢出"；否则用 String.valueOf(total) 把长整数 total 转换成字符串。
//             String value = overflow ? "溢出" : String.valueOf(total);
//
//             // 打印最终汇总行：总计分钟数（或“溢出”）、成功文件个数 ok、失败文件个数（总参数个数 args.length 减去成功数 ok）。
//             // 注意 (args.length - ok) 必须加圆括号，确保先做减法运算再拼接字符串！
//             System.out.println("合计 " + value + " 成功 " + ok + " 失败 " + (args.length - ok));
//
//         // } 结束外层 try 块；进入 finally 清理块。
//         // 左大括号 { 表示 finally 块开始。
//         } finally {
//             // 关闭线程池，确保所有后台工作线程安全退出，避免程序挂起。
//             pool.shutdown();
//
//         // 右大括号 } 表示 finally 块结束。
//         }
//
//     // 右大括号 } 表示 main 方法执行结束。
//     }
//
//     // private（私有，仅本类内部使用）+ static（静态）+ String（返回文字说明）的辅助方法 formatError。
//     // 作用：把 ExecutionException 里嵌套的真实失败原因安全地翻译成清晰可读的字符串，彻底杜绝原代码的空指针和模糊提示问题。
//     // 左大括号 { 表示 formatError 方法体开始。
//     private static String formatError(ExecutionException e) {
//         // 拆开 ExecutionException 外壳，拿到后台线程里实际抛出的原始异常对象 cause。
//         Throwable cause = e.getCause();
//
//         // 防御性判空：如果 cause 意外为 null，避免调用 cause.getMessage() 引发二次 NullPointerException。
//         // 左大括号 { 表示 if 分支开始。
//         if (cause == null) {
//             // 如果外层异常 e 有说明文字就返回它，否则返回外层异常的类名（"ExecutionException"）。
//             return e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // instanceof（英语意为“是……的实例”）用来判断异常 cause 是不是“文件不存在异常（NoSuchFileException）”。
//         // 为什么单独判断它？因为 Java 的 NoSuchFileException.getMessage() 只包含路径名本身，原代码会打印“a.txt 失败 a.txt”，让人看不懂原因！
//         // 左大括号 { 表示 if 分支开始。
//         if (cause instanceof NoSuchFileException) {
//             // 明确加上中文前缀“文件不存在: ”，让用户一眼看出是路径写错或文件缺失。
//             return "文件不存在: " + cause.getMessage();
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 双与号 && 表示“并且”（左边为真且右边也为真时整体才为真）。
//         // 如果原始异常自带了非空的说明文字（例如“无效行: abc”、“long overflow”、“Is a directory”），就直接返回该说明。
//         // 左大括号 { 表示 if 分支开始。
//         if (cause.getMessage() != null && !cause.getMessage().isEmpty()) {
//             // 返回原始异常携带的详细错误信息。
//             return cause.getMessage();
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 最终兜底：如果原始异常没有提供文字消息，就返回它的简短类名（如 "NullPointerException"），比打印 "null" 清晰得多。
//         return cause.getClass().getSimpleName();
//
//     // 右大括号 } 表示 formatError 方法定义结束。
//     }
//
//     // private static FileResult read(String name) throws IOException：负责解析单个日志文件的方法，在线程池后台线程中运行。
//     // throws IOException 声明读取磁盘文件失败时允许把 IO 异常抛给调用方（会被 Future 自动接住包装成 ExecutionException）。
//     // 左大括号 { 表示 read 方法体开始。
//     private static FileResult read(String name) throws IOException {
//         // 双竖线 || 表示“或者”（只要满足其中一个条件即为真）。
//         // 校验传入的文件路径既不能是 null，也不能是空字符串 ""（因为 Path.of("") 会指向当前文件夹，语义不明确）。
//         // 左大括号 { 表示路径判空分支开始。
//         if (name == null || name.isEmpty()) {
//             // 主动抛出 IllegalArgumentException（非法参数异常），附带清晰的中文错误说明。
//             throw new IllegalArgumentException("文件路径不能为空");
//
//         // 右大括号 } 表示路径判空分支结束。
//         }
//
//         // 定义长整数变量 minutes，初始化为 0，用来累加这一个文件里每一行的分钟数。
//         long minutes = 0;
//
//         // 【重要修复：流式读取防内存溢出 + try-with-resources 自动关文件】
//         // try (BufferedReader reader = ...) 叫“带资源的 try 语句”：无论下面读取是正常结束还是中途抛异常，
//         // 离开大括号时 Java 都会自动帮我们调用 reader.close() 关闭文件句柄，绝不会泄漏系统资源！
//         // Files.newBufferedReader(Path.of(name)) 以 UTF-8 编码打开文件，每次只读一行进内存，哪怕文件有几 GB 也不会撑爆内存！
//         // 左大括号 { 表示 try-with-resources 代码块开始。
//         try (BufferedReader reader = Files.newBufferedReader(Path.of(name))) {
//             // 声明一个字符串变量 line，准备在循环里轮流存放刚刚读出来的每一行文字。
//             String line;
//
//             // while ((line = reader.readLine()) != null) 是 Java 逐行读文件的经典黄金写法！
//             // 执行顺序：先调用 reader.readLine() 读下一行并赋给 line；再判断 line 是否不等于 null（读到文件末尾时 readLine() 返回 null，循环结束）。
//             // 注意外层圆括号 (line = reader.readLine()) 不能省，否则 != 的优先级高于 = 会导致编译错误！
//             // 左大括号 { 表示逐行读取的 while 循环体开始。
//             while ((line = reader.readLine()) != null) {
//                 // line.trim() 去掉这一行首尾多余的空格和制表符（例如把 "  30  " 清理成 "30"），并将新字符串重新赋给 line。
//                 line = line.trim();
//
//                 // 判断清理后的这一行是不是空行（长度为 0）。
//                 // 左大括号 { 表示空行判断分支开始。
//                 if (line.isEmpty()) {
//                     // continue（英语意为“继续”）立刻跳过本轮循环剩下的解析代码，直接跳回 while 去读下一行。
//                     // 这样日志里的空白行会被友好地忽略，不会误报“无效行”。
//                     continue;
//
//                 // 右大括号 } 表示空行判断分支结束。
//                 }
//
//                 // 声明一个长整数变量 value，用来保存当前这一行字符串转换成功后的数字。
//                 long value;
//
//                 // 内层 try-catch 专门包住字符串转数字的动作，以便把 Java 默认的英文报错转成清晰中文提示。
//                 // 左大括号 { 表示数字解析 try 块开始。
//                 try {
//                     // Long.parseLong(line) 尝试把文本（如 "30"）解析成 64 位长整数（30L）。
//                     // 如果这一行是 "abc" 或超出了 long 范围的数字，这行会立刻抛出 NumberFormatException（数字格式异常）。
//                     value = Long.parseLong(line);
//
//                 // } 结束 try 块；catch (NumberFormatException e) 捕获“这一行不是合法长整数”的异常。
//                 // 左大括号 { 表示解析失败处理块开始。
//                 } catch (NumberFormatException e) {
//                     // 转换成带有问题行内容的 IllegalArgumentException 向上抛出，让外层打印“失败 无效行: abc”，并立即放弃该文件。
//                     throw new IllegalArgumentException("无效行: " + line);
//
//                 // 右大括号 } 表示数字解析 try-catch 结束。
//                 }
//
//                 // 使用 Math.addExact 做带溢出检查的精准累加：把这一行的数字 value 加到本文件总分钟数 minutes 上。
//                 // 如果单文件内部累加就已经超出了 long 的范围，这里会抛出 ArithmeticException("long overflow")，该文件会被判为失败。
//                 minutes = Math.addExact(minutes, value);
//
//             // 右大括号 } 表示逐行读取的 while 循环结束（此时文件已读到末尾）。
//             }
//
//         // 右大括号 } 表示 try-with-resources 代码块结束，Java 在这里自动关闭文件读取器 reader。
//         }
//
//         // 整份文件顺利读完且每一行都合法，把文件名和本文件总分钟数打包成一个不可变的 FileResult 对象返回给线程池的 Future。
//         return new FileResult(name, minutes);
//
//     // 右大括号 } 表示 read 方法定义结束。
//     }
//
// // 最外层右大括号 } 表示 ConcurrentLogAnalyzer 类的定义全部结束。
// }
