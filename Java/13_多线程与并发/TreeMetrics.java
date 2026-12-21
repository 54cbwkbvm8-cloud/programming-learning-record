import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TreeMetrics {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            List<Future<Integer>> tickets = new ArrayList<>();
            Callable<Integer> bad = () -> {
                throw new RuntimeException("任务异常");
            };
            for (int n : List.of(1, 2, 3)) {
                tickets.add(pool.submit(() -> n * n));
                if (n == 1) {
                    tickets.add(pool.submit(bad));
                }
            }
            for (int i = 0; i < tickets.size(); i++) {
                try {
                    Integer value = tickets.get(i).get();
                    System.out.println("任务" + (i + 1) + " 成功 " + value);
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    Object reason = cause != null ? cause : e;
                    System.out.println("任务" + (i + 1) + " 失败 " + reason);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("任务" + (i + 1) + " 被中断");
                    break;
                }
            }
        } finally {
            pool.shutdown();
        }
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：TreeMetrics.java
// // 【特别提示】本文件名为 TreeMetrics（意为“二叉树指标”），但原始代码内容实际上是
// // 线程池与 Future 异常处理的演示（与 FutureResults.java 高度相似，仅异常类型与打印细节不同）。
// // 遵循“不未经确认擅自删除原有功能”的原则，这里完整保留原始执行逻辑，并修复了并发中断循环与空值安全问题。
// // 如需把本文件改写为真正的二叉树统计指标（节点数、叶节点数、总和等），确认后即可单独重构。
// // ============================================================================
//
// // 导入 ArrayList（动态数组列表），用于按提交顺序存放每个任务返回的 Future 凭证。
// import java.util.ArrayList;
//
// // 导入 List 接口，作为列表变量的标准抽象类型。
// import java.util.List;
//
// // 导入 Callable（有返回值、可抛异常的任务接口），用于定义能主动抛出异常的演示任务。
// import java.util.concurrent.Callable;
//
// // 导入 ExecutionException（执行异常），Future.get() 用它包裹后台任务内部抛出的真实异常。
// import java.util.concurrent.ExecutionException;
//
// // 导入 ExecutorService（线程池操控接口）。
// import java.util.concurrent.ExecutorService;
//
// // 导入 Executors（线程池工厂工具类），用于创建固定线程数的线程池。
// import java.util.concurrent.Executors;
//
// // 导入 Future（异步结果凭证），代表尚未完成或已完成的后台任务结果。
// import java.util.concurrent.Future;
//
// // public 表示公开类；class 表示定义类；TreeMetrics 是类名，必须与文件名 TreeMetrics.java 完全一致。
// // 左大括号 { 表示 TreeMetrics 类定义开始。
// public class TreeMetrics {
//     // Java 程序的固定启动入口 main 方法，JVM 从这里开始逐行执行代码。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) {
//         // 创建一个固定有 2 条工作线程的线程池 pool，用来并发执行后面提交的 4 个任务。
//         ExecutorService pool = Executors.newFixedThreadPool(2);
//
//         // try-finally 结构：确保无论 try 块内发生什么情况，最后都会执行 finally 中的 pool.shutdown() 关闭线程池。
//         // 左大括号 { 表示外层 try 块开始。
//         try {
//             // 创建清单 tickets（小票列表），用来存放所有任务提交后拿到的 Future<Integer> 凭证。
//             List<Future<Integer>> tickets = new ArrayList<>();
//
//             // 定义一个专门用来演示报错的 Callable<Integer> 任务，起名为 bad。
//             // 左大括号 { 表示这个 Lambda 任务的代码块开始。
//             Callable<Integer> bad = () -> {
//                 // 使用 throw 关键字抛出一个 RuntimeException（运行时异常），说明文字为“任务异常”。
//                 // 与 FutureResults.java 的区别之一：那边抛的是 IllegalArgumentException，这里抛的是 RuntimeException。
//                 throw new RuntimeException("任务异常");
//
//             // }; 中：} 结束 Lambda 代码块，分号 ; 结束变量 bad 的声明与赋值语句。
//             };
//
//             // 增强 for 循环依次遍历不可变列表 [1, 2, 3]，提交 3 个平方计算任务和 1 个故障任务（共 4 个任务）。
//             // 左大括号 { 表示 for 循环体开始。
//             for (int n : List.of(1, 2, 3)) {
//                 // 提交计算 n * n 的正常任务，并将返回的 Future 凭证放进 tickets 列表中。
//                 tickets.add(pool.submit(() -> n * n));
//
//                 // 当 n 等于 1（即刚提交完第 1 个任务）时，立刻插播提交故障任务 bad 作为第 2 个任务。
//                 // 左大括号 { 表示 if 条件分支开始。
//                 if (n == 1) {
//                     // 提交故障任务 bad，把它的凭证排在 tickets 的第 2 位（下标 1）。
//                     tickets.add(pool.submit(bad));
//
//                 // 右大括号 } 表示 if 分支结束。
//                 }
//
//             // 右大括号 } 表示提交任务的 for 循环结束。
//             }
//
//             // 索引 for 循环：从下标 i = 0 到 tickets.size() - 1，按顺序逐个取出 4 个任务的结果。
//             // 左大括号 { 表示取结果的 for 循环体开始。
//             for (int i = 0; i < tickets.size(); i++) {
//                 // 把 try-catch 放在循环内部，使每个任务的异常彼此隔离：第 2 个任务失败后，第 3、4 个任务仍能正常输出！
//                 // 左大括号 { 表示内层 try 块开始。
//                 try {
//                     // 取出第 i 张凭证并调用 .get() 获取任务结果。
//                     // 修复点：使用包装类 Integer（而非基本类型 int）接收结果，避免任务万一返回 null 时自动拆箱触发 NullPointerException。
//                     Integer value = tickets.get(i).get();
//
//                     // 任务正常结束，打印“任务编号 成功 计算结果”；(i + 1) 用括号确保先做加法再拼接字符串。
//                     System.out.println("任务" + (i + 1) + " 成功 " + value);
//
//                 // } 结束 try 块；catch (ExecutionException e) 捕获后台任务执行失败时抛出的封装异常。
//                 // 左大括号 { 表示 ExecutionException 处理块开始。
//                 } catch (ExecutionException e) {
//                     // 通过 e.getCause() 拆开 ExecutionException 外壳，拿到任务内部真正抛出的异常对象。
//                     Throwable cause = e.getCause();
//
//                     // 三元运算符（条件 ? 值1 : 值2）：如果 cause 不为 null 就使用 cause，否则退而使用外层异常 e 本身。
//                     // 这样既保留了原代码直接打印完整异常对象（例如 java.lang.RuntimeException: 任务异常）的风格，又防止了 cause 为 null 时打印 "null"。
//                     // Object 是 Java 中所有类的共同父类，用来承接 cause 或 e。
//                     Object reason = cause != null ? cause : e;
//
//                     // 打印任务编号与异常详情（Java 拼接对象时会自动调用它的 toString() 方法，输出“类名: 消息”）。
//                     System.out.println("任务" + (i + 1) + " 失败 " + reason);
//
//                 // } 结束 ExecutionException 处理块；catch (InterruptedException e) 捕获“等待任务结果时当前线程被中断”的情况。
//                 // 左大括号 { 表示中断处理块开始。
//                 } catch (InterruptedException e) {
//                     // 重新恢复当前线程的中断标志位，避免把中断信号吞掉。
//                     Thread.currentThread().interrupt();
//
//                     // 打印提示，说明等待当前任务时线程收到了中断请求。
//                     System.out.println("任务" + (i + 1) + " 被中断");
//
//                     // 【重要修复】使用 break 立即跳出 for 循环！
//                     // 否则因为上一行已经把中断标记重新点亮，后续每次调用 tickets.get(...).get() 都会立即再次触发中断异常。
//                     break;
//
//                 // 右大括号 } 表示 catch (InterruptedException) 块和整段内层 try-catch 结束。
//                 }
//
//             // 右大括号 } 表示取结果的 for 循环结束。
//             }
//
//         // } 结束外层 try 块；进入无论如何都会执行的 finally 清理块。
//         // 左大括号 { 表示 finally 块开始。
//         } finally {
//             // 关闭线程池，停止接收新任务并在已有任务完成后释放线程，保证 JVM 正常退出。
//             pool.shutdown();
//
//         // 右大括号 } 表示 finally 块结束。
//         }
//
//     // 右大括号 } 表示 main 方法执行结束。
//     }
//
// // 最外层右大括号 } 表示 TreeMetrics 类的定义全部结束。
// }
