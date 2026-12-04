import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class UniqueIntersection {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int n = input.nextInt();
            if (n < 0) {
                System.err.println("ERROR: count must be nonnegative");
                return;
            }
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = input.nextInt();
            }
            int m = input.nextInt();
            if (m < 0) {
                System.err.println("ERROR: count must be nonnegative");
                return;
            }
            int[] b = new int[m];
            for (int i = 0; i < m; i++) {
                b[i] = input.nextInt();
            }
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (!list.contains(a[i]) && contains(b, a[i])) {
                    list.add(a[i]);
                }
            }
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    System.out.print(" ");
                }
                System.out.print(list.get(i));
            }
            System.out.println();
        } catch (NoSuchElementException e) {
            System.err.println("ERROR: missing or invalid input");
        }
    }

    private static boolean contains(int[] arr, int value) {
        for (int x : arr) {
            if (x == value) {
                return true;
            }
        }
        return false;
    }
}

// ==================== 详细中文注释版（仅供阅读，不参与编译） ====================
// // import 是导入声明，使本文件可直接使用 ArrayList 而不用写完整包名。
// // java.util 是 Java 标准库包；ArrayList 用于可动态扩容的有序列表实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.ArrayList;
// // import 是导入声明，使本文件可直接使用 List 而不用写完整包名。
// // java.util 是 Java 标准库包；List 用于有序列表接口，支持按下标访问。
// // 导入本身不创建对象，分号结束声明。
// import java.util.List;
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
// // UniqueIntersection 负责计算两个整数数组的去重交集；文件名必须为 UniqueIntersection.java，左大括号开始类体。
// public class UniqueIntersection {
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
//             // 创建长度为 n 的第一组整数数组 a。
//             // new 分配数组对象；方括号中的 n 是长度，不是最后一个下标，访问 a[n] 会越界。
//             int[] a = new int[n];
//             // for 的三部分由分号隔开：声明下标 i=0、每轮前判断 i<n、每轮后 i++（加1）。
//             // 当 i 等于 n 时停止，刚好执行 n 次，避免访问长度为 n 的数组的非法下标。
//             for (int i = 0; i < n; i++) {
//                 // 将下一个输入整数保存在第一组数组 a 的第 i 个位置；下标从0开始，由外层循环保证不越界。
//                 a[i] = input.nextInt();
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
//             // 创建长度为 m 的第二组整数数组 b，初值均为0；长度独立于 a，后面用它判断第一组数是否也存在于第二组。
//             int[] b = new int[m];
//             // 从下标0循环到 m-1。
//             // i++ 在每轮循环体结束后执行，m 为0则一次也不读；不能用 i<=m，否则会多读一项。
//             for (int i = 0; i < m; i++) {
//                 // 读取第二组数组的第 i 个整数，写入 b[i]；不要写成 a[i]，否则第一组数据会被覆盖。
//                 b[i] = input.nextInt();
//             // 右大括号结束 for (int i = 0; i < m; i++) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//             // 创建存放整数包装对象的空列表；左边声明接口类型，右边创建 ArrayList 实现，菱形 <> 自动推断 Integer。
//             // 元素按 add 的先后顺序保存。
//             List<Integer> list = new ArrayList<>();
//             // for 的三部分由分号隔开：声明下标 i=0、每轮前判断 i<n、每轮后 i++（加1）。
//             // 当 i 等于 n 时停止，刚好执行 n 次，避免访问长度为 n 的数组的非法下标。
//             for (int i = 0; i < n; i++) {
//                 // list.contains 检查结果中是否已有该整数，! 表示取反；&& 短路逻辑与，仅在尚未出现时才调用 contains 搜索 b。
//                 // 两个条件同时成立才追加，确保交集唯一且按 a 顺序输出。
//                 if (!list.contains(a[i]) && contains(b, a[i])) {
//                     // 把同时存在于两个数组且尚未输出的整数追加到结果列表；自动装箱为 Integer，后续相同数字会被 contains 拦截。
//                     list.add(a[i]);
//                 // 右大括号结束 if (!list.contains(a[i]) && contains(b, a[i])) 的代码块。
//                 // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//                 }
//             // 右大括号结束 for (int i = 0; i < n; i++) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//             // 从结果列表下标0开始遍历，size() 返回长度；i++ 每轮加1，输出所有去重后的交集元素。
//             for (int i = 0; i < list.size(); i++) {
//                 // 只有第二个及后续元素才进入此分支；第一个元素前不加空格，因此输出没有多余的前导空格。
//                 if (i > 0) {
//                     // print 输出一个空格但不换行，作为相邻整数之间的分隔符，不能改成 println 否则每个元素会分行。
//                     System.out.print(" ");
//                 // 右大括号结束 if (i > 0) 的代码块。
//                 // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//                 }
//                 // 读取结果列表第 i 个 Integer 并输出，不换行；空格由前一个条件块控制，避免尾部多余空格。
//                 System.out.print(list.get(i));
//             // 右大括号结束 for (int i = 0; i < list.size(); i++) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//             // 不传参数的 println 只输出换行符；即使交集为空也会输出一个空行，保持原程序的结果格式。
//             System.out.println();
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
//     // 私有静态辅助方法接收数组和要搜索的整数，返回 boolean 表示是否存在；不修改数组，供交集判断调用。
//     private static boolean contains(int[] arr, int value) {
//         // 增强 for 从头到尾读取数组每个整数到 x，不需要手动计算下标；若数组为空就直接跳过循环。
//         for (int x : arr) {
//             // 两个操作数都是 int，== 比较整数数值是否相等；找到目标时进入分支，不是赋值运算符 =。
//             if (x == value) {
//                 // 立即结束 contains 并报告目标存在；不必检查后续元素，避免无意义的继续扫描。
//                 return true;
//             // 右大括号结束 if (x == value) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//         // 右大括号结束 for (int x : arr) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//         // 所有元素都检查过仍未找到目标，返回 false；注意必须放在循环外，否则第一个元素不同就会错误提前结束。
//         return false;
//     // 右大括号结束 private static boolean contains(int[] arr, int value) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
// // 右大括号结束 public class UniqueIntersection 的代码块。
// // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
// }
