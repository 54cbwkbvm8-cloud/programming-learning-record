import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureResults {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            List<Future<Integer>> tickets = new ArrayList<>();
            Callable<Integer> bad = () -> {
                throw new IllegalArgumentException("演示参数错误");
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
                    String reason;
                    if (cause == null) {
                        reason = e.getMessage();
                    } else if (cause.getMessage() != null) {
                        reason = cause.getMessage();
                    } else {
                        reason = cause.getClass().getSimpleName();
                    }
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
// // 文件名：FutureResults.java
// // 本文件作用：演示线程池中“部分任务成功、部分任务抛异常”时，如何通过 Future.get() 隔离异常：
// // 某个后台任务失败不会把整个主程序炸毁，也不会影响其他正常任务取回结果！
// // 修复亮点：
// //   1. 使用 Integer 接值避免任务返回 null 时自动拆箱报 NullPointerException；
// //   2. 安全判空 ExecutionException 的 cause 与 message，避免二次空指针或打印 "null"；
// //   3. 捕获 InterruptedException 恢复中断标记后加上 break，避免后续循环反复触发中断异常。
// // ============================================================================
//
// // 导入动态数组列表 ArrayList，用于按提交顺序存放每个任务对应的 Future 凭证。
// import java.util.ArrayList;
//
// // 导入 List 接口，作为列表引用的标准类型。
// import java.util.List;
//
// // 导入 Callable（可调用任务接口），与 Runnable 不同，Callable 允许任务“返回结果”并且可以“抛出异常”。
// import java.util.concurrent.Callable;
//
// // 导入 ExecutionException（执行异常）：当后台任务内部抛出了任何异常，Future.get() 都会把它装进这个“快递盒”里再抛给主线程。
// import java.util.concurrent.ExecutionException;
//
// // 导入 ExecutorService（线程池接口），用于提交任务和关闭线程池。
// import java.util.concurrent.ExecutorService;
//
// // 导入 Executors（线程池工厂类），用来快速创建固定线程数的线程池。
// import java.util.concurrent.Executors;
//
// // 导入 Future（异步结果凭证），用于获取对应任务的执行结果或内部异常。
// import java.util.concurrent.Future;
//
// // public 表示公开类；class 表示定义类；FutureResults 是类名，必须与文件名一致。
// // 左大括号 { 表示类定义开始。
// public class FutureResults {
//     // 程序主入口 main 方法，JVM 启动后从这里执行。
//     // 注意这里方法签名没有写 throws，因为所有受检异常（ExecutionException、InterruptedException）都在方法内部 try-catch 处理掉了。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) {
//         // 创建一个包含 2 条工作线程的固定线程池 pool。
//         ExecutorService pool = Executors.newFixedThreadPool(2);
//
//         // try-finally 确保最后一定执行 pool.shutdown()，防止后台线程滞留导致 JVM 无法退出。
//         // 左大括号 { 表示外层 try 块开始。
//         try {
//             // 创建清单 tickets，用来按顺序保存 4 个任务的 Future<Integer> 凭证。
//             List<Future<Integer>> tickets = new ArrayList<>();
//
//             // 定义一个一定会失败的 Callable<Integer> 任务，变量名叫 bad（英语意为“坏的/故障任务”）。
//             // () -> { ... } 是 Lambda 表达式，对应 Callable 接口里唯一的无参方法 call()。
//             // 左大括号 { 表示这个故障任务的代码块开始。
//             Callable<Integer> bad = () -> {
//                 // throw（英语意为“抛出”）主动制造一个 IllegalArgumentException（非法参数异常），附带中文原因“演示参数错误”。
//                 // 注意：当线程池执行这个任务时，这个异常不会直接打印在控制台，而是被悄悄存进对应的 Future 凭证里，等主线程调用 get() 时才报出来！
//                 throw new IllegalArgumentException("演示参数错误");
//
//             // }; 中：} 结束 Lambda 代码块，分号 ; 结束变量 bad 的赋值语句。
//             };
//
//             // 遍历列表 [1, 2, 3]，依次提交计算平方的任务，并在 n == 1 后额外插播 1 个故障任务 bad。
//             // 最终一共提交 4 个任务：任务1(1*1)、任务2(bad)、任务3(2*2)、任务4(3*3)。
//             // 左大括号 { 表示 for 循环体开始。
//             for (int n : List.of(1, 2, 3)) {
//                 // 提交计算 n * n 的正常任务，并将返回的 Future 凭证加入 tickets 清单。
//                 tickets.add(pool.submit(() -> n * n));
//
//                 // if 判断当前 n 是否等于 1（双等号 == 是相等判断）。
//                 // 左大括号 { 表示条件成立时执行的分支开始。
//                 if (n == 1) {
//                     // 在第 1 个任务之后紧接着提交故障任务 bad，把它作为“任务2”放入 tickets，测试异常隔离效果。
//                     tickets.add(pool.submit(bad));
//
//                 // 右大括号 } 表示 if 分支结束。
//                 }
//
//             // 右大括号 } 表示提交任务的 for 循环结束。
//             }
//
//             // 使用传统索引 for 循环逐一取出 tickets 里的 4 张凭证（下标 i 依次为 0、1、2、3）。
//             // 为什么这里用带下标 i 的 for 循环而不是增强 for？因为输出时要打印“任务1、任务2、任务3、任务4”，需要用到编号 (i + 1)！
//             // 左大括号 { 表示取结果循环体开始。
//             for (int i = 0; i < tickets.size(); i++) {
//                 // 内层 try-catch 写在循环里面！这是“异常隔离”的关键：
//                 // 即使任务2抛出异常被 catch 捕获了，也不会中断整个 for 循环，循环会照常继续取任务3和任务4的结果！
//                 // 左大括号 { 表示内层 try 块开始。
//                 try {
//                     // tickets.get(i) 拿出第 i 张凭证，再调用 .get() 阻塞等待并取回该任务的返回值。
//                     // 这里使用包装类型 Integer（而非原代码的 int）接收返回值，防止万一有任务返回 null 时自动拆箱抛出 NullPointerException！
//                     Integer value = tickets.get(i).get();
//
//                     // 如果上一行没抛异常，说明这个任务成功了！
//                     // 注意 (i + 1) 必须加圆括号！因为下标从 0 开始，不加括号的话 "任务" + i + 1 会拼成字符串 "任务01" 而不是 "任务1"！
//                     System.out.println("任务" + (i + 1) + " 成功 " + value);
//
//                 // } 结束 try 块；catch (ExecutionException e) 捕获“任务在后台执行过程中抛出的异常”。
//                 // 左大括号 { 表示执行异常处理块开始。
//                 } catch (ExecutionException e) {
//                     // e.getCause()（cause 意为“真正原因”）拆开 ExecutionException 外包装，取出任务里真正抛出的原始异常（这里是 IllegalArgumentException）。
//                     // Throwable 是 Java 中所有异常和错误的“老祖宗”类型。
//                     Throwable cause = e.getCause();
//
//                     // 先声明一个字符串变量 reason（原因），准备用来存放整理好的安全错误信息，避免空指针异常。
//                     String reason;
//
//                     // 第一重安全检查：如果拆出来发现根本没有内部原因（cause == null），就退而使用外层异常 e 自己的说明文字。
//                     // 左大括号 { 表示 if 分支开始。
//                     if (cause == null) {
//                         // 取出外层 ExecutionException 的错误消息存入 reason。
//                         reason = e.getMessage();
//
//                     // } 结束 if；else if（否则如果）继续检查：原始异常存在，且它自带的错误说明文字不是 null。
//                     // 左大括号 { 表示 else if 分支开始。
//                     } else if (cause.getMessage() != null) {
//                         // 取出原始异常的中文说明文字（本例中是“演示参数错误”），存入 reason。
//                         reason = cause.getMessage();
//
//                     // } 结束 else if；else（否则）表示原始异常存在，但构造时没写说明文字（getMessage() 为 null）。
//                     // 左大括号 { 表示 else 分支开始。
//                     } else {
//                         // 兜底方案：用原始异常的类名（如 "NullPointerException"）作为失败原因，避免打印出难懂的 "失败 null"。
//                         reason = cause.getClass().getSimpleName();
//
//                     // 右大括号 } 表示整组 if - else if - else 判断结束。
//                     }
//
//                     // 把任务编号和整理好的失败原因打印到控制台；之后循环会继续处理下一个任务，互不影响。
//                     System.out.println("任务" + (i + 1) + " 失败 " + reason);
//
//                 // } 结束 ExecutionException 处理块；catch (InterruptedException e) 捕获“主线程在等 get() 时被外部强行打断”的异常。
//                 // 左大括号 { 表示中断异常处理块开始。
//                 } catch (InterruptedException e) {
//                     // 【并发编程铁律】当 Java 抛出 InterruptedException 时，会顺手把当前线程的“中断标志位”清零。
//                     // 调用 Thread.currentThread().interrupt() 把中断标志重新设为 true，确保上层调用者能知道“刚才发生过中断”。
//                     Thread.currentThread().interrupt();
//
//                     // 打印哪一个任务在等待过程中被中断了。
//                     System.out.println("任务" + (i + 1) + " 被中断");
//
//                     // 【重要修复】break（英语意为“打破/跳出”）立刻跳出外层的 for 循环！
//                     // 为什么要加 break？原代码漏写了 break，由于上面刚重新设置了中断标记，
//                     // 如果继续下一轮循环调用 tickets.get(i + 1).get()，后面的任务也会立刻连续报错“被中断”！
//                     break;
//
//                 // 右大括号 } 表示 catch (InterruptedException) 块和整段内层 try-catch 结束。
//                 }
//
//             // 右大括号 } 表示取结果的 for 循环结束。
//             }
//
//         // } 结束外层 try 块；finally 块保证线程池必定关闭。
//         // 左大括号 { 表示 finally 块开始。
//         } finally {
//             // 温和关闭线程池，待已提交任务结束后释放所有线程资源，使程序正常退出。
//             pool.shutdown();
//
//         // 右大括号 } 表示 finally 块结束。
//         }
//
//     // 右大括号 } 表示 main 方法执行结束。
//     }
//
// // 最外层右大括号 } 表示 FutureResults 类的定义全部结束。
// }
