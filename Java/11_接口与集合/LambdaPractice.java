import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaPractice {
    public static void main(String[] args) {
        int threshold = 60;
        Predicate<Integer> pass = x -> x >= threshold;
        Function<String, Integer> len = x -> x.length();
        Consumer<String> show = x -> System.out.println(x);
        Supplier<String> make = () -> "ready";
        List<Integer> scores = Arrays.asList(59, 60, 92);
        show.accept("60: " + pass.test(60));
        show.accept("59: " + pass.test(59));
        show.accept("Java 长度: " + len.apply("Java"));
        show.accept("及格列表：" + filter(scores, pass));
        show.accept("空列表：" + filter(Collections.<Integer>emptyList(), pass));
        show.accept("默认标签：" + make.get());
    }

    static List<Integer> filter(List<Integer> list, Predicate<Integer> condition) {
        List<Integer> result = new ArrayList<>();
        for (Integer item : list) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 ArrayList：可动态增长的有序列表实现，支持 add 等操作。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.ArrayList;
// // import 导入标准库中的 Arrays：操作数组的工具类，本例用 asList 创建固定大小列表。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.Arrays;
// // import 导入标准库中的 Collections：集合辅助工具类，提供空列表等常用方法。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.Collections;
// // import 导入标准库中的 List：有序列表接口，泛型限制每个元素的类型。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.List;
// // import 导入标准库中的 Consumer：接收一个参数而不返回值的函数式接口，通过 accept 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Consumer;
// // import 导入标准库中的 Function：接收一个输入并返回一个结果的函数式接口，通过 apply 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Function;
// // import 导入标准库中的 Predicate：接收参数并返回布尔判断的函数式接口，通过 test 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Predicate;
// // import 导入标准库中的 Supplier：不接收参数而返回一个值的函数式接口，通过 get 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Supplier;
//
// // public class 声明公开类 LambdaPractice，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class LambdaPractice {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // int threshold 初始化为 60，表示及格线；后续 Lambda 捕获这个局部变量，因此它必须是 final 或事实上没有重新赋值。
//         int threshold = 60;
//         // Predicate<Integer> 是接收整数包装对象、返回 boolean 的函数式接口；x -> x >= threshold 表示将实参 x 自动拆箱后与及格线比较。
//         Predicate<Integer> pass = x -> x >= threshold;
//         // Function<String,Integer> 表示接收字符串并返回整数包装对象；x.length() 获取 UTF-16 代码单元数，箭头右边表达式自动作为返回值。
//         Function<String, Integer> len = x -> x.length();
//         // Consumer<String> 接收字符串但不返回值；Lambda 将 x 传入 println，实现可传递的输出行为。
//         Consumer<String> show = x -> System.out.println(x);
//         // Supplier<String> 不接收参数；空圆括号表示零参数，箭头右侧返回默认字符串 ready。
//         Supplier<String> make = () -> "ready";
//         // Arrays.asList 将三个自动装箱的 int 变为固定大小列表；可替换元素但不能增加或删除元素，此处只读取。
//         List<Integer> scores = Arrays.asList(59, 60, 92);
//         // pass.test(60) 调用 Predicate 验证边界 60，结果 true；show.accept 把拼接后的字符串交给输出行为。
//         show.accept("60: " + pass.test(60));
//         // 同理测试 59，结果 false，证明及格条件不是大于 59 之外的任意判断。
//         show.accept("59: " + pass.test(59));
//         // len.apply 调用 Function，把 Java 字符串转换为长度 4，再由 Consumer 输出。
//         show.accept("Java 长度: " + len.apply("Java"));
//         // filter 接收成绩列表和判断规则，生成新列表；show.accept 显示通过条件的 [60,92]。
//         show.accept("及格列表：" + filter(scores, pass));
//         // Collections.<Integer>emptyList() 显式指定空列表元素类型，传给同一筛选方法，验证空输入返回空列表。
//         show.accept("空列表：" + filter(Collections.<Integer>emptyList(), pass));
//         // make.get 执行 Supplier，无需传入实参，返回 ready；Consumer 负责显示该结果。
//         show.accept("默认标签：" + make.get());
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 静态 filter 方法返回 List<Integer>；list 是数据，condition 是可替换的 Predicate 规则，使筛选逻辑与具体条件分离。
//     static List<Integer> filter(List<Integer> list, Predicate<Integer> condition) {
//         // new ArrayList<> 创建可增长的新结果列表，菱形括号让编译器推断元素为 Integer；不会修改传入的 list。
//         List<Integer> result = new ArrayList<>();
//         // 增强 for 依次把列表中的每个 Integer 引用赋给 item；无需手动管理下标。
//         for (Integer item : list) {
//             // 调用 condition.test(item) 得到 boolean；只有满足传入规则的元素进入 if 代码块。
//             if (condition.test(item)) {
//                 // result.add(item) 将符合条件的元素追加到新列表末尾，保持输入顺序。
//                 result.add(item);
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//         // 右大括号结束上方 for 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // return 返回筛选后的新列表；即便输入为空也返回空列表，而非 null。
//         return result;
//     // 右大括号结束上方 方法 filter 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 LambdaPractice 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
