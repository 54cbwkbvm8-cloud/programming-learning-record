import java.util.List;
import java.util.Locale;

public class StreamStats {
    public static void main(String[] args) {
        List<Integer> values = List.of(3, 1, 3, 2);
        System.out.println("去重升序：" + uniqueSorted(values));
        System.out.println("原始： " + values);
        List<Integer> scores = List.of(60, 90);
        System.out.println("平均分：" + displayAverage(scores));
        System.out.println("空平均：" + displayAverage(List.of()));
        System.out.println("及格数量： " + passCount(scores));
        System.out.println("组合报告： " + report(List.of(59, 90, 60, 90)));
    }


    static List<Integer> uniqueSorted(List<Integer> values) {
        return values.stream()
                .distinct()
                .sorted()
                .toList();
    }


    static String displayAverage(List<Integer> scores) {
        return scores.stream()
                .mapToInt(Integer::intValue)
                .average()
                .stream()
                .mapToObj(avg -> String.format(Locale.ROOT, "%.2f", avg))
                .findFirst()
                .orElse("无数据");
    }


    static long passCount(List<Integer> scores) {
        return scores.stream()
                .filter(score -> score >= 60)
                .count();
    }


    static String report(List<Integer> scores) {
        return "去重升序=" + uniqueSorted(scores)
                + ", 及格数量=" + passCount(scores)
                + ", 平均分=" + displayAverage(scores);
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 List：有序列表接口，泛型限制每个元素的类型。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.List;
// // import 导入标准库中的 Locale：语言地区设置，用 ROOT 获取稳定、不依赖系统地区的格式。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.Locale;
//
// // public class 声明公开类 StreamStats，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class StreamStats {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // List.of 创建含重复整数 3 的不可修改列表，用于演示去重和排序。
//         List<Integer> values = List.of(3, 1, 3, 2);
//         // 调用 uniqueSorted 得到 [1,2,3]，字符串拼接自动调用列表的 toString 展示结果。
//         System.out.println("去重升序：" + uniqueSorted(values));
//         // 打印原列表 [3,1,3,2]，检查之前的流操作没有原地排序或删除。
//         System.out.println("原始： " + values);
//         // 创建含 60、90 的成绩列表，作为平均值及及格统计的数据。
//         List<Integer> scores = List.of(60, 90);
//         // 调用 displayAverage 得到格式化后的字符串 75.00，而不是原始 double。
//         System.out.println("平均分：" + displayAverage(scores));
//         // 传入空列表，验证没有数据时返回无数据，而不是除以零或访问空 Optional。
//         System.out.println("空平均：" + displayAverage(List.of()));
//         // 调用 passCount 得到大于或等于 60 的成绩个数 2，返回类型为 long。
//         System.out.println("及格数量： " + passCount(scores));
//         // 使用含重复分数的列表生成组合报告，去重只影响展示列表，及格数和平均分仍按原始数据统计。
//         System.out.println("组合报告： " + report(List.of(59, 90, 60, 90)));
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 去重并按升序排列
//     // 静态方法 uniqueSorted 接收整数列表并返回去重升序的新列表，不原地修改 values。
//     static List<Integer> uniqueSorted(List<Integer> values) {
//         // 从 values 创建 Stream<Integer>，后面的点号链接中间及终止操作。
//         return values.stream()
//                 // distinct 是去重的中间操作，按 equals 判定重复元素并保留首次出现的项；此时尚未触发终止操作。
//                 .distinct()
//                 // sorted 按 Integer 的自然顺序（升序）排序流元素，不会重新排列原 List。
//                 .sorted()
//                 // toList 终止流并生成不可修改的 List，返回给调用者；需要 Java 16 及以上。
//                 .toList();
//     // 右大括号结束上方 方法 uniqueSorted 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 求平均分，空列表返回提示文本
//     // displayAverage 接收整数列表，返回格式化字符串；以文字方式同时表达数值和无数据状态。
//     static String displayAverage(List<Integer> scores) {
//         // 从成绩列表创建对象流，准备映射成原始整数流以使用数值统计 API。
//         return scores.stream()
//                 // mapToInt(Integer::intValue) 调用每个 Integer 的 intValue 取出基本 int，得到 IntStream，减少不必要的装箱。
//                 .mapToInt(Integer::intValue)
//                 // average 是终止操作，返回 OptionalDouble（可能无值的 double 容器）；空流不产生数值而不是返回 0。
//                 .average()
//                 // OptionalDouble.stream 将有值容器变成只有一个 double 的流，无值则变成空流，便于统一继续处理。
//                 .stream()
//                 // mapToObj 将 double 转为字符串；String.format 使用 Locale.ROOT 固定小数点，%.2f 表示保留两位小数，不依赖系统地区。
//                 .mapToObj(avg -> String.format(Locale.ROOT, "%.2f", avg))
//                 // findFirst 返回可能有值的 Optional<String>；若平均值存在就拿到格式化字符串，否则为空。
//                 .findFirst()
//                 // orElse 在 Optional 有值时返回该值，无值则返回无数据，结束方法的 return 表达式。
//                 .orElse("无数据");
//     // 右大括号结束上方 方法 displayAverage 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 统计及格（>= 60）数量
//     // passCount 接收整数成绩列表，返回 long 计数；计数用长整型与 Stream.count 的返回类型一致。
//     static long passCount(List<Integer> scores) {
//         // 建立新流，每次方法调用使用独立 Stream，不复用已消费的流。
//         return scores.stream()
//                 // filter 通过 Lambda 保留 score>=60 的项，60 属于及格；不去重，重复及格成绩也分别计数。
//                 .filter(score -> score >= 60)
//                 // count 是终止操作，返回筛选后元素数量，空列表得到 0。
//                 .count();
//     // 右大括号结束上方 方法 passCount 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 组合报告：去重升序 + 及格数量 + 平均分
//     // report 返回字符串，由三个独立的辅助方法的结果组成；参数是原始成绩列表。
//     static String report(List<Integer> scores) {
//         // 先调用 uniqueSorted 得到去重升序展示，字符串加号会将列表转换为文字；表达式下一行继续。
//         return "去重升序=" + uniqueSorted(scores)
//                 // 把原始成绩列表传给 passCount，不能把去重后的列表传入，否则重复成绩会少算。
//                 + ", 及格数量=" + passCount(scores)
//                 // 再用原始列表计算平均值并拼接到报告末尾，分号结束完整 return 语句。
//                 + ", 平均分=" + displayAverage(scores);
//     // 右大括号结束上方 方法 report 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 StreamStats 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
