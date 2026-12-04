import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class TaskDeque {
    private final Deque<String> task = new ArrayDeque<>();

    public void addNormal(String name) {
        task.addLast(name);
    }

    public void addUrgent(String name) {
        task.addFirst(name);
    }

    public List<String> snapshot() {
        return new ArrayList<>(task);
    }

    public String peekNext() {
        return task.peekFirst();
    }

    public String process() {
        return task.pollFirst();
    }

    public boolean isEmpty() {
        return task.isEmpty();
    }

    public static void main(String[] args) {
        TaskDeque tasks = new TaskDeque();
        tasks.addNormal("A");
        tasks.addNormal("B");
        tasks.addUrgent("urgent");
        System.out.println("待处理：" + tasks.snapshot());
        System.out.println("查看：" + tasks.peekNext());
        while (!tasks.isEmpty()) {
            System.out.println("处理：" + tasks.process());
        }
        System.out.println("空队取出：" + tasks.process());
        tasks.addNormal("single");
        System.out.println("单元素取出：" + tasks.process());
        System.out.println("现在为空：" + tasks.isEmpty());
    }
}

// ==================== 详细中文注释版（仅供阅读，不参与编译） ====================
// // import 是导入声明，使本文件可直接使用 ArrayDeque 而不用写完整包名。
// // java.util 是 Java 标准库包；ArrayDeque 用于基于可扩容数组的双端队列实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.ArrayDeque;
// // import 是导入声明，使本文件可直接使用 ArrayList 而不用写完整包名。
// // java.util 是 Java 标准库包；ArrayList 用于可动态扩容的有序列表实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.ArrayList;
// // import 是导入声明，使本文件可直接使用 Deque 而不用写完整包名。
// // java.util 是 Java 标准库包；Deque 用于可在首尾两端操作的队列接口。
// // 导入本身不创建对象，分号结束声明。
// import java.util.Deque;
// // import 是导入声明，使本文件可直接使用 List 而不用写完整包名。
// // java.util 是 Java 标准库包；List 用于有序列表接口，支持按下标访问。
// // 导入本身不创建对象，分号结束声明。
// import java.util.List;
//
// // public 表示此顶层类对外可见，class 用来定义类（组织数据和方法的模板）。
// // TaskDeque 负责演示双端队列和紧急任务优先处理；文件名必须为 TaskDeque.java，左大括号开始类体。
// public class TaskDeque {
//     // 使用双端队列：普通任务加到队尾，紧急任务加到队首
//     // Deque（double-ended queue）是双端队列接口，可在两端添加、读取和删除；ArrayDeque 是其可扩容实现，不接受 null 元素。
//     // final 固定引用，不代表队列内容不能改变。
//     private final Deque<String> task = new ArrayDeque<>();
//
//     /** 添加普通任务：入队尾 */
//     // 公开实例方法接收普通任务名称 name，不返回值；调用时操作当前 TaskDeque 对象自己的队列。
//     public void addNormal(String name) {
//         // addLast 把 name 加到队尾，原有任务顺序不变；普通任务因此遵循先进先出。
//         // ArrayDeque 不允许 null，传入 null 会抛异常。
//         task.addLast(name);
//     // 右大括号结束 public void addNormal(String name) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 添加紧急任务：入队首，优先处理 */
//     // 公开实例方法接收紧急任务名称；与普通任务入口分开，方便体现不同入队位置。
//     public void addUrgent(String name) {
//         // addFirst 把任务放在队首，下一次处理优先取到它；多个紧急任务会后加入的先处理，这是该程序原有策略。
//         task.addFirst(name);
//     // 右大括号结束 public void addUrgent(String name) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 查看当前队列内容（按处理顺序） */
//     // 返回当前队列内容的 List 快照；快照是独立列表，便于外部查看且不暴露内部队列。
//     public List<String> snapshot() {
//         // 将队列元素按迭代顺序复制到新 ArrayList 并返回；调用者修改列表结构不会改变内部队列。
//         // String 不可变，因此浅复制已足够。
//         return new ArrayList<>(task);
//     // 右大括号结束 public List<String> snapshot() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 查看下一个待处理任务，队列为空时返回 null */
//     // 公开方法返回下一个任务名称；不删除元素，空队列返回 null。
//     public String peekNext() {
//         // peekFirst 读取队首但不移除；为空时返回 null，与 getFirst 在空队抛异常的行为不同。
//         return task.peekFirst();
//     // 右大括号结束 public String peekNext() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 处理一个任务（从队首取出），队列为空时返回 null */
//     // 公开实例方法返回处理结果字符串；在 TaskDeque 中取出队首，在 UndoPractice 中还会记录操作历史。
//     public String process() {
//         // pollFirst 取出并删除队首元素；如果队列为空返回 null，避免 removeFirst 在空队列抛异常。
//         return task.pollFirst();
//     // 右大括号结束 public String process() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 队列是否为空 */
//     // boolean 是只有 true/false 的布尔类型；该方法供调用者判断队列是否没有待处理元素。
//     public boolean isEmpty() {
//         // 把内部队列 isEmpty() 的布尔结果返回；不改变任何任务，也不需要手动维护数量。
//         return task.isEmpty();
//     // 右大括号结束 public boolean isEmpty() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // main 是 JVM 启动独立程序时调用的入口。
//     // public 对外可见，static 不用创建对象即可调用，void 不返回结果，String[] args 保存命令行参数；本练习使用标准输入或固定演示而不读取 args。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // 创建 TaskDeque 实例并将引用赋给 tasks；字段初始化为一个新的空双端队列，后续通过此引用调用实例方法。
//         TaskDeque tasks = new TaskDeque();
//         // 通过 tasks 引用调用 addNormal 实例方法，把字符串 "A" 传作任务名称。
//         // 普通任务追加到队尾，保留已排队任务的顺序。
//         // 点号访问对象方法，分号结束调用。
//         tasks.addNormal("A");
//         // 通过 tasks 引用调用 addNormal 实例方法，把字符串 "B" 传作任务名称。
//         // 普通任务追加到队尾，保留已排队任务的顺序。
//         // 点号访问对象方法，分号结束调用。
//         tasks.addNormal("B");
//         // 通过 tasks 引用调用 addUrgent 实例方法，把字符串 "urgent" 传作任务名称。
//         // 紧急任务插在队首，优先处理。
//         // 点号访问对象方法，分号结束调用。
//         tasks.addUrgent("urgent");
//         // 先调用 tasks.snapshot()：取得当前任务快照，不改变任务。
//         // 再用 + 把返回结果与提示文本“待处理：”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("待处理：" + tasks.snapshot());
//         // 先调用 tasks.peekNext()：查看队首，不删除。
//         // 再用 + 把返回结果与提示文本“查看：”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("查看：" + tasks.peekNext());
//         // ! 是逻辑非，将“队列为空”取反；只要还有任务就进入循环。
//         // 每次 process 删除一个任务，最终队空时条件变 false 并停止。
//         while (!tasks.isEmpty()) {
//             // 先调用 tasks.process()：取出一个应处理任务；若无任务返回相应空队结果。
//             // 再用 + 把返回结果与提示文本“处理：”拼接，System.out.println 输出并换行；方法调用只发生一次。
//             System.out.println("处理：" + tasks.process());
//         // 右大括号结束 while (!tasks.isEmpty()) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//         // 先调用 tasks.process()：取出一个应处理任务；若无任务返回相应空队结果。
//         // 再用 + 把返回结果与提示文本“空队取出：”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("空队取出：" + tasks.process());
//         // 通过 tasks 引用调用 addNormal 实例方法，把字符串 "single" 传作任务名称。
//         // 普通任务追加到队尾，保留已排队任务的顺序。
//         // 点号访问对象方法，分号结束调用。
//         tasks.addNormal("single");
//         // 先调用 tasks.process()：取出一个应处理任务；若无任务返回相应空队结果。
//         // 再用 + 把返回结果与提示文本“单元素取出：”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("单元素取出：" + tasks.process());
//         // 先调用 tasks.isEmpty()：检查是否为空，返回布尔值。
//         // 再用 + 把返回结果与提示文本“现在为空：”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("现在为空：" + tasks.isEmpty());
//     // 右大括号结束 public static void main(String[] args) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
// // 右大括号结束 public class TaskDeque 的代码块。
// // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
// }
