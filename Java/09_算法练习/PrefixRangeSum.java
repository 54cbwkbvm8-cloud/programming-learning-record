import java.util.NoSuchElementException;
import java.util.Scanner;

public class PrefixRangeSum {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            int n = in.nextInt();
            int q = in.nextInt();
            if (n < 0 || q < 0 || (n == 0 && q > 0)) {
                throw new IllegalArgumentException("非法数组长度或查询数量");
            }
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = in.nextInt();
            }
            long[] p = build(a);
            for (int i = 0; i < q; i++) {
                int l = in.nextInt();
                int r = in.nextInt();
                System.out.println(rangeSum(p, l, r));
            }
        } catch (NoSuchElementException | IllegalArgumentException e) {
            System.err.println("输入错误：" + (e.getMessage() == null ? "缺少数据或格式不正确" : e.getMessage()));
        }
    }





    private static long[] build(int[] a) {
        long[] p = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) {
            p[i + 1] = p[i] + a[i];
        }
        return p;
    }






    private static long rangeSum(long[] p, int l, int r) {
        if (l < 0 || r < l || r > p.length - 2) {
            throw new IllegalArgumentException("invalid range: [" + l + ", " + r + "]");
        }
        return p[r + 1] - p[l];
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
// // public class 声明公开类 PrefixRangeSum，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class PrefixRangeSum {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // try-with-resources 在圆括号内创建 Scanner，System.in 是标准输入；无论正常结束还是异常退出，Scanner 都会自动关闭。
//         try (Scanner in = new Scanner(System.in)) {
//             // nextInt 读取下一个整数 token，赋值给 n（数组长度）；int 是 32 位有符号整数，非法字符或超范围数会触发输入异常。
//             int n = in.nextInt();
//             // 读取 q 表示区间查询次数，不是区间右端点；允许零次查询。
//             int q = in.nextInt();
//             // if 检查非法参数；逻辑或符号 || 只要一个条件为真就进入大括号，必须在分配数组前完成检查。
//             if (n < 0 || q < 0 || (n == 0 && q > 0)) {
//                 // throw new 创建并抛出参数异常，中止当前正常路径，交由下方 catch 处理；不能把非法长度继续用于数组分配。
//                 throw new IllegalArgumentException("非法数组长度或查询数量");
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
//             // build 根据数组 a 创建 long 前缀和数组 p，之后每次区间求和都可以直接使用该数组。
//             long[] p = build(a);
//             // for 重复 q 次；每轮读取一对端点并输出区间和，而不是每次重新构建前缀和。
//             for (int i = 0; i < q; i++) {
//                 // l 是闭区间左端点（零基下标），nextInt 读取用户输入的整数。
//                 int l = in.nextInt();
//                 // r 是闭区间右端点（包含该位置），与 l 一起传入 rangeSum 校验。
//                 int r = in.nextInt();
//                 // 调用 rangeSum 计算闭区间和，println 逐行输出 long 结果；若中途遇到非法区间，前面已输出的合法结果仍保留。
//                 System.out.println(rangeSum(p, l, r));
//             // 右大括号结束上方 for 循环 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//         // catch 同时处理输入缺失、整数格式错误及参数非法；前面 try 中任何此类异常会跳至这里，停止剩余查询。
//         } catch (NoSuchElementException | IllegalArgumentException e) {
//             // err.println 将错误写至标准错误；e.getMessage 为空则使用默认提示，三元运算符只选择一个分支。
//             System.err.println("输入错误：" + (e.getMessage() == null ? "缺少数据或格式不正确" : e.getMessage()));
//         // 右大括号结束上方 catch 异常处理 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     /**
//      * 构建前缀和数组：p[0] = 0，p[i + 1] = p[i] + a[i]。
//      * p 的长度为 a.length + 1。
//      */
//     // build 私有静态方法接收 int 数组，返回 long 数组；每个前缀值表示从头开始若干元素的总和。
//     private static long[] build(int[] a) {
//         // 创建长度为 a.length+1 的 long 数组，额外单元 p[0] 默认为 0，方便统一处理从下标 0 开始的查询。
//         long[] p = new long[a.length + 1];
//         // 循环遍历 a 的每个下标；a.length 是数组长度而非最后下标，条件必须使用小于号。
//         for (int i = 0; i < a.length; i++) {
//             // p[i+1] 等于前 i 项之和 p[i] 加当前 a[i]；long 运算防止 int 累加溢出，前缀数组下标比原数组多一位。
//             p[i + 1] = p[i] + a[i];
//         // 右大括号结束上方 for 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // 返回已填好的前缀数组引用，供 main 中多次查询复用。
//         return p;
//     // 右大括号结束上方 方法 build 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     /**
//      * 返回闭区间 [l, r] 的元素之和，即 p[r + 1] - p[l]。
//      *
//      * @throws IllegalArgumentException 当区间非法（l < 0、r < l 或 r 越界）时抛出
//      */
//     // rangeSum 接收前缀数组与两个零基闭区间端点，返回 long 区间总和；它不需要访问原数组。
//     private static long rangeSum(long[] p, int l, int r) {
//         // 拒绝负左端、反向区间或超过原数组末尾的右端；p 比 a 长一位，所以合法右端最大为 p.length-2。
//         if (l < 0 || r < l || r > p.length - 2) {
//             // 抛出参数异常，并通过字符串拼接展示实际端点，防止错误下标被用于数组访问。
//             throw new IllegalArgumentException("invalid range: [" + l + ", " + r + "]");
//         // 右大括号结束上方 if 条件分支 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // p[r+1] 包含从开头到 r 的和，减去不含 l 的 p[l]；正好留下 l 到 r，查询只需 O(1) 时间。
//         return p[r + 1] - p[l];
//     // 右大括号结束上方 方法 rangeSum 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 PrefixRangeSum 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
