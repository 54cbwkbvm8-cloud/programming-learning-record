import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class StudyLogReader {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException("用法：java StudyLogReader 文件路径");
        }
        long total = readLog(new File(args[0]));
        System.out.println("总学习时长：" + total + " 分钟");
    }





    private static long readLog(File file) throws IOException {
        long total = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                Long minutes = parseMinutes(line);
                if (minutes == null) {
                    throw new IOException("无法解析的学习记录：" + line);
                }
                try {
                    total = Math.addExact(total, minutes);
                } catch (ArithmeticException e) {
                    throw new IOException("学习时长总和超出 long 范围", e);
                }
            }
        }
        return total;
    }

    private static Long parseMinutes(String line) {
        String[] parts = line.matches(".*[,，;；].*")
                ? line.split("[,，;；]", -1)
                : line.split("\\s+(?=\\S+$)", -1);
        if (parts.length != 2 || parts[0].trim().isEmpty()) {
            return null;
        }
        try {
            long minutes = Long.parseLong(parts[1].trim());
            return minutes >= 0 ? minutes : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 BufferedReader：缓冲字符输入并支持逐行读取，减少底层读取开销。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.io.BufferedReader;
// // import 导入标准库中的 File：文件或目录路径的传统表示对象，不会仅因 new 就打开文件。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.io.File;
// // import 导入标准库中的 FileReader：字符文件读取流，可指定字符集来解码字节。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.io.FileReader;
// // import 导入标准库中的 IOException：文件输入输出失败的受检异常，方法必须捕获或声明 throws。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.io.IOException;
// // import 导入标准库中的 StandardCharsets：标准字符集常量，本程序用 UTF_8 固定中文编码。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.nio.charset.StandardCharsets;
//
// // public class 声明公开类 StudyLogReader，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class StudyLogReader {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     //  throws IOException 声明 I/O 失败可以向调用者传播。
//     public static void main(String[] args) throws IOException {
//         // args 是命令行字符串数组，length 表示参数数量；!= 1 检查是否恰好提供一个文件路径，防止读取 args[0] 时越界。
//         if (args.length != 1) {
//             // throw new IllegalArgumentException 抛出参数异常，明确告诉用户正确调用方式；不会继续尝试读取未提供的文件。
//             throw new IllegalArgumentException("用法：java StudyLogReader 文件路径");
//         // 右大括号结束上方 if 条件分支 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // new File(args[0]) 创建表示路径的 File 对象，不会自动打开或创建文件；readLog 读取日志并返回 long 总分钟数。
//         long total = readLog(new File(args[0]));
//         // println 拼接中文提示、整数总时长和单位，向标准输出打印一行结果。
//         System.out.println("总学习时长：" + total + " 分钟");
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     /**
//      * 逐行读取学习日志，统计总学习时长（分钟）。
//      * 每行形如 “科目,分钟数”；空行和以 # 开头的注释行会被忽略。
//      */
//     // readLog 是私有静态方法，接收 File 路径，返回 64 位 long 总和；throws IOException 表示读取或记录解析失败可向外报告。
//     private static long readLog(File file) throws IOException {
//         // long total 初始化为 0，记录已成功读取的分钟数总和；long 容量比 int 大，但仍有上限。
//         long total = 0;
//         // FileReader 使用明确的 UTF-8 字符集读文本，BufferedReader 增加缓冲及 readLine；try-with-resources 自动关闭流，避免文件句柄泄漏。
//         try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
//             // 声明 String line 用于保存逐行读取的文本；循环条件中会赋值，因此这里不需要先赋初值。
//             String line;
//             // readLine 读取一行且去掉换行符，赋给 line 后再比较 != null；null 表示文件结束，不要和空字符串混淆。
//             while ((line = reader.readLine()) != null) {
//                 // trim 去除字符串两端的 ASCII 控制字符和空格，String 不可变，所以将返回的新字符串重新赋给 line。
//                 line = line.trim();
//                 // isEmpty 判断长度是否为 0，startsWith 判断是否以 # 开头；逻辑或任一成立就跳过这行，不计入学习时长。
//                 if (line.isEmpty() || line.startsWith("#")) {
//                     // continue 立即进入下一轮 while，从文件读取下一行；不会执行本轮后面的解析和累加。
//                     continue;
//                 // 右大括号结束上方 if 条件分支 的代码块。
//                 // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//                 }
//                 // parseMinutes 将日志行转换为 Long（包装类），非法格式返回 null，基本 long 不能表达这种空状态。
//                 Long minutes = parseMinutes(line);
//                 // 判断 minutes 是否为空引用，必须先判断再参与加法，否则自动拆箱 null 会抛出 NullPointerException。
//                 if (minutes == null) {
//                     // 记录无效时抛 IOException 并附上具体行内容，不应误把中间的数字作为学习时长，也不静默漏计。
//                     throw new IOException("无法解析的学习记录：" + line);
//                 // 右大括号结束上方 if 条件分支 的代码块。
//                 // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//                 }
//                 // try 开始可能产生异常的代码块；一旦发生匹配异常，控制流跳到相应 catch，try 中余下语句不会继续执行。
//                 try {
//                     // Math.addExact 对两个 long 做精确加法，minutes 自动拆箱；若超过 long 上限会抛 ArithmeticException，不会悄悄回绕成负数。
//                     total = Math.addExact(total, minutes);
//                 // catch 捕获上一步的算术溢出异常，e 保存原因，以便转换为文件处理层可理解的 IOException。
//                 } catch (ArithmeticException e) {
//                     // throw new IOException 用中文消息说明总和超范围，并将原异常作为 cause 保存，方便排查。
//                     throw new IOException("学习时长总和超出 long 范围", e);
//                 // 右大括号结束上方 catch 异常处理 的代码块。
//                 // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//                 }
//             // 右大括号结束上方 while 循环 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//         // 右大括号结束上方 try 资源或异常保护 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // 文件全部读取后返回 total；空文件或只有注释时保持初值 0。
//         return total;
//     // 右大括号结束上方 方法 readLog 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // parseMinutes 接收已去掉两端空白的一行文本，返回非负 Long 或 null；私有方法只供本类调用。
//     private static Long parseMinutes(String line) {
//         // matches 用正则匹配整行：.* 表示任意数量普通字符，中括号表示四种逗号或分号之一；三元运算符的条件用于区分显式分隔与空白分隔。
//         String[] parts = line.matches(".*[,，;；].*")
//                 // 如果存在逗号或分号，按单个分隔符拆分；-1 要求保留尾部空字段，从而能发现缺少分钟数或多余字段的记录。
//                 ? line.split("[,，;；]", -1)
//                 // 否则以最终非空白 token 前的一段空白分割；双反斜杠是 Java 字符串转义，正则正向预查 (?=...) 检查后面直到行尾为非空白字符，不消费它，允许科目名称有空格。
//                 : line.split("\\s+(?=\\S+$)", -1);
//         // 要求恰好两部分且科目去空白后非空；|| 短路保证长度不为 2 时不访问 parts[0]，拒绝多余分隔符及缺字段。
//         if (parts.length != 2 || parts[0].trim().isEmpty()) {
//             // return null 表明无法解析，不应把非法日志当成 0 分钟；上层会抛出明确异常。
//             return null;
//         // 右大括号结束上方 if 条件分支 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // try 开始可能产生异常的代码块；一旦发生匹配异常，控制流跳到相应 catch，try 中余下语句不会继续执行。
//         try {
//             // 对第二部分 trim 后调用 Long.parseLong，要求整个字段是可表示的整数，支持 long 极值；小数、非数字和溢出均抛格式异常。
//             long minutes = Long.parseLong(parts[1].trim());
//             // 三元运算符判断 minutes 是否非负；合法时将 long 自动装箱为 Long 返回，否则返回 null，学习时长不能为负。
//             return minutes >= 0 ? minutes : null;
//         // catch 捕获 Long.parseLong 产生的 NumberFormatException，避免非法文本直接从辅助方法泄漏。
//         } catch (NumberFormatException e) {
//             // 返回 null 通知 readLog 本行无效；不再向前搜索其他数字，防止错误接受损坏记录。
//             return null;
//         // 右大括号结束上方 catch 异常处理 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 parseMinutes 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 StudyLogReader 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
