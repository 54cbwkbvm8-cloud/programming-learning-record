public class RulePractice {
    interface Rule {
        boolean test(int x);
    }

    static int count(int[] nums, Rule rule) {
        int c = 0;
        for (int x : nums) {
            if (rule.test(x)) {
                c++;
            }
        }
        return c;
    }

    public static void main(String[] args) {
        int[] nums = { 59, 60, 82 };
        Rule pass = x -> x >= 60;
        Rule even = x -> x % 2 == 0;
        System.out.println("偶数人数：" + count(nums, even));
        System.out.println("及格人数：" + count(nums, pass));
        System.out.println("空数组：" + count(new int[0], pass));
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // public class 声明公开类 RulePractice，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class RulePractice {
//     // 声明 RulePractice 内部的 Rule 接口，与独立 Rule.java 属于两个不同类型；保持原始练习结构，当前 count 使用这里的内部接口。
//     interface Rule {
//         // 接口抽象方法 test 接收 int x、返回 boolean；以分号结束而没有方法体，由 Lambda 提供具体判断行为。
//         boolean test(int x);
//     // 右大括号结束上方 Rule 接口 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 静态 count 接收整数数组 nums 和 Rule 规则，返回匹配元素数量；同一方法可以应用不同判断条件。
//     static int count(int[] nums, Rule rule) {
//         // int c 从 0 开始保存符合条件的元素个数；不要在循环内重新初始化。
//         int c = 0;
//         // 增强 for 依次把数组元素赋给 x，无须显式使用下标。
//         for (int x : nums) {
//             // rule.test(x) 执行调用者提供的判断行为；如果返回 true，进入 if 块。
//             if (rule.test(x)) {
//                 // c++ 将计数增加 1，只在条件成立时执行，避免把所有元素都算入。
//                 c++;
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//         // 右大括号结束上方 for 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // 遍历结束返回 c，空数组没有执行循环，因此返回 0。
//         return c;
//     // 右大括号结束上方 方法 count 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // 用数组初始化器创建三个成绩，下标 0、1、2；59 未及格，60 和 82 及格。
//         int[] nums = { 59, 60, 82 };
//         // Rule pass 的 Lambda 接收 x，判断 x 是否大于或等于 60，结果为 boolean；由于 Rule 只有一个抽象方法，编译器知道实现 test。
//         Rule pass = x -> x >= 60;
//         // x % 2 是除以 2 的余数，== 0 判断偶数；Lambda 把该判断作为另一种 Rule 实现。
//         Rule even = x -> x % 2 == 0;
//         // 把数组和 even 规则交给 count，返回两个偶数的数量并输出。
//         System.out.println("偶数人数：" + count(nums, even));
//         // 把同一个数组和 pass 规则传入 count，复用计数循环，输出两个及格人数。
//         System.out.println("及格人数：" + count(nums, pass));
//         // new int[0] 创建合法的空数组，count 返回 0，验证边界。
//         System.out.println("空数组：" + count(new int[0], pass));
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 RulePractice 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
