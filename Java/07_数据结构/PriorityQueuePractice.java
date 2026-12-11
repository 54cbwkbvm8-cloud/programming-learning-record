import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueuePractice {
    public static void main(String[] args) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        q.offer(5);
        q.offer(1);
        q.offer(3);
        System.out.println("查看：" + q.peek());
        while (!q.isEmpty()) {
            System.out.println("取出： " + q.poll());
        }
        System.out.println("空队： " + q.poll());
        PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
        max.offer(5);
        max.offer(1);
        max.offer(3);
        System.out.println("最大堆顶：" + max.peek());
        PriorityQueue<Task> tasks = newTaskQueue();
        tasks.offer(new Task(2, 1));
        tasks.offer(new Task(1, 1));
        tasks.offer(new Task(3, 2));
        while (!tasks.isEmpty()) {
            Task next = tasks.poll();
            System.out.println("任务： " + next.getId());
        }
    }

    private static PriorityQueue<Task> newTaskQueue() {
        return new PriorityQueue<>(Comparator.comparingInt(Task::getPriority)
                .thenComparingInt(Task::getId));
    }

    static class Task {
        private final int id;
        private final int priority;

        Task(int id, int priority) {
            this.id = id;
            this.priority = priority;
        }

        int getId() {
            return id;
        }

        int getPriority() {
            return priority;
        }
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 Comparator：定义两个元素先后顺序的比较器接口。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.Comparator;
// // import 导入标准库中的 PriorityQueue：基于堆的优先队列，offer 入队、peek 查看、poll 取出。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.PriorityQueue;
//
// // public class 声明公开类 PriorityQueuePractice，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class PriorityQueuePractice {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // PriorityQueue<Integer> 创建默认小顶优先队列，泛型只能写包装类 Integer；队首总是最小值，不等于整个迭代顺序有序。
//         PriorityQueue<Integer> q = new PriorityQueue<>();
//         // offer 将整数 5 自动装箱后放入队列，内部维护堆性质；返回是否加入成功。
//         q.offer(5);
//         // 插入 1 后，1 比 5 小，会成为队首；不是按插入时间出队。
//         q.offer(1);
//         // 插入 3，当前最小值仍是 1；队列内部自动调整元素位置。
//         q.offer(3);
//         // peek 查看最小元素但不删除，输出 1；空队列时返回 null。
//         System.out.println("查看：" + q.peek());
//         // ! 取反 isEmpty 的布尔结果；只要队列非空就执行循环。
//         while (!q.isEmpty()) {
//             // poll 取出并删除当前最小元素，然后内部重新调整堆；循环依次输出 1、3、5。
//             System.out.println("取出： " + q.poll());
//         // 右大括号结束上方 while 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // 此时队列为空，poll 返回 null 而不抛异常；与 remove() 的空队列行为不同。
//         System.out.println("空队： " + q.poll());
//         // Comparator.reverseOrder 返回反向自然排序规则，传给构造器使较大的整数优先，得到最大堆语义。
//         PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
//         // 向最大优先队列加入 5，目前它是最大值。
//         max.offer(5);
//         // 加入 1，不改变当前最大队首 5。
//         max.offer(1);
//         // 加入 3，当前最大值仍为 5。
//         max.offer(3);
//         // peek 读取最大值 5，不移除队列中的元素。
//         System.out.println("最大堆顶：" + max.peek());
//         // 调用 newTaskQueue 构造能比较 Task 对象的优先队列；Task 没有实现 Comparable，必须提供排序规则。
//         PriorityQueue<Task> tasks = newTaskQueue();
//         // 创建 ID 为 2、优先级为 1 的任务，offer 将其加入任务堆。
//         tasks.offer(new Task(2, 1));
//         // 加入 ID 为 1、优先级同为 1 的任务，按次级规则 ID 1 将先于 ID 2。
//         tasks.offer(new Task(1, 1));
//         // 加入 ID 3、优先级 2 的任务；当前比较器采用较小数字优先，因此它排在前两个之后。
//         tasks.offer(new Task(3, 2));
//         // 当 tasks 非空时不断取出下一项任务；! 表示对空判断取反。
//         while (!tasks.isEmpty()) {
//             // poll 删除当前比较规则最靠前的 Task 对象，将其引用保存为 next；非空判断避免返回 null。
//             Task next = tasks.poll();
//             // 调用 next.getId 读取任务编号并输出，预期顺序为 1、2、3。
//             System.out.println("任务： " + next.getId());
//         // 右大括号结束上方 while 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 私有静态工厂方法返回 PriorityQueue<Task>，封装任务排序规则，使调用者不必重复设置比较器。
//     private static PriorityQueue<Task> newTaskQueue() {
//         // comparingInt(Task::getPriority) 按任务优先级整数升序比较；方法引用在比较时调用对应任务的 getter。
//         return new PriorityQueue<>(Comparator.comparingInt(Task::getPriority)
//                 // thenComparingInt 在主条件相同的情况下按 ID 升序比较，括号结束比较器和队列构造器，分号结束 return。
//                 .thenComparingInt(Task::getId));
//     // 右大括号结束上方 方法 newTaskQueue 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 静态嵌套类 Task 描述任务数据；static 表示不需要外部类实例即可创建任务对象。
//     static class Task {
//         // private final int id 保存不可重新赋值的任务编号，避免外部修改堆排序键。
//         private final int id;
//         // priority 保存固定优先级整数；若元素入堆后随意改变比较字段，堆不一定自动重新排序。
//         private final int priority;
//
//         // Task 构造方法接收任务编号和优先级，名称必须与类名一致且没有返回类型。
//         Task(int id, int priority) {
//             // this.id 表示对象字段，右侧 id 是形参，将输入编号写入当前对象。
//             this.id = id;
//             // this.priority 保存当前任务的优先级参数，供比较器后续使用。
//             this.priority = priority;
//         // 右大括号结束上方 方法 Task 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//
//         // 包级可见 getter 返回 int 编号，比较器和输出代码可调用。
//         int getId() {
//             // return 把 id 字段返回给调用者，不产生输出副作用。
//             return id;
//         // 右大括号结束上方 方法 getId 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//
//         // getter 返回整数优先级，供 comparingInt 使用。
//         int getPriority() {
//             // 返回当前任务的 priority 字段，作为主排序依据。
//             return priority;
//         // 右大括号结束上方 方法 getPriority 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 类 Task 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 PriorityQueuePractice 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
