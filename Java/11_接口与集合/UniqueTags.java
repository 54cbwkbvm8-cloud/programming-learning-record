import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class UniqueTags {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.hasNextLine() ? input.nextLine() : "";
        System.out.println(String.join(",", uniqueTags(line)));
        input.close();
    }

    private static List<String> uniqueTags(String line) {
        Set<String> tags = new LinkedHashSet<>();
        if (line != null) {
            for (String tag : line.split("[,;\\s]+")) {
                String trimmed = tag.trim();
                if (!trimmed.isEmpty()) {
                    tags.add(trimmed);
                }
            }
        }
        return new ArrayList<>(tags);
    }
}

// ==================== 详细中文注释版（仅供阅读，不参与编译） ====================
// // import 是导入声明，使本文件可直接使用 ArrayList 而不用写完整包名。
// // java.util 是 Java 标准库包；ArrayList 用于可动态扩容的有序列表实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.ArrayList;
// // import 是导入声明，使本文件可直接使用 LinkedHashSet 而不用写完整包名。
// // java.util 是 Java 标准库包；LinkedHashSet 用于保持首次插入顺序的去重集合实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.LinkedHashSet;
// // import 是导入声明，使本文件可直接使用 List 而不用写完整包名。
// // java.util 是 Java 标准库包；List 用于有序列表接口，支持按下标访问。
// // 导入本身不创建对象，分号结束声明。
// import java.util.List;
// // import 是导入声明，使本文件可直接使用 Scanner 而不用写完整包名。
// // java.util 是 Java 标准库包；Scanner 用于读取标准输入，支持 nextInt、next、nextLine 等方法。
// // 导入本身不创建对象，分号结束声明。
// import java.util.Scanner;
// // import 是导入声明，使本文件可直接使用 Set 而不用写完整包名。
// // java.util 是 Java 标准库包；Set 用于不允许重复元素的集合接口。
// // 导入本身不创建对象，分号结束声明。
// import java.util.Set;
//
// // public 表示此顶层类对外可见，class 用来定义类（组织数据和方法的模板）。
// // UniqueTags 负责按分隔符切分并去重标签；文件名必须为 UniqueTags.java，左大括号开始类体。
// public class UniqueTags {
//     // main 是 JVM 启动独立程序时调用的入口。
//     // public 对外可见，static 不用创建对象即可调用，void 不返回结果，String[] args 保存命令行参数；本练习使用标准输入或固定演示而不读取 args。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // Scanner 是读取输入的工具类；new 创建扫描器，System.in 是标准输入流，input 保存引用。
//         // 这里读一整行标签，允许空输入。
//         Scanner input = new Scanner(System.in);
//         // hasNextLine 检查是否还有一行；三元运算符只执行选中的分支，有输入就 nextLine 读取整行（含内部空格），否则使用空字符串，避免 EOF 异常。
//         String line = input.hasNextLine() ? input.nextLine() : "";
//         // 先调用 uniqueTags 获得去重列表，再用 String.join 将元素以英文逗号连接成字符串；println 输出一行，空列表得到空字符串。
//         System.out.println(String.join(",", uniqueTags(line)));
//         // 关闭 Scanner 并释放其输入资源；它也会关闭包装的 System.in，所以只适用于此独立程序结束处，不能关闭后再读取。
//         input.close();
//     // 右大括号结束 public static void main(String[] args) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 私有静态方法接收原始文本，返回存放 String 的 List；无需实例化 UniqueTags，输入为 null 时也会安全返回空列表。
//     private static List<String> uniqueTags(String line) {
//         // Set 接口表示不允许重复元素的集合，LinkedHashSet 还保留首次插入顺序；new 创建空集合，泛型约束元素是 String。
//         Set<String> tags = new LinkedHashSet<>();
//         // != 是不等比较，检查文本引用不是 null 才调用 split；空字符串并不等于 null，仍可以安全分割。
//         if (line != null) {
//             // split 使用正则表达式分割文本；方括号匹配逗号、分号或空白字符，+ 表示连续一个或多个。
//             // Java 字符串内双反斜杠生成正则需要的反斜杠；增强 for 依次访问各片段。
//             for (String tag : line.split("[,;\\s]+")) {
//                 // trim 返回去除首尾传统空白字符后的新字符串，原 tag 不会原地改变；trimmed 保存清理结果，便于下面排除空片段。
//                 String trimmed = tag.trim();
//                 // isEmpty 判断字符串长度是否为0，! 取反；仅非空标签才加入集合，避免连续分隔符或首尾空白造成空标签。
//                 if (!trimmed.isEmpty()) {
//                     // 把清理后的标签加入 Set；已有相同字符串时 add 不会重复插入，首次出现顺序不变。
//                     // 大小写仍敏感，因此 Java 与 java 是不同标签。
//                     tags.add(trimmed);
//                 // 右大括号结束 if (!trimmed.isEmpty()) 的代码块。
//                 // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//                 }
//             // 右大括号结束 for (String tag : line.split("[,;\\s]+")) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//         // 右大括号结束 if (line != null) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//         // 按 LinkedHashSet 的迭代顺序创建新的列表并返回；既保持去重结果顺序，又符合方法的 List<String> 返回类型。
//         return new ArrayList<>(tags);
//     // 右大括号结束 private static List<String> uniqueTags(String line) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
// // 右大括号结束 public class UniqueTags 的代码块。
// // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
// }
