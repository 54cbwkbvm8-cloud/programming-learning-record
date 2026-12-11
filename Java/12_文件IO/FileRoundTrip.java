import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class FileRoundTrip {
    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("java-study-");
        Path file = dir.resolve("study-demo.txt");
        write(file, "学习 Java\nSQL\n");
        System.out.println("首次创建： " + Files.exists(file));
        System.out.print(read(file));
        write(file, "复习 Java\nEnglish\n");
        System.out.println("覆盖后： ");
        System.out.print(read(file));
        try {
            read(dir.resolve("missing.txt"));
        } catch (NoSuchFileException e) {
            System.out.println("文件不存在：missing.txt");
        }
        System.out.println("练习文件保留在： " + file.toAbsolutePath());
    }

    private static void write(Path path, String content) throws IOException {
        Files.writeString(path, content, StandardCharsets.UTF_8);
    }

    private static String read(Path path) throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 IOException：文件输入输出失败的受检异常，方法必须捕获或声明 throws。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.io.IOException;
// // import 导入标准库中的 StandardCharsets：标准字符集常量，本程序用 UTF_8 固定中文编码。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.nio.charset.StandardCharsets;
// // import 导入标准库中的 Files：静态文件工具类，提供创建、写入、读取和存在检查等 API。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.nio.file.Files;
// // import 导入标准库中的 NoSuchFileException：文件不存在的 IOException 子类，用于精准捕获缺失路径。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.nio.file.NoSuchFileException;
// // import 导入标准库中的 Path：表示文件系统路径，不等于文件内容。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.nio.file.Path;
//
// // public class 声明公开类 FileRoundTrip，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class FileRoundTrip {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     //  throws IOException 声明 I/O 失败可以向调用者传播。
//     public static void main(String[] args) throws IOException {
//         // Path 是路径对象类型；Files.createTempDirectory 在系统临时目录下创建独立目录，返回其路径给 dir。
//         // 随机后缀避免覆盖别的练习文件，创建失败会抛出 IOException。
//         Path dir = Files.createTempDirectory("java-study-");
//         // resolve 将文件名拼接到 dir 目录下，形成新的 Path；它只计算路径，不创建文件。
//         // 不要把路径字符串手动用斜杠拼接，否则可能不兼容不同系统。
//         Path file = dir.resolve("study-demo.txt");
//         // 调用下方 write 方法，实参 file 表示目标路径，字符串中的反斜杠 n 表示换行；首次写入将创建文件并保存两行 UTF-8 文本。
//         write(file, "学习 Java\nSQL\n");
//         // Files.exists(file) 检查文件是否存在并返回 boolean；加号连接提示文本与判断结果，println 输出后换行。
//         System.out.println("首次创建： " + Files.exists(file));
//         // read(file) 读取整个文件并返回字符串；print 不另加换行，因为文件文本已经包含换行。
//         System.out.print(read(file));
//         // 第二次调用 write 使用同一路径；writeString 默认截断旧内容后写入新文本，而非追加，所以之前的 SQL 会消失。
//         write(file, "复习 Java\nEnglish\n");
//         // println 打印固定标题，提示接下来展示覆盖后的内容；双引号内是字符串而不是 Java 指令。
//         System.out.println("覆盖后： ");
//         // 再次调用 read 取得最新文件文本，验证覆盖确实生效；print 保持原始换行。
//         System.out.print(read(file));
//         // try 开始可能产生异常的代码块；一旦发生匹配异常，控制流跳到相应 catch，try 中余下语句不会继续执行。
//         try {
//             // resolve 得到未创建的 missing.txt 路径；故意调用 read，展示缺失文件的异常分支，不应删除这段教学示例。
//             read(dir.resolve("missing.txt"));
//         // catch 捕获 try 内的 NoSuchFileException，e 是异常对象；它是 IOException 的子类，其他 I/O 错误仍由 main 的 throws 向外报告。
//         } catch (NoSuchFileException e) {
//             // 输出可理解的缺文件提示，而非让这个预期异常中断整个演示。
//             System.out.println("文件不存在：missing.txt");
//         // 右大括号结束上方 catch 异常处理 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // toAbsolutePath 返回绝对路径，字符串拼接会自动转换路径对象；特意保留练习文件供用户检查，路径每次运行可能不同。
//         System.out.println("练习文件保留在： " + file.toAbsolutePath());
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // private 限制仅本类使用；static 表示无需实例；void 不返回值；Path path 与 String content 分别是路径和文本，throws IOException 声明可能出现的受检异常。
//     private static void write(Path path, String content) throws IOException {
//         // Files.writeString 接收路径、内容、字符集三个参数；UTF_8 明确中文编码，默认不存在则创建、存在则覆盖。
//         // 此 API 需要 Java 11 以上。
//         Files.writeString(path, content, StandardCharsets.UTF_8);
//     // 右大括号结束上方 方法 write 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // read 是私有静态方法，返回 String，接收 Path；throws IOException 让调用者处理读取失败，而不是误返回空字符串。
//     private static String read(Path path) throws IOException {
//         // Files.readString 以 UTF-8 一次读取整个文件，return 把结果交给调用者；适合小文件，大文件更适合逐行读取。
//         return Files.readString(path, StandardCharsets.UTF_8);
//     // 右大括号结束上方 方法 read 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 FileRoundTrip 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
