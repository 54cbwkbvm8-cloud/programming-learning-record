public class CounterRace {

    static final int ROUNDS = 200;
    static final int THREADS = 4;
    static final int PER_THREAD = 10_000;
    static final int EXPECTED = THREADS * PER_THREAD;

    interface Counter {
        void increment();

        int get();
    }

    static class UnsafeWrong implements Counter {
        private int value;

        @Override
        public void increment() {
            value = value + 1;
        }

        @Override
        public int get() {
            return value;
        }
    }

    static class VolatileWrong implements Counter {
        private volatile int value;

        @Override
        public void increment() {
            value = value + 1;
        }

        @Override
        public int get() {
            return value;
        }
    }

    static class SyncRight implements Counter {
        private int value;

        @Override
        public synchronized void increment() {
            value++;
        }

        @Override
        public synchronized int get() {
            return value;
        }
    }

    static int runUnsafe(Counter counter) {
        Thread[] threads = new Thread[THREADS];
        for (int t = 0; t < THREADS; t++) {
            threads[t] = new Thread(() -> {
                for (int k = 0; k < PER_THREAD; k++) {
                    counter.increment();
                }
            });
            threads[t].start();
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
        return counter.get();
    }

    public static void main(String[] args) {
        int unsafeWrong = 0;
        for (int i = 0; i < ROUNDS; i++) {
            int result = runUnsafe(new UnsafeWrong());
            if (result != EXPECTED) {
                unsafeWrong++;
                System.out.println("unsafe " + i + ": " + result);
            }
        }

        int syncWrong = 0;
        for (int i = 0; i < ROUNDS; i++) {
            int result = runUnsafe(new SyncRight());
            if (result != EXPECTED) {
                syncWrong++;
                System.out.println("sync " + i + ": " + result);
            }
        }

        int volatileWrong = 0;
        for (int j = 0; j < ROUNDS; j++) {
            int result = runUnsafe(new VolatileWrong());
            if (result != EXPECTED) {
                volatileWrong++;
                System.out.println("volatile " + j + ": " + result);
            }
        }

        System.out.println("unsafe wrong:" + unsafeWrong + "/" + ROUNDS);
        System.out.println("sync wrong:" + syncWrong + "/" + ROUNDS);
        System.out.println("volatile wrong:" + volatileWrong + "/" + ROUNDS);
        if (syncWrong != 0) {
            throw new AssertionError("同步计数结果错误");
        }
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：CounterRace.java
// // 本文件作用：经典的“多线程竞态条件（Race Condition）”对比教学实验！
// // 启动 4 条线程，每条线程对同一个计数器加 10,000 次，理论正确结果应为 40,000。
// // 本程序故意对比三种写法，各跑 200 轮：
// //   1. UnsafeWrong（普通 int）：多线程同时读改写会互相覆盖，结果经常小于 40,000（证明不安全）；
// //   2. VolatileWrong（volatile int）：volatile 只管“看得到最新值”，不管“读改写三步合一”，依然会算错！
// //   3. SyncRight（synchronized 加锁）：同一时刻只允许一条线程操作，200 轮永远精准等于 40,000！
// // 注意：UnsafeWrong 和 VolatileWrong 的“算错”是本实验故意演示的现象，切勿误当作 bug 去“修成安全”！
// // ============================================================================
//
// // public 表示公开类；class 表示定义类；CounterRace（计数器竞态）是类名，与文件名一致。
// // 左大括号 { 表示 CounterRace 类定义开始。
// public class CounterRace {
//
//     // static（静态，全类共享一份）+ final（常量，初始化后绝不允许修改）+ int（整数）。
//     // ROUNDS（轮数）= 200：每种计数器都要重复做 200 轮实验，因为并发错误带有随机性，多跑几轮才容易稳定观测到。
//     // 常量名按 Java 规范习惯全部用大写字母，多个单词用下划线隔开。
//     static final int ROUNDS = 200;
//
//     // 常量 THREADS = 4：每轮实验同时派出 4 条工作线程去抢着操作同一个计数器。
//     static final int THREADS = 4;
//
//     // 常量 PER_THREAD = 10_000：每条线程要执行 10,000 次加 1 操作。
//     // 注意数字中间的下划线 _（Java 7+ 支持）纯属给人类看的“千位分隔符”，让 10000 更好读，计算机会自动忽略它！
//     static final int PER_THREAD = 10_000;
//
//     // 常量 EXPECTED（预期正确总和）= 4 * 10_000 = 40_000（星号 * 是乘法运算符）。
//     // 用公式而不是手写死 40000，好处是以后改 THREADS 或 PER_THREAD 时，预期值会自动跟着变，不容易改漏。
//     static final int EXPECTED = THREADS * PER_THREAD;
//
//     // interface（英语意为“接口”）用来制定一份“统一规范/合同”，只规定必须具备哪些功能，不写具体实现。
//     // Counter（计数器）接口让下面的三种计数器都能用同一套测试方法 runUnsafe(...) 来跑，这就是面向对象的“多态”。
//     // 左大括号 { 表示 Counter 接口定义开始。
//     interface Counter {
//         // 规定所有计数器都必须提供一个叫 increment（递增/加一）的无参方法，无返回值（void）。
//         // 接口里的方法默认都是 public abstract（公开且抽象的），结尾直接用分号 ; 而不是大括号。
//         void increment();
//
//         // 规定所有计数器都必须提供一个叫 get（获取当前计数值）的方法，返回一个 int 整数。
//         int get();
//
//     // 右大括号 } 表示 Counter 接口定义结束。
//     }
//
//     // 【实验组 1：普通不安全计数器】
//     // static class 表示静态内部类；implements Counter（implements 意为“实现”）表示它承诺遵守 Counter 接口的约定。
//     // 左大括号 { 表示 UnsafeWrong 类定义开始。
//     static class UnsafeWrong implements Counter {
//         // private（私有的）表示只有 UnsafeWrong 类内部代码能直接碰这个变量，防止外部乱改。
//         // int value 用来存放当前计数值；类的 int 成员变量不写初始值时，Java 会自动初始化为 0。
//         private int value;
//
//         // @Override 是“注解”（Annotation），告诉编译器：“下面这个方法是在重写/实现接口里规定的方法，请帮我检查名字和参数别拼错了！”
//         // 如果方法名拼错成 incremant()，加上 @Override 后编译器会立刻报错提醒。
//         @Override
//         // public void increment() 实现接口的加 1 方法，没有加任何线程安全保护（故意留作反面教材）。
//         // 左大括号 { 表示 increment 方法体开始。
//         public void increment() {
//             // 看起来只有一行“把 value 加 1 再存回 value”，但在 CPU 底层实际拆成 3 个独立步骤：
//             // 步骤① 从内存读出 value（例如读到 100）；步骤② CPU 算出 100 + 1 = 101；步骤③ 把 101 写回内存。
//             // 如果线程 A 和线程 B 同时读到 100，又先后把 101 写回去，加了两次却只涨了 1，凭空丢了一次计数！
//             value = value + 1;
//
//         // 右大括号 } 表示 UnsafeWrong.increment() 方法结束。
//         }
//
//         // @Override 标记下面的 get() 方法是对 Counter 接口中 get() 的实现。
//         @Override
//         // public int get() 返回当前计数器的数值。
//         // 左大括号 { 表示 get 方法体开始。
//         public int get() {
//             // return 把当前 value 的值交回给调用者。
//             return value;
//
//         // 右大括号 } 表示 UnsafeWrong.get() 方法结束。
//         }
//
//     // 右大括号 } 表示 UnsafeWrong 内部类定义结束。
//     }
//
//     // 【实验组 2：只加了 volatile 的错误计数器】
//     // 很多初学者误以为加上 volatile 就能让多线程计数变安全，这个类专门用来打破这个误区！
//     // 左大括号 { 表示 VolatileWrong 类定义开始。
//     static class VolatileWrong implements Counter {
//         // volatile（英语意为“易变的”）关键字只保证两件事：
//         // 1. 可见性：一条线程改了 value，其他线程立刻能从主内存看到新值（不读旧缓存）；2. 禁止指令重排。
//         // 但它【绝不保证原子性】——不能把“读 -> 加 1 -> 写”三步打包成不可打断的一步！
//         private volatile int value;
//
//         // @Override 标记此方法实现 Counter 接口的 increment()。
//         @Override
//         // 没有加锁的递增方法。
//         // 左大括号 { 表示 increment 方法体开始。
//         public void increment() {
//             // 虽然 value 是 volatile 的，但读、加 1、写回依然是 3 步！
//             // 两个线程仍然可能同时读到同一个最新值 100，各自算出 101 后写回，依然会丢失更新！
//             value = value + 1;
//
//         // 右大括号 } 表示 VolatileWrong.increment() 方法结束。
//         }
//
//         // @Override 标记此方法实现 Counter 接口的 get()。
//         @Override
//         // 返回当前 volatile 变量的值。
//         // 左大括号 { 表示 get 方法体开始。
//         public int get() {
//             // 返回 value。
//             return value;
//
//         // 右大括号 } 表示 VolatileWrong.get() 方法结束。
//         }
//
//     // 右大括号 } 表示 VolatileWrong 内部类定义结束。
//     }
//
//     // 【实验组 3：加了 synchronized 锁的正确线程安全计数器】
//     // SyncRight 实现 Counter 接口，用来展示正确的线程安全写法。
//     // 左大括号 { 表示 SyncRight 类定义开始。
//     static class SyncRight implements Counter {
//         // 私有整型变量 value，初始值默认为 0。
//         private int value;
//
//         // @Override 标记此方法实现 Counter 接口的 increment()。
//         @Override
//         // synchronized（英语意为“同步的”）是 Java 的“互斥锁”关键字！
//         // 加在实例方法上，相当于给当前计数器对象装了一把门锁：同一时刻只允许 1 条线程进屋执行 value++，
//         // 其他线程必须在门外排队等锁释放；并且离开同步块时会把最新结果刷回主内存，同时保证了【原子性】和【可见性】！
//         // 左大括号 { 表示 increment 方法体开始。
//         public synchronized void increment() {
//             // value++ 是 value = value + 1 的简写自增运算符；因为被 synchronized 门锁保护，读改写三步绝不会被其他线程插队。
//             value++;
//
//         // 右大括号 } 表示 SyncRight.increment() 方法结束，同时自动释放这把对象锁，让门外下一条线程进来。
//         }
//
//         // @Override 标记此方法实现 Counter 接口的 get()。
//         @Override
//         // get() 也加上 synchronized，确保读取时同样遵守锁的可见性规则，一定能看到最新写入的完整数值。
//         // 左大括号 { 表示 get 方法体开始。
//         public synchronized int get() {
//             // 返回线程安全的最终计数值。
//             return value;
//
//         // 右大括号 } 表示 SyncRight.get() 方法结束并释放锁。
//         }
//
//     // 右大括号 } 表示 SyncRight 内部类定义结束。
//     }
//
//     // 定义单轮并发实验执行器方法（参数类型为接口 Counter，所以三种计数器对象都可以直接传进来！）。
//     // 注：原方法名为 runUnsafe，虽然它也会用来跑 SyncRight，这里保留原名以完全兼容原始代码结构。
//     // 返回值 int 是 4 条线程全部跑完后，从计数器读出来的最终数字。
//     // 左大括号 { 表示 runUnsafe 方法体开始。
//     static int runUnsafe(Counter counter) {
//         // Thread[] 表示“线程数组类型”（一排连续的格子，每个格子装 1 个 Thread 对象）。
//         // new Thread[THREADS] 在内存里开辟长度为 4 的数组（下标为 0、1、2、3），存进变量 threads。
//         Thread[] threads = new Thread[THREADS];
//
//         // for 循环依次创建并启动全部 4 条线程（下标 t 依次取 0、1、2、3）。
//         // 左大括号 { 表示创建并启动线程的循环体开始。
//         for (int t = 0; t < THREADS; t++) {
//             // 给数组第 t 个格子放进一条新创建的 Thread 线程，线程任务通过 Lambda 表达式 () -> { ... } 定义。
//             threads[t] = new Thread(() -> {
//                 // 内层 for 循环：让这条线程把 counter.increment() 重复执行 PER_THREAD（10,000）次。
//                 // 左大括号 { 表示每条线程的累加循环体开始。
//                 for (int k = 0; k < PER_THREAD; k++) {
//                     // 调用传入计数器对象的加 1 方法（具体跑哪个版本，取决于传进来的是 UnsafeWrong、VolatileWrong 还是 SyncRight）。
//                     counter.increment();
//
//                 // 右大括号 } 表示内层 10,000 次循环结束。
//                 }
//
//             // }); 中：} 结束 Lambda 代码块，) 结束 new Thread(...) 调用，分号 ; 结束数组元素赋值语句。
//             });
//
//             // 调用 threads[t].start() 立刻启动刚创建的第 t 条线程，让它在后台开始疯狂加 1。
//             threads[t].start();
//
//         // 右大括号 } 表示启动 4 条线程的 for 循环结束。
//         }
//
//         // 增强 for 循环遍历数组 threads 里的每一条线程，让主线程把它们全部等完再查账。
//         // 左大括号 { 表示等待循环体开始。
//         for (Thread thread : threads) {
//             // try 块用来捕获 thread.join() 可能抛出的受检异常 InterruptedException。
//             // 左大括号 { 表示 try 块开始。
//             try {
//                 // thread.join() 让主线程停下等待当前这条 thread 执行完它的 10,000 次累加。
//                 // 如果不等待就直接读 counter.get()，线程还没算完就查账，连 SyncRight 也会读到偏小的中途数字！
//                 thread.join();
//
//             // } 结束 try 块；catch 捕获主线程等待期间被外部中断的异常。
//             // 左大括号 { 表示 catch 块开始。
//             } catch (InterruptedException e) {
//                 // 恢复当前线程的中断状态标志（并发编程标准做法）。
//                 Thread.currentThread().interrupt();
//
//                 // 把受检异常包装成 RuntimeException（非受检运行时异常）向外抛出，立刻中止这轮已被打断的实验。
//                 throw new RuntimeException(e);
//
//             // 右大括号 } 表示 catch 块和 try-catch 结构结束。
//             }
//
//         // 右大括号 } 表示等待所有线程结束的 for 循环结束。
//         }
//
//         // 此时 4 条线程全部完工，调用 counter.get() 取出最终总计数并返回给 main 方法核对。
//         return counter.get();
//
//     // 右大括号 } 表示 runUnsafe 方法定义结束。
//     }
//
//     // 程序启动入口 main 方法，依次对三种计数器各做 200 轮测试并统计出错次数。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) {
//         // 定义整型变量 unsafeWrong 并初始化为 0，用来统计 UnsafeWrong 在 200 轮中算错了多少轮。
//         int unsafeWrong = 0;
//
//         // 第 1 组 200 轮循环实验：测试普通不安全计数器 UnsafeWrong。
//         // 左大括号 { 表示第 1 组 for 循环开始。
//         for (int i = 0; i < ROUNDS; i++) {
//             // 每一轮都 new 一个全新的 UnsafeWrong()（从 0 开始数），交给 runUnsafe 跑完并把最终结果存入 result。
//             int result = runUnsafe(new UnsafeWrong());
//
//             // 判断实际算出的 result 是否不等于（!=）理论正确值 EXPECTED（40,000）。
//             // 左大括号 { 表示发现算错时的分支开始。
//             if (result != EXPECTED) {
//                 // 发现少算了，把错题计数器 unsafeWrong 加 1。
//                 unsafeWrong++;
//
//                 // 打印出错的是第几轮以及实际只数到了多少（通常明显小于 40000）。
//                 System.out.println("unsafe " + i + ": " + result);
//
//             // 右大括号 } 表示 if 分支结束。
//             }
//
//         // 右大括号 } 表示 UnsafeWrong 的 200 轮实验循环结束。
//         }
//
//         // 定义变量 syncWrong 初始化为 0，统计加锁的 SyncRight 在 200 轮中出错了几次（预期必须是 0）。
//         int syncWrong = 0;
//
//         // 第 2 组 200 轮循环实验：测试加锁的线程安全计数器 SyncRight。
//         // 左大括号 { 表示第 2 组 for 循环开始。
//         for (int i = 0; i < ROUNDS; i++) {
//             // 每轮新建一个 SyncRight 对象并用 4 条线程并发累加。
//             int result = runUnsafe(new SyncRight());
//
//             // 检查加锁版的结果是否不等于 40,000。
//             // 左大括号 { 表示 if 分支开始。
//             if (result != EXPECTED) {
//                 // 如果真的算错了（理论上不会发生），累计错误次数。
//                 syncWrong++;
//
//                 // 打印意外出错的轮次与结果。
//                 System.out.println("sync " + i + ": " + result);
//
//             // 右大括号 } 表示 if 分支结束。
//             }
//
//         // 右大括号 } 表示 SyncRight 的 200 轮实验循环结束。
//         }
//
//         // 定义变量 volatileWrong 初始化为 0，统计只加了 volatile 的计数器出错了几轮。
//         int volatileWrong = 0;
//
//         // 第 3 组 200 轮循环实验：测试 VolatileWrong（循环变量名为 j，与前两组的 i 作用完全相同）。
//         // 左大括号 { 表示第 3 组 for 循环开始。
//         for (int j = 0; j < ROUNDS; j++) {
//             // 每轮新建一个 VolatileWrong 对象并用 4 条线程并发累加。
//             int result = runUnsafe(new VolatileWrong());
//
//             // 检查结果是否偏离预期值 40,000。
//             // 左大括号 { 表示 if 分支开始。
//             if (result != EXPECTED) {
//                 // 累加 volatile 版的出错轮数。
//                 volatileWrong++;
//
//                 // 打印这一轮实际算出的错误数字（往往会发现 volatile 版出错率甚至非常高！）。
//                 System.out.println("volatile " + j + ": " + result);
//
//             // 右大括号 } 表示 if 分支结束。
//             }
//
//         // 右大括号 } 表示 VolatileWrong 的 200 轮实验循环结束。
//         }
//
//         // 打印第 1 组汇总结果：格式如 "unsafe wrong:9/200"（具体数字因 CPU 调度每次可能不同）。
//         System.out.println("unsafe wrong:" + unsafeWrong + "/" + ROUNDS);
//
//         // 打印第 2 组汇总结果：永远是 "sync wrong:0/200"，证明 synchronized 锁完全可靠。
//         System.out.println("sync wrong:" + syncWrong + "/" + ROUNDS);
//
//         // 打印第 3 组汇总结果：证明 volatile 不能代替锁来保证复合自增操作的原子性。
//         System.out.println("volatile wrong:" + volatileWrong + "/" + ROUNDS);
//
//         // 最后做一道自动化断言检验：检查加锁版本是否真的 0 失误。
//         // 左大括号 { 表示 if 判断开始。
//         if (syncWrong != 0) {
//             // 如果加锁版本竟然出现了哪怕 1 次错误，立刻抛出 AssertionError 让程序以失败退出并报警。
//             throw new AssertionError("同步计数结果错误");
//
//         // 右大括号 } 表示 if 判断结束。
//         }
//
//     // 右大括号 } 表示 main 方法执行结束，程序正常退出。
//     }
//
// // 最外层右大括号 } 表示 CounterRace 类的定义全部结束。
// }
