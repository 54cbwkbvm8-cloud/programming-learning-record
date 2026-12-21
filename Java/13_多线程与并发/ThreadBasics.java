public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            for (int i = 0; i < 3; i++) {
                System.out.println(Thread.currentThread().getName());
            }
        };
        Thread a = new Thread(task, "worker-A");
        Thread b = new Thread(task, "worker-B");
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("done");
        Thread demo = new Thread(() -> {
            System.out.println("执行者：" + Thread.currentThread().getName());
        }, "demo");
        demo.run();
        demo.start();
        demo.join();
        try {
            demo.start();
        } catch (IllegalThreadStateException e) {
            System.out.println(e.getClass().getSimpleName());
        }
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：ThreadBasics.java
// // 本文件作用：零基础演示 Java 多线程（Thread）的四大核心概念：
// //   1. 如何创建并启动多个线程同时工作（new Thread + start）；
// //   2. 如何让主线程等待子线程干完活再继续（join）；
// //   3. 直接调用 run() 和调用 start() 的本质区别（是否真的开启了新线程）；
// //   4. 同一个线程对象不能被 start() 两次，否则会抛出 IllegalThreadStateException。
// // ============================================================================
//
// // public 表示公开类；class 表示定义一个类；ThreadBasics（线程基础）是类名，与文件名一致。
// // 左大括号 { 表示类定义开始。
// public class ThreadBasics {
//     // main 是程序启动入口。
//     // throws InterruptedException（英语意为“可能抛出中断异常”）：
//     // 因为下面调用了 a.join()、b.join() 等等待方法，Java 强制要求调用方声明或捕获“等待被打断”的受检异常。
//     // 这里直接用 throws 交给 JVM 处理，让示例更简洁；如果删掉 throws 又不写 try-catch，会直接编译报错。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) throws InterruptedException {
//         // Runnable（英语意为“可运行的任务”）是 Java 内置的一个函数式接口，用来表示“一段待执行的工作内容”。
//         // task 是变量名，用来保存这份工作清单。
//         // () -> { ... } 是 Lambda 表达式（简写写法）：() 表示这项任务不需要参数，-> 读作“去执行”，大括号里是具体步骤。
//         // 注意：这一行只是“写好了一份工作说明书”，此时还没有任何线程开始执行里面的代码！
//         Runnable task = () -> {
//             // for 循环让这份任务把下面的打印动作重复执行 3 次（i 依次取 0、1、2）。
//             // int i = 0 初始化计数器；i < 3 是循环条件；i++ 每轮结束后让 i 加 1；左大括号 { 表示循环体开始。
//             for (int i = 0; i < 3; i++) {
//                 // Thread.currentThread() 获取“此刻正在执行这一行代码的那条线程对象”。
//                 // .getName() 取出那条线程的名字（比如 "worker-A" 或 "worker-B"）。
//                 // System.out.println(...) 把当前线程的名字打印到屏幕上并换行。
//                 System.out.println(Thread.currentThread().getName());
//
//             // 右大括号 } 表示 for 循环体结束，i 增加 1 后重新检查 i < 3。
//             }
//
//         // 右大括号加分号 }; 表示这个 Lambda 表达式（task 任务说明书）定义结束；分号是赋值语句必不可少的结尾！
//         // 初学者常见错误：忘记在 Lambda 结尾的大括号后面加分号 ;，导致语法错误。
//         };
//
//         // new Thread(task, "worker-A") 创建第 1 个线程对象，存入变量 a。
//         // 第 1 个参数 task 是交给它去做的任务；第 2 个参数 "worker-A" 是给这条线程起的名字，方便观察谁在干活。
//         // 注意：刚 new 出来的线程处于“新建状态（NEW）”，此时还没有真正开始跑！
//         Thread a = new Thread(task, "worker-A");
//
//         // 创建第 2 个线程对象 b，交给它相同的任务说明书 task，起名为 "worker-B"。
//         // 两个线程共用一份任务代码，但各自独立运行，互不干扰各自的局部变量 i。
//         Thread b = new Thread(task, "worker-B");
//
//         // 调用 a.start() 正式向操作系统申请启动线程 a。
//         // 计算机会在后台开启一条新的执行流去跑 task，同时主线程 main 不会停在这里等，会立刻继续往下执行下一行！
//         a.start();
//
//         // 调用 b.start() 启动线程 b。此时 worker-A、worker-B 和主线程 main 三条线可能同时并发运行！
//         // 由于操作系统调度线程的时机是不固定的，所以每次运行程序时，worker-A 和 worker-B 打印的先后顺序可能会不同。
//         b.start();
//
//         // a.join()（join 意为“加入/汇合”）让当前的主线程 main 停下来等待，直到线程 a 把它的 3 次打印全部做完为止。
//         // 如果删掉 join()，主线程可能会在 worker-A 还没打印完时就提前把下面的 "done" 打印出来了。
//         a.join();
//
//         // b.join() 让主线程继续等待，直到线程 b 也彻底执行结束。
//         // 只有等 a 和 b 全部完工，主线程才会继续执行第 14 行。
//         b.join();
//
//         // 此时可以 100% 确定 worker-A 和 worker-B 都已经结束，打印 "done"（英语意为“完成”）表示第一阶段实验结束。
//         System.out.println("done");
//
//         // 准备第二阶段对比实验：创建一个名为 "demo" 的新线程，任务是打印“到底是谁在执行这段代码”。
//         // 这里直接把 Lambda 表达式 () -> { ... } 写在了 new Thread(...) 的第 1 个参数位置。
//         Thread demo = new Thread(() -> {
//             // 打印 "执行者：" 拼接上当前执行该语句的真实线程名。
//             // 如果由 main 直接调用 run()，这里会打印 main；如果用 start() 启动，这里才会打印 demo！
//             System.out.println("执行者：" + Thread.currentThread().getName());
//
//         // }, "demo"); 中：} 结束 Lambda 代码块，逗号分隔第 2 个参数 "demo"（线程名），) 结束 new Thread 调用，; 结束语句。
//         }, "demo");
//
//         // 【关键教学对比 1】直接调用 demo.run()！
//         // 注意：这只是把 run() 当作普通方法调用，根本不会创建新线程！
//         // 执行者依然是主线程，所以屏幕会打印：执行者：main。
//         // 初学者最常见误区：以为调用线程的 run() 就是启动多线程，实际上必须调用 start()！
//         demo.run();
//
//         // 【关键教学对比 2】调用 demo.start()，这才是真正启动一条名为 "demo" 的新线程去执行上面的代码。
//         // 此时屏幕会打印：执行者：demo。
//         demo.start();
//
//         // 等待 demo 线程把打印执行完并进入“终止状态（TERMINATED）”。
//         demo.join();
//
//         // try（英语意为“尝试”）用于包裹下面“可能会报错（抛出异常）”的代码，防止整个程序意外崩溃。
//         // 左大括号 { 表示 try 监控代码块开始。
//         try {
//             // 【关键教学对比 3】故意对已经启动并结束的 demo 线程再次调用 start()！
//             // Java 规定：一条线程的一生只能 start() 一次，重复启动会立刻抛出 IllegalThreadStateException（非法线程状态异常）。
//             demo.start();
//
//         // } 结束 try 块；catch（英语意为“捕获”）用来接住指定类型的异常。
//         // IllegalThreadStateException 是异常类名，e 是保存该异常详细信息的变量名。
//         // 左大括号 { 表示异常处理代码块开始。
//         } catch (IllegalThreadStateException e) {
//             // e.getClass() 获取异常对象的类型信息，.getSimpleName() 取出不含包名的简短类名（即 "IllegalThreadStateException"）。
//             // 打印出来证明我们成功捕获到了“重复启动线程”触发的异常。
//             System.out.println(e.getClass().getSimpleName());
//
//         // 右大括号 } 表示 catch 异常处理块结束。
//         }
//
//     // 右大括号 } 表示 main 方法执行结束，程序退出。
//     }
//
// // 最外层右大括号 } 表示 ThreadBasics 类的定义全部结束。
// }
