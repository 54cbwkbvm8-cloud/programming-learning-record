import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class IteratorPractice {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int n = input.nextInt();
            if (n < 0) {
                System.err.println("ERROR: count must be nonnegative");
                return;
            }
            List<Integer> list = new ArrayList<Integer>();
            for (int i = 0; i < n; i++) {
                list.add(input.nextInt());
            }
            int m = input.nextInt();
            if (m < 0) {
                System.err.println("ERROR: count must be nonnegative");
                return;
            }
            Map<String, Integer> map = new HashMap<String, Integer>();
            for (int i = 0; i < m; i++) {
                String id = input.next();
                int score = input.nextInt();
                map.put(id, score);
            }
            filterLowScores(list);
            System.out.println(list);
            printEntries(map);
        } catch (NoSuchElementException e) {
            System.err.println("ERROR: missing or invalid input");
        }
    }

    private static void filterLowScores(List<Integer> list) {
        java.util.Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() < 60) {
                it.remove();
            }
        }
    }

    private static void printEntries(Map<String, Integer> map) {
        java.util.Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}

// ==================== 详细中文注释版（仅供阅读，不参与编译） ====================
// // import 是导入声明，使本文件可直接使用 ArrayList 而不用写完整包名。
// // java.util 是 Java 标准库包；ArrayList 用于可动态扩容的有序列表实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.ArrayList;
// // import 是导入声明，使本文件可直接使用 HashMap 而不用写完整包名。
// // java.util 是 Java 标准库包；HashMap 用于基于哈希的映射实现，不保证遍历顺序。
// // 导入本身不创建对象，分号结束声明。
// import java.util.HashMap;
// // import 是导入声明，使本文件可直接使用 List 而不用写完整包名。
// // java.util 是 Java 标准库包；List 用于有序列表接口，支持按下标访问。
// // 导入本身不创建对象，分号结束声明。
// import java.util.List;
// // import 是导入声明，使本文件可直接使用 Map 而不用写完整包名。
// // java.util 是 Java 标准库包；Map 用于键与值的映射接口。
// // 导入本身不创建对象，分号结束声明。
// import java.util.Map;
// // import 是导入声明，使本文件可直接使用 NoSuchElementException 而不用写完整包名。
// // java.util 是 Java 标准库包；NoSuchElementException 用于表示输入已结束或无法取得所需元素；InputMismatchException 是其子类，因此也能处理整数格式错误。
// // 导入本身不创建对象，分号结束声明。
// import java.util.NoSuchElementException;
// // import 是导入声明，使本文件可直接使用 Scanner 而不用写完整包名。
// // java.util 是 Java 标准库包；Scanner 用于读取标准输入，支持 nextInt、next、nextLine 等方法。
// // 导入本身不创建对象，分号结束声明。
// import java.util.Scanner;
//
// // public 表示此顶层类对外可见，class 用来定义类（组织数据和方法的模板）。
// // IteratorPractice 负责练习迭代器安全删除与遍历映射；文件名必须为 IteratorPractice.java，左大括号开始类体。
// public class IteratorPractice {
//     // main 是 JVM 启动独立程序时调用的入口。
//     // public 对外可见，static 不用创建对象即可调用，void 不返回结果，String[] args 保存命令行参数；本练习使用标准输入或固定演示而不读取 args。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // try-with-resources 是带资源的异常处理语法；括号中 new Scanner(System.in) 创建读取标准输入的扫描器，input 保存其引用。
//         // 离开代码块（正常、return 或异常）时会自动关闭扫描器，避免遗漏 close。
//         try (Scanner input = new Scanner(System.in)) {
//             // int 是32位有符号整数，n 保存第一组元素或记录的数量。
//             // nextInt() 从 Scanner 读取下一个以空白分隔的整数；格式错误、超出 int 范围或输入结束会抛出异常。
//             // 等号初始化变量，分号结束语句。
//             int n = input.nextInt();
//             // if 根据括号中的布尔条件决定是否进入大括号内的代码。
//             // 小于号检查数量是否为负；负数不是合法的元素个数，必须在分配数组或循环之前拒绝。
//             if (n < 0) {
//                 // System.err 是标准错误输出流；println 输出括号中的字符串并换行。
//                 // 错误信息与正常结果 stdout 分开，避免污染正常数据输出。
//                 System.err.println("ERROR: count must be nonnegative");
//                 // return 不带值，立即结束 void main；非法数量不再继续读取或分配数组，Scanner 会由 try-with-resources 自动关闭。
//                 return;
//             // 右大括号结束 if (n < 0) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//             // List 是有序列表接口，Integer 是允许放入列表的元素类型；ArrayList 是可变长度数组实现，new 创建空列表。
//             // 这里保留显式泛型参数，避免把基本类型 int 写在尖括号中。
//             List<Integer> list = new ArrayList<Integer>();
//             // for 的三部分由分号隔开：声明下标 i=0、每轮前判断 i<n、每轮后 i++（加1）。
//             // 当 i 等于 n 时停止，刚好执行 n 次，避免访问长度为 n 的数组的非法下标。
//             for (int i = 0; i < n; i++) {
//                 // 先从输入读取整数，再自动装箱并追加到列表末尾。
//                 // ArrayList 会按需要扩容，与固定长度的 int[] 不同。
//                 list.add(input.nextInt());
//             // 右大括号结束 for (int i = 0; i < n; i++) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//             // m 表示第二组元素或记录的数量；nextInt() 消费下一个整数 token（以空白分隔的输入片段）。
//             // 不要把 m 与第一组的 n 混淆，否则后面的读取次数会错误。
//             int m = input.nextInt();
//             // 检查第二组数量 m 是否小于零；如果成立就执行下面的错误处理，否则跳过该块。
//             // 0 合法，不能把条件误写成小于等于零。
//             if (m < 0) {
//                 // System.err 是标准错误输出流；println 输出括号中的字符串并换行。
//                 // 错误信息与正常结果 stdout 分开，避免污染正常数据输出。
//                 System.err.println("ERROR: count must be nonnegative");
//                 // return 不带值，立即结束 void main；非法数量不再继续读取或分配数组，Scanner 会由 try-with-resources 自动关闭。
//                 return;
//             // 右大括号结束 if (m < 0) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//             // 声明从字符串学号到整数成绩的 Map，HashMap 通过散列查找键。
//             // String 和 Integer 是泛型类型；每个学号只能对应一个值，遍历顺序不保证是输入顺序。
//             Map<String, Integer> map = new HashMap<String, Integer>();
//             // 从下标0循环到 m-1。
//             // i++ 在每轮循环体结束后执行，m 为0则一次也不读；不能用 i<=m，否则会多读一项。
//             for (int i = 0; i < m; i++) {
//                 // String 是字符串类型，id 保存下一段非空白文本作为学号；next() 不会读取包含空格的完整姓名或学号。
//                 // 保留字符串可以避免丢失学号前导0。
//                 String id = input.next();
//                 // 读取当前学号对应的整数成绩；不限定0到100，因为原练习没有规定此范围。
//                 // 若文本不是有效 int，外层 catch 处理。
//                 int score = input.nextInt();
//                 // 以 id 为键保存 score；int 自动装箱为 Integer。
//                 // 如果学号已经存在，put 会覆盖旧成绩而非追加第二条记录。
//                 map.put(id, score);
//             // 右大括号结束 for (int i = 0; i < m; i++) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//             // 调用本类的静态方法，把列表引用传入；方法通过迭代器直接修改同一个列表，因此返回后 list 已移除低分元素，不需要重新赋值。
//             filterLowScores(list);
//             // println 调用列表的字符串表示，按当前顺序显示带方括号和逗号的元素；此时低分已删除。
//             System.out.println(list);
//             // 调用打印方法遍历 Map 中每一对学号和成绩，传入的是同一个 Map 对象的引用；方法不返回值。
//             printEntries(map);
//         // 左侧右大括号结束 try 块；catch 捕获输入不足异常及其子类 InputMismatchException（格式错误或整数溢出），e 保存异常对象。
//         // 只有发生匹配异常才进入该块，正常输入不会打印错误。
//         } catch (NoSuchElementException e) {
//             // 向标准错误流打印输入缺失或无效的提示。
//             // 此处不输出 Java 的异常调用栈，也不生成一个虚假的正常计算结果。
//             System.err.println("ERROR: missing or invalid input");
//         // 右大括号结束 catch (NoSuchElementException e) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//     // 右大括号结束 public static void main(String[] args) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 使用迭代器删除低于 60 分的元素
//     // 声明本类私有静态方法，void 表示不返回值；参数是存放 Integer 的 List 引用。
//     // 该方法的目的就是原地删除低于60的元素。
//     private static void filterLowScores(List<Integer> list) {
//         // Iterator 是迭代器接口，it 保存遍历位置与删除状态；iterator() 创建与 list 关联的迭代器。
//         // 不能在遍历时随意调用 list.remove，否则可能产生 ConcurrentModificationException。
//         java.util.Iterator<Integer> it = list.iterator();
//         // while 在每轮之前判断 hasNext() 是否还有未访问元素；true 才进入循环，false 则结束。
//         // hasNext 不会消耗元素，next 才会。
//         while (it.hasNext()) {
//             // next() 读取并前进到下一个 Integer，比较时自动拆箱；小于60才进入删除块，因此恰好60会保留。
//             // 每轮只能为当前元素调用一次 next，重复调用会跳过元素。
//             if (it.next() < 60) {
//                 // 使用迭代器自己的 remove 删除刚刚由 next 返回的元素，同时维护迭代状态。
//                 // 必须先 next 且每次 next 最多 remove 一次，否则可能出现 IllegalStateException。
//                 it.remove();
//             // 右大括号结束 if (it.next() < 60) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//         // 右大括号结束 while (it.hasNext()) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//     // 右大括号结束 private static void filterLowScores(List<Integer> list) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 使用迭代器遍历并打印 Map 的键值对
//     // 声明不返回值的私有静态方法，参数 map 将 String 键映射到 Integer 值；此方法只读取并打印条目，不改变 Map。
//     private static void printEntries(Map<String, Integer> map) {
//         // entrySet() 得到所有键值对的集合视图，iterator() 创建迭代器；Map.Entry<String,Integer> 表示一对键与值，外层 Iterator 的泛型就是这种条目对象。
//         java.util.Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
//         // while 在每轮之前判断 hasNext() 是否还有未访问元素；true 才进入循环，false 则结束。
//         // hasNext 不会消耗元素，next 才会。
//         while (it.hasNext()) {
//             // 读取当前键值对并前移迭代位置；entry 保存条目引用，随后可用 getKey 和 getValue 分别访问两部分。
//             Map.Entry<String, Integer> entry = it.next();
//             // getKey() 取学号，getValue() 取成绩；字符串加号将两者用一个空格连接，然后 println 换行。
//             // 此处加号是拼接而不是数学加法。
//             System.out.println(entry.getKey() + " " + entry.getValue());
//         // 右大括号结束 while (it.hasNext()) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//     // 右大括号结束 private static void printEntries(Map<String, Integer> map) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
// // 右大括号结束 public class IteratorPractice 的代码块。
// // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
// }
