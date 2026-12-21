import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

public class PoolBasics {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            List<Future<Integer>> tickets = new ArrayList<>();
            for (int n : List.of(2, 3, 4)) {
                Future<Integer> f = pool.submit(() -> n * n);
                tickets.add(f);
            }
            for (Future<Integer> f : tickets) {
                System.out.println(f.get());
            }
        } finally {
            pool.shutdown();
        }
        try {
            pool.submit(() -> 0);
            throw new AssertionError("关闭后仍能接收任务 ");
        } catch (RejectedExecutionException e) {
            System.out.println("关闭后新任务被拒绝");
        }
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：PoolBasics.java
// // 本文件作用：零基础演示 Java“线程池”（Thread Pool）的基本用法：
// //   1. 用固定大小的线程池并发执行多个有返回值的计算任务；
// //   2. 通过 Future（取餐凭证）按顺序取回每个任务的计算结果；
// //   3. 在 finally 中安全关闭线程池（shutdown）；
// //   4. 验证线程池关闭后再提交新任务会被拒绝（抛出 RejectedExecutionException）。
// // ============================================================================
//
// // 导入动态数组列表 ArrayList，用来存放每个任务提交后返回的“取餐小票（Future）”。
// import java.util.ArrayList;
//
// // 导入 List 接口，作为列表变量的标准抽象类型。
// import java.util.List;
//
// // 导入 ExecutorService（执行器服务接口），它就是“线程池”在 Java 标准库里的核心操控接口。
// // 为什么要使用线程池？频繁 new Thread() 创建和销毁线程非常消耗资源，线程池能提前养好固定数量的“工人”重复干活。
// import java.util.concurrent.ExecutorService;
//
// // 导入 Executors（线程池工厂工具类），用来方便地创建各种常见类型的线程池（例如固定线程数线程池）。
// import java.util.concurrent.Executors;
//
// // 导入 Future（英语意为“未来”），代表一个异步任务的“结果凭证/取餐小票”。
// // 把任务交给线程池后，任务还在后台算，线程池会先立刻给你一张 Future 小票，等你需要结果时凭小票调用 get() 来取。
// import java.util.concurrent.Future;
//
// // 导入 RejectedExecutionException（拒绝执行异常），当线程池已经关闭却还硬塞新任务时，就会抛出这个异常。
// import java.util.concurrent.RejectedExecutionException;
//
// // public 表示公开类；class 表示定义类；PoolBasics（线程池基础）是类名，与文件名一致。
// // 左大括号 { 表示类定义开始。
// public class PoolBasics {
//     // 程序主入口 main 方法。
//     // throws Exception 声明本方法可能向外抛出异常（因为下面 f.get() 可能抛出 InterruptedException 和 ExecutionException）。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) throws Exception {
//         // Executors.newFixedThreadPool(2) 创建一个“固定拥有 2 名工人（线程）”的线程池，存入变量 pool。
//         // 即使后面提交了 3 个任务，也最多只有 2 个线程同时干活，第 3 个任务会自动在内部队列里排队等空闲工人。
//         ExecutorService pool = Executors.newFixedThreadPool(2);
//
//         // try-finally 结构用来保证“无论中间计算有没有报错，最后都一定会关闭线程池”。
//         // 初学者常见严重错误：忘记调用 pool.shutdown()，会导致线程池里的后台线程一直活着，整个 Java 程序永远卡住不退出！
//         // 左大括号 { 表示 try 代码块开始。
//         try {
//             // 创建一个列表 tickets（英语意为“票据/小票”），专门存放所有提交任务后拿到的 Future<Integer> 凭证。
//             // Future<Integer> 表示“这张小票将来取回来的结果是一个整数（Integer）”。
//             List<Future<Integer>> tickets = new ArrayList<>();
//
//             // List.of(2, 3, 4) 是 Java 9+ 提供的便捷写法，快速生成一个只读列表 [2, 3, 4]。
//             // for (int n : ...) 是增强 for 循环，依次让变量 n 等于 2、3、4，共循环 3 轮。
//             // 左大括号 { 表示循环体开始。
//             for (int n : List.of(2, 3, 4)) {
//                 // pool.submit(() -> n * n) 向线程池提交一个带返回值的任务（Callable Lambda）：计算 n 乘以 n。
//                 // submit 不会等算完才返回，而是瞬间返回一个 Future<Integer> 凭证 f，真正的乘法计算交给后台线程去做。
//                 // 注意：这里 n 是每轮独立的循环变量（等效 final），因此可以安全地被 Lambda 捕获使用。
//                 Future<Integer> f = pool.submit(() -> n * n);
//
//                 // 把这张凭证 f 按提交顺序（对应 2、3、4）放进 tickets 清单里，方便后面统一取结果。
//                 tickets.add(f);
//
//             // 右大括号 } 表示提交任务的 for 循环结束，此时 3 个计算任务都已交给线程池排队/执行。
//             }
//
//             // 第二个增强 for 循环：按提交顺序依次拿出 tickets 里的每一张凭证 f。
//             // 左大括号 { 表示取结果的循环体开始。
//             for (Future<Integer> f : tickets) {
//                 // f.get() 凭小票去取计算结果：
//                 // 如果后台线程已经算完，立刻拿到结果（4、9、16）；如果还没算完，当前主线程就在这里阻塞等待直到算完。
//                 // System.out.println(...) 把取出的整数打印出来并换行。
//                 // 注意：尽管 3 个任务在后台可能乱序完成，但因为我们按 tickets 顺序逐个调用 get()，输出顺序永远是 4、9、16！
//                 System.out.println(f.get());
//
//             // 右大括号 } 表示取结果的 for 循环结束。
//             }
//
//         // } 结束 try 块；finally（英语意为“最终/无论如何”）块里的代码不管上面是否发生异常都保证一定会执行。
//         // 左大括号 { 表示 finally 代码块开始。
//         } finally {
//             // pool.shutdown() 命令线程池进入“温和关闭”状态：
//             // 1. 不再接收任何新的任务；2. 把已经提交的任务全部执行完后，自动销毁所有工作线程，让程序顺利退出。
//             pool.shutdown();
//
//         // 右大括号 } 表示 finally 代码块结束。
//         }
//
//         // 下面这段 try-catch 用来故意验证“线程池关闭后，再提交新任务是否真的会被拒绝”。
//         // 左大括号 { 表示 try 代码块开始。
//         try {
//             // 在线程池已经 shutdown() 之后，故意再提交一个简单任务 () -> 0。
//             // 正常情况下，这一行会立刻抛出 RejectedExecutionException，直接跳进下面的 catch 块，不会执行下一行！
//             pool.submit(() -> 0);
//
//             // AssertionError（断言错误）表示“发生了绝对不该发生的事”。
//             // 如果上面那行没有抛异常、竟然真的接收了任务，程序就会走到这里主动抛错提醒我们测试失败。
//             throw new AssertionError("关闭后仍能接收任务 ");
//
//         // } 结束 try 块；catch (RejectedExecutionException e) 捕获预期的“任务被拒绝异常”。
//         // 左大括号 { 表示 catch 代码块开始。
//         } catch (RejectedExecutionException e) {
//             // 成功抓到拒绝异常，说明线程池关闭机制生效，打印确认信息。
//             System.out.println("关闭后新任务被拒绝");
//
//         // 右大括号 } 表示 catch 代码块结束。
//         }
//
//     // 右大括号 } 表示 main 方法执行结束，程序退出。
//     }
//
// // 最外层右大括号 } 表示 PoolBasics 类的定义全部结束。
// }
