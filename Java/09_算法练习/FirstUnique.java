import java.util.NoSuchElementException;
import java.util.Scanner;

public class FirstUnique {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int n = input.nextInt();
            if (n < 0) {
                System.err.println("ERROR: count must be nonnegative");
                return;
            }
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = input.nextInt();
            }
            Integer result = firstUnique(arr);
            if (result == null) {
                System.out.println("NONE");
            } else {
                System.out.println(result);
            }
        } catch (NoSuchElementException e) {
            System.err.println("ERROR: missing or invalid input");
        }
    }

    private static Integer firstUnique(int[] arr) {
        java.util.Map<Integer, Integer> counts = new java.util.LinkedHashMap<>();
        for (int value : arr) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
        }
        for (int value : arr) {
            if (counts.get(value) == 1) {
                return value;
            }
        }
        return null;
    }
}

// ==================== 详细中文注释版（仅供阅读，不参与编译） ====================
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
// // FirstUnique 负责查找第一个只出现一次的整数；文件名必须为 FirstUnique.java，左大括号开始类体。
// public class FirstUnique {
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
//             // int[] 是整数数组类型，arr 是引用；new int[n] 创建 n 个连续编号的整数位置，初始值为0。
//             // 下标从0到 n-1，n 为0时数组合法但无元素。
//             int[] arr = new int[n];
//             // for 的三部分由分号隔开：声明下标 i=0、每轮前判断 i<n、每轮后 i++（加1）。
//             // 当 i 等于 n 时停止，刚好执行 n 次，避免访问长度为 n 的数组的非法下标。
//             for (int i = 0; i < n; i++) {
//                 // 读取一个整数并写入 arr 中下标 i 的位置。
//                 // 方括号表示按下标访问数组；赋值会覆盖该位置原先的0。
//                 // 输入不足或不是 int 时进入外层异常处理。
//                 arr[i] = input.nextInt();
//             // 右大括号结束 for (int i = 0; i < n; i++) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//             // 调用 firstUnique，把数组引用 arr 作为实参传入。
//             // Integer 是 int 的包装类（对象类型），可用 null 表示没有结果；result 保存方法返回的引用，不能改成 int 后直接接收 null。
//             Integer result = firstUnique(arr);
//             // 用 == 判断 result 引用是否为空；null 表示没有任何只出现一次的整数，不等于0。
//             // 若直接拆箱空引用会抛出 NullPointerException。
//             if (result == null) {
//                 // 通过标准输出流的 println 打印固定字符串 NONE 并换行，表示不存在唯一元素，不是打印 null 或整数0。
//                 System.out.println("NONE");
//             // 右大括号结束 if 的真分支，else 表示前面的条件为 false 时执行此处；左大括号开始备选分支，两条路径不会同时执行。
//             } else {
//                 // 打印已找到的 Integer 数值并换行；外层 else 保证此处 result 不为空。
//                 System.out.println(result);
//             // 右大括号结束 else 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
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
//     // private 限定仅本类调用，static 表示无需创建 FirstUnique 对象；返回类型 Integer 支持整数与 null。
//     // 参数 int[] arr 接收待统计数组引用，大括号开始方法体。
//     private static Integer firstUnique(int[] arr) {
//         // Map 是键到值的映射接口；两个 Integer 分别是整数键和计数值。
//         // LinkedHashMap 是保持插入顺序的实现，<> 让编译器推断泛型参数；这里使用完整包名所以不需 import。
//         // 每个数字只对应一条计数记录。
//         java.util.Map<Integer, Integer> counts = new java.util.LinkedHashMap<>();
//         // 增强 for 循环依次读取 arr 的每个整数到局部变量 value；冒号可理解为“来自”。
//         // 它按数组原始顺序访问，不需要手写下标；对 value 重新赋值不会修改原数组元素。
//         for (int value : arr) {
//             // getOrDefault(value,0) 查找当前整数的旧次数，首次出现返回0；+1 计算新次数，put 把新值存回同一个键，自动装箱在 int 与 Integer 之间转换。
//             // 只调用 get 而不 put 不会更新 Map。
//             counts.put(value, counts.getOrDefault(value, 0) + 1);
//         // 右大括号结束 for (int value : arr) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//         // 增强 for 循环依次读取 arr 的每个整数到局部变量 value；冒号可理解为“来自”。
//         // 它按数组原始顺序访问，不需要手写下标；对 value 重新赋值不会修改原数组元素。
//         for (int value : arr) {
//             // get 取出该整数的出现次数；与 int 常量1比较时 Integer 自动拆箱，所以这里是数值比较。
//             // 前一轮已为每个数组元素建立计数，不会取到 null。
//             if (counts.get(value) == 1) {
//                 // 结束 firstUnique 方法并返回当前整数，Java 自动装箱为 Integer；由于按原数组顺序遍历，第一个满足条件的值即答案，后面不再检查。
//                 return value;
//             // 右大括号结束 if (counts.get(value) == 1) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//         // 右大括号结束 for (int value : arr) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//         // 整个查找循环都没有找到次数为1的数时，返回空引用表示没有结果；调用者必须先判断 null，而不能把它当作整数使用。
//         return null;
//     // 右大括号结束 private static Integer firstUnique(int[] arr) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
// // 右大括号结束 public class FirstUnique 的代码块。
// // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
// }
