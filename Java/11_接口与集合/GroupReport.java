import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupReport {
    public static void main(String[] args) {
        List<String> categories = List.of("Java", "SQL", "Java");
        System.out.println("类别计数：" + countCategories(categories));
        System.out.println("空分组：" + countCategories(List.of()));
        System.out.println("长度分组： " + groupByLength(categories));
    }

    static Map<String, Long> countCategories(List<String> categories) {
        return categories.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    static Map<Integer, List<String>> groupByLength(List<String> categories) {
        return categories.stream()
                .collect(Collectors.groupingBy(String::length));
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 List：有序列表接口，泛型限制每个元素的类型。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.List;
// // import 导入标准库中的 Map：键值对映射接口，按键查找值。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.Map;
// // import 导入标准库中的 Function：接收一个输入并返回一个结果的函数式接口，通过 apply 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Function;
// // import 导入标准库中的 Collectors：流收集器工具类，定义分组、计数等终止操作规则。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.stream.Collectors;
//
// // public class 声明公开类 GroupReport，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class GroupReport {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // List<String> 表示元素都是字符串的列表；List.of 创建不可修改的列表，故意让 Java 出现两次以验证分组统计。
//         List<String> categories = List.of("Java", "SQL", "Java");
//         // 调用 countCategories 将类别映射到次数，println 通过字符串拼接展示 Map 内容；不要假定 Map 的打印顺序固定。
//         System.out.println("类别计数：" + countCategories(categories));
//         // List.of() 创建空列表，传入统计方法检查没有记录时是否返回空 Map，而不是报错。
//         System.out.println("空分组：" + countCategories(List.of()));
//         // 调用 groupByLength，显示以字符串长度为键、同长度字符串为值的列表映射。
//         System.out.println("长度分组： " + groupByLength(categories));
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 声明静态方法，Map<String, Long> 指定键是类别、值是长整型包装类次数；参数 categories 是待统计的字符串列表。
//     static Map<String, Long> countCategories(List<String> categories) {
//         // stream() 从列表建立流处理管道，return 的表达式尚未结束，下一行继续链接终止操作；流本身不会改变原列表。
//         return categories.stream()
//                 // collect 执行收集；groupingBy 按 Function.identity() 返回的元素本身分类，counting 对每组计数为 Long，最终形成类别到次数的 Map。
//                 .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//     // 右大括号结束上方 方法 countCategories 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 返回 Map<Integer, List<String>>，表示长度到字符串列表的映射；外层泛型的两个参数分别为键和值，内层泛型约束列表成员。
//     static Map<Integer, List<String>> groupByLength(List<String> categories) {
//         // 创建 categories 的 Stream，后续使用收集器按长度分组，而不是按原字符串计数。
//         return categories.stream()
//                 // String::length 是未绑定实例方法引用，相当于 s -> s.length()；groupingBy 默认把同键元素收集为 List，保留组内遇到顺序。
//                 .collect(Collectors.groupingBy(String::length));
//     // 右大括号结束上方 方法 groupByLength 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 GroupReport 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
