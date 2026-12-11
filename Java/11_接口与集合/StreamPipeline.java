import java.util.List;
import java.util.stream.Stream;

public class StreamPipeline {
    public static void main(String[] args) {
        List<Integer> scores = List.of(45, 60, 90);
        System.out.println("加分：" + bonus(scores));
        System.out.println("原始：" + scores);
        System.out.println("清理：" + clean(List.of("Java", " ", "SQL")));
        Stream<Integer> once = scores.stream();
        System.out.println("第一次计数：" + once.count());
        try {
            once.count();
        } catch (IllegalStateException e) {
            System.out.println("重复消费：" + e.getClass().getSimpleName());
        }
    }


    private static List<Integer> bonus(List<Integer> scores) {
        return scores.stream()
                .map(score -> (int) Math.min(100L, (long) score + 5))
                .toList();
    }


    private static List<String> clean(List<String> words) {
        return words.stream()
                .filter(word -> !word.isBlank())
                .toList();
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 List：有序列表接口，泛型限制每个元素的类型。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.List;
// // import 导入标准库中的 Stream：一次性流式处理管道，支持中间操作和终止操作。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.stream.Stream;
//
// // public class 声明公开类 StreamPipeline，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class StreamPipeline {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // List.of 创建不可修改的 Integer 列表，整数会自动装箱；后续使用流得到新列表，不在原列表上改分。
//         List<Integer> scores = List.of(45, 60, 90);
//         // 调用 bonus 将每个成绩加 5 且上限为 100，输出结果 [50,65,95]。
//         System.out.println("加分：" + bonus(scores));
//         // 再次打印原始列表，验证 Stream.map 未修改 source 集合。
//         System.out.println("原始：" + scores);
//         // 创建含一个纯空格的字符串列表传给 clean；输出过滤后的 [Java,SQL]。
//         System.out.println("清理：" + clean(List.of("Java", " ", "SQL")));
//         // scores.stream() 创建一个可执行一次终止操作的 Stream<Integer>；once 是流对象，不是列表。
//         Stream<Integer> once = scores.stream();
//         // count 是终止操作，遍历或直接计算元素个数并消费流，结果 3；该流不能再执行第二次终止操作。
//         System.out.println("第一次计数：" + once.count());
//         // try 开始可能产生异常的代码块；一旦发生匹配异常，控制流跳到相应 catch，try 中余下语句不会继续执行。
//         try {
//             // 故意对已经消费的 once 再次 count，演示错误用法；不要在实际业务中复用已结束的流。
//             once.count();
//         // 捕获重复操作触发的 IllegalStateException；e 是异常对象，catch 仅处理这一类异常。
//         } catch (IllegalStateException e) {
//             // getClass().getSimpleName() 取得异常类的简单名称，拼接到输出，让学生识别复用 Stream 的错误。
//             System.out.println("重复消费：" + e.getClass().getSimpleName());
//         // 右大括号结束上方 catch 异常处理 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 不修改原始集合，返回加 5 分（上限 100）后的新集合
//     // 私有静态 bonus 接收整数成绩列表，返回新的整数列表；不改变原数据，调用者不需要创建对象。
//     private static List<Integer> bonus(List<Integer> scores) {
//         // stream 建立流管道，return 的结果由后续 map 和 toList 决定；此行未写分号，因为表达式仍继续。
//         return scores.stream()
//                 // map 对每个 score 执行转换；先转 long 再加 5，防止 int 溢出，Math.min 限制上限为 100，结果安全转回 int 并自动装箱。
//                 .map(score -> (int) Math.min(100L, (long) score + 5))
//                 // toList 是 Java 16 的终止操作，将转换结果收集为不可修改的列表；返回元素顺序与源流一致。
//                 .toList();
//     // 右大括号结束上方 方法 bonus 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 过滤掉空白字符串
//     // 私有静态 clean 接收字符串列表并返回新列表，负责去除完全空白的字符串，而非删除字符串内部空格。
//     private static List<String> clean(List<String> words) {
//         // 创建字符串流，为后续 filter 提供逐项处理入口。
//         return words.stream()
//                 // word.isBlank 检查空字符串或全部空白字符，! 对结果取反；filter 只保留非空白元素，不修改其内容。
//                 .filter(word -> !word.isBlank())
//                 // toList 消费流并收集筛选后的元素；原 words 不变，返回列表不可直接增删。
//                 .toList();
//     // 右大括号结束上方 方法 clean 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 StreamPipeline 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
