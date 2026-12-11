import java.util.NoSuchElementException;
import java.util.Scanner;

public class MaxFixedWindowSum {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            int n = in.nextInt();
            int k = in.nextInt();
            if (n < 0 || k < 1 || k > n) {
                throw new IllegalArgumentException("非法长度或 K");
            }
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = in.nextInt();
            }
            System.out.println(maxSum(a, k));
        } catch (NoSuchElementException | IllegalArgumentException e) {
            System.err.println("输入错误：" + (e.getMessage() == null ? "缺少数据或格式不正确" : e.getMessage()));
        }
    }

    private static long maxSum(int[] a, int k) {
        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += a[i];
        }
        long max = sum;
        for (int i = k; i < a.length; i++) {
            sum += (long) a[i] - a[i - k];
            if (sum > max) {
                max = sum;
            }
        }
        return max;
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 NoSuchElementException：读取不存在元素的运行时异常，Scanner 输入不足或格式错误可由此捕获。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.NoSuchElementException;
// // import 导入标准库中的 Scanner：将输入流中的文本切分为 token，并读取整数或字符串。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.Scanner;
//
// // public class 声明公开类 MaxFixedWindowSum，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class MaxFixedWindowSum {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // try-with-resources 在圆括号内创建 Scanner，System.in 是标准输入；无论正常结束还是异常退出，Scanner 都会自动关闭。
//         try (Scanner in = new Scanner(System.in)) {
//             // nextInt 读取下一个整数 token，赋值给 n（数组长度）；int 是 32 位有符号整数，非法字符或超范围数会触发输入异常。
//             int n = in.nextInt();
//             // 读取第二个整数 k；它表示第 K 大的名次或窗口长度，从 1 开始，必须不大于 n。
//             int k = in.nextInt();
//             // if 检查非法参数；逻辑或符号 || 只要一个条件为真就进入大括号，必须在分配数组前完成检查。
//             if (n < 0 || k < 1 || k > n) {
//                 // throw new 创建并抛出参数异常，中止当前正常路径，交由下方 catch 处理；不能把非法长度继续用于数组分配。
//                 throw new IllegalArgumentException("非法长度或 K");
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // int[] 表示整型数组引用；new int[n] 创建 n 个初始为 0 的单元，下标从 0 到 n-1。
//             int[] a = new int[n];
//             // for 的三个部分分别初始化 i 为 0、检查 i 小于 n、每轮 i++ 加一；避免写成 i <= n 导致越界。
//             for (int i = 0; i < n; i++) {
//                 // in.nextInt 读取一个整数，a[i] 用方括号定位当前元素，将输入写入数组；循环保证读取 n 个元素。
//                 a[i] = in.nextInt();
//             // 右大括号结束上方 for 循环 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // 调用 maxSum 计算所有长度恰好为 k 的连续子数组的最大和；println 可以直接打印 long，不应强制转回 int。
//             System.out.println(maxSum(a, k));
//         // catch 的竖线表示同时捕获两种不同异常；输入不足或非整数属于 NoSuchElementException 家族，长度不合法属于 IllegalArgumentException。
//         } catch (NoSuchElementException | IllegalArgumentException e) {
//             // System.err 是标准错误输出，不混入合法结果；三元运算符根据异常是否带消息选择默认提示或原消息。
//             System.err.println("输入错误：" + (e.getMessage() == null ? "缺少数据或格式不正确" : e.getMessage()));
//         // 右大括号结束上方 catch 异常处理 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 私有静态方法接收数组和合法窗口长度，返回 long；由 main 完成参数范围校验，避免累加超出 int 上限。
//     private static long maxSum(int[] a, int k) {
//         // long 是 64 位有符号整数，sum 表示当前窗口总和，初始为 0；多个 int 相加可能超过 int 的范围。
//         long sum = 0;
//         // 循环 i 从 0 到 k-1，先计算第一个完整窗口，不能多加下标 k 的元素。
//         for (int i = 0; i < k; i++) {
//             // 复合赋值 += 将当前 a[i] 加到 long sum 中，Java 会先提升 int 为 long 后计算。
//             sum += a[i];
//         // 右大括号结束上方 for 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // max 保存目前见过的最大窗口和；初始值必须是第一个窗口的真实和，而不是 0，否则全负数会出错。
//         long max = sum;
//         // 从下标 k 开始扫描余下元素，每轮右移一个位置；i 是即将进入窗口的新元素下标。
//         for (int i = k; i < a.length; i++) {
//             // 用 long 强制转换新元素再做减法，减去 a[i-k]（离开窗口的旧元素）；先提升类型可防止两个 int 相减时溢出。
//             sum += (long) a[i] - a[i - k];
//             // 若新窗口和 sum 大于历史最大值 max，就需要更新；相等时保留原结果即可。
//             if (sum > max) {
//                 // 将新的窗口和写入 max，使其始终表示已访问窗口的最大值。
//                 max = sum;
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//         // 右大括号结束上方 for 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // return 返回最终最大和；初始窗口 O(k)，每次滑动只做加减，整体 O(n)，无需重复遍历 k 个元素。
//         return max;
//     // 右大括号结束上方 方法 maxSum 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 MaxFixedWindowSum 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
