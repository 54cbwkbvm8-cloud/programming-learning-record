import java.util.ArrayList;
import java.util.List;

public class UndoPractice {
    public static void main(String[] args) {
        UndoPractice demo = new UndoPractice();
        demo.add("A", false);
        demo.add("B", false);
        demo.add("urgent", true);
        System.out.println("待处理： " + demo.snapshot());
        System.out.println("处理： " + demo.process());
        System.out.println("撤销： " + demo.undo());
        System.out.println("剩余： " + demo.snapshot());
        demo.add("A", false);
        demo.add("middle", false);
        demo.add("A", true);
        System.out.println("撤销同名： " + demo.undo());
        System.out.println("剩余： " + demo.snapshot());
    }

    private static final class Task {
        private final String name;
        private final boolean urgent;

        private Task(String name, boolean urgent) {
            this.name = name;
            this.urgent = urgent;
        }

        @Override
        public String toString() {
            return urgent ? name + "(紧急)" : name;
        }
    }

    private static final class Action {
        private static final String ADD = "ADD";
        private static final String PROCESS = "PROCESS";

        private final String type;
        private final Task task;
        private final int index;

        private Action(String type, Task task, int index) {
            this.type = type;
            this.task = task;
            this.index = index;
        }
    }

    private final List<Task> pending = new ArrayList<>();
    private final List<Action> history = new ArrayList<>();

    public void add(String name, boolean urgent) {
        Task task = new Task(name, urgent);
        pending.add(task);
        history.add(new Action(Action.ADD, task, -1));
    }

    public String process() {
        if (pending.isEmpty()) {
            return "没有待处理任务";
        }
        int index = nextIndex();
        Task task = pending.remove(index);
        history.add(new Action(Action.PROCESS, task, index));
        return task.toString();
    }

    public String undo() {
        if (history.isEmpty()) {
            return "没有可撤销的操作";
        }
        Action action = history.remove(history.size() - 1);
        if (Action.ADD.equals(action.type)) {
            removeSameInstance(action.task);
            return "撤销添加 " + action.task;
        }
        int index = Math.min(Math.max(action.index, 0), pending.size());
        pending.add(index, action.task);
        return "撤销处理 " + action.task;
    }

    public String snapshot() {
        return pending.toString();
    }

    private int nextIndex() {
        for (int i = 0; i < pending.size(); i++) {
            if (pending.get(i).urgent) {
                return i;
            }
        }
        return 0;
    }

    private void removeSameInstance(Task task) {
        for (int i = 0; i < pending.size(); i++) {
            if (pending.get(i) == task) {
                pending.remove(i);
                return;
            }
        }
    }
}

// ==================== 详细中文注释版（仅供阅读，不参与编译） ====================
// // import 是导入声明，使本文件可直接使用 ArrayList 而不用写完整包名。
// // java.util 是 Java 标准库包；ArrayList 用于可动态扩容的有序列表实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.ArrayList;
// // import 是导入声明，使本文件可直接使用 List 而不用写完整包名。
// // java.util 是 Java 标准库包；List 用于有序列表接口，支持按下标访问。
// // 导入本身不创建对象，分号结束声明。
// import java.util.List;
//
// // public 表示此顶层类对外可见，class 用来定义类（组织数据和方法的模板）。
// // UndoPractice 负责实现任务处理和后进先出撤销；文件名必须为 UndoPractice.java，左大括号开始类体。
// public class UndoPractice {
//     // main 是 JVM 启动独立程序时调用的入口。
//     // public 对外可见，static 不用创建对象即可调用，void 不返回结果，String[] args 保存命令行参数；本练习使用标准输入或固定演示而不读取 args。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // 创建撤销练习对象，demo 保存引用；pending 和 history 两个列表都随实例初始化，后续所有操作在同一个对象上发生。
//         UndoPractice demo = new UndoPractice();
//         // 调用 demo.add 创建名称为 "A" 的新 Task，布尔参数 false 表示普通任务。
//         // 任务加入 pending 尾部，并记录 ADD 操作；每次调用都会创建独立对象，同名也不等于同一实例。
//         demo.add("A", false);
//         // 调用 demo.add 创建名称为 "B" 的新 Task，布尔参数 false 表示普通任务。
//         // 任务加入 pending 尾部，并记录 ADD 操作；每次调用都会创建独立对象，同名也不等于同一实例。
//         demo.add("B", false);
//         // 调用 demo.add 创建名称为 "urgent" 的新 Task，布尔参数 true 表示紧急任务。
//         // 任务加入 pending 尾部，并记录 ADD 操作；每次调用都会创建独立对象，同名也不等于同一实例。
//         demo.add("urgent", true);
//         // 先调用 demo.snapshot()：取得当前任务快照，不改变任务。
//         // 再用 + 把返回结果与提示文本“待处理： ”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("待处理： " + demo.snapshot());
//         // 先调用 demo.process()：取出一个应处理任务；若无任务返回相应空队结果。
//         // 再用 + 把返回结果与提示文本“处理： ”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("处理： " + demo.process());
//         // 先调用 demo.undo()：撤销最近一次成功操作并返回说明。
//         // 再用 + 把返回结果与提示文本“撤销： ”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("撤销： " + demo.undo());
//         // 先调用 demo.snapshot()：取得当前任务快照，不改变任务。
//         // 再用 + 把返回结果与提示文本“剩余： ”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("剩余： " + demo.snapshot());
//         // 调用 demo.add 创建名称为 "A" 的新 Task，布尔参数 false 表示普通任务。
//         // 任务加入 pending 尾部，并记录 ADD 操作；每次调用都会创建独立对象，同名也不等于同一实例。
//         demo.add("A", false);
//         // 调用 demo.add 创建名称为 "middle" 的新 Task，布尔参数 false 表示普通任务。
//         // 任务加入 pending 尾部，并记录 ADD 操作；每次调用都会创建独立对象，同名也不等于同一实例。
//         demo.add("middle", false);
//         // 调用 demo.add 创建名称为 "A" 的新 Task，布尔参数 true 表示紧急任务。
//         // 任务加入 pending 尾部，并记录 ADD 操作；每次调用都会创建独立对象，同名也不等于同一实例。
//         demo.add("A", true);
//         // 先调用 demo.undo()：撤销最近一次成功操作并返回说明。
//         // 再用 + 把返回结果与提示文本“撤销同名： ”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("撤销同名： " + demo.undo());
//         // 先调用 demo.snapshot()：取得当前任务快照，不改变任务。
//         // 再用 + 把返回结果与提示文本“剩余： ”拼接，System.out.println 输出并换行；方法调用只发生一次。
//         System.out.println("剩余： " + demo.snapshot());
//     // 右大括号结束 public static void main(String[] args) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 内部任务类仅供 UndoPractice 使用；static 表示无须持有外层对象引用，final 禁止其他类继承它。
//     // 每个 Task 保存名字与紧急标志。
//     private static final class Task {
//         // 声明任务名称字段，String 保存文本，private 限制外部直接访问，final 确保构造完成后不能重新赋值；每个 Task 有自己的名称。
//         private final String name;
//         // 声明不可重新赋值的紧急标志字段；true 代表紧急任务，false 代表普通任务，由构造方法初始化。
//         private final boolean urgent;
//
//         // Task 的私有构造方法接收任务名和紧急标志，创建对象时执行；构造方法没有返回类型，不要写 void。
//         private Task(String name, boolean urgent) {
//             // 把参数 name 保存到当前对象的 name 字段；使用 this 区分同名参数与成员，不能只写 name=name。
//             this.name = name;
//             // 将参数 urgent 保存到当前对象字段；this 区分字段与同名参数，final 字段在构造阶段完成初始化。
//             this.urgent = urgent;
//         // 右大括号结束 private Task(String name, boolean urgent) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//
//         // 注解告诉编译器下一方法必须重写父类或接口已有方法；若拼错名称或签名，编译器会报告问题。
//         // 这里重写 Object.toString。
//         @Override
//         // 重写 Object 的公开方法，返回对象的可读字符串。
//         // 列表打印、字符串拼接会间接调用它，因此无需手工输出所有字段。
//         public String toString() {
//             // 三元运算符检查 urgent；为 true 时拼接紧急标记，否则直接返回名称。
//             // 此方法只生成文本，不会改变任务优先级。
//             return urgent ? name + "(紧急)" : name;
//         // 右大括号结束 public String toString() 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//     // 右大括号结束 private static final class Task 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 定义内部操作记录类，用来记住一次添加或处理；private 限制访问，static 不依赖外层实例，final 禁止继承。
//     private static final class Action {
//         // static 表示整个 Action 类共享，final 表示常量不能重新赋值；ADD 字符串用作添加操作类型标记，统一常量可以避免拼写不一致。
//         private static final String ADD = "ADD";
//         // 定义表示处理任务的共享字符串常量；撤销时根据操作类型决定删除任务还是恢复任务。
//         private static final String PROCESS = "PROCESS";
//
//         // 保存该历史记录的操作类型，值为 ADD 或 PROCESS；字段只在创建 Action 时初始化。
//         private final String type;
//         // 保存被操作的具体 Task 对象引用；同名任务仍是不同对象，保存引用才能精确撤销。
//         private final Task task;
//         // 保存处理前任务在 pending 的原始下标，便于恢复原位；添加记录使用 -1 表示没有需要恢复的下标。
//         private final int index;
//
//         // 定义私有构造方法，一次接收操作类型、任务引用和原始下标；创建记录时把三项信息绑定在同一个对象内。
//         private Action(String type, Task task, int index) {
//             // 将传入的操作类型赋给当前记录的 type 字段，供 undo 判断使用。
//             this.type = type;
//             // 将传入的任务引用保存到记录中，不会复制任务；撤销时可找到原来那个实例。
//             this.task = task;
//             // 保存传入的原始位置；撤销处理时利用此值把被删除的任务放回原来的位置。
//             this.index = index;
//         // 右大括号结束 private Action(String type, Task task, int index) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//     // 右大括号结束 private static final class Action 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 待处理队列，按加入顺序保存。 */
//     // 创建存放待处理任务的动态列表，按加入顺序保存；每次处理时扫描紧急标志决定真正处理顺序，列表显示顺序不一定等同处理顺序。
//     private final List<Task> pending = new ArrayList<>();
//     /** 操作历史，用于撤销。 */
//     // 创建保存操作记录的列表，尾部代表最近一次操作，利用后进先出实现撤销。
//     // final 固定列表引用，但允许增删记录。
//     private final List<Action> history = new ArrayList<>();
//
//     /** 新增任务；urgent 为 true 表示紧急任务，会被优先处理。 */
//     // 公开方法接受名称和紧急标志，不返回值；每次加入任务都同时记入待处理列表与历史列表。
//     public void add(String name, boolean urgent) {
//         // 调用 Task 构造方法新建任务对象；即使两次参数相同，new 也会产生不同实例，便于按引用撤销。
//         Task task = new Task(name, urgent);
//         // 把新任务引用追加到 pending 列表尾部；不立即重新排序，紧急优先规则由 nextIndex 决定。
//         pending.add(task);
//         // 创建 ADD 历史记录并追加到尾部，保存同一任务引用；-1 是无需恢复位置的占位值。
//         // 缺少此记录就不能撤销添加。
//         history.add(new Action(Action.ADD, task, -1));
//     // 右大括号结束 public void add(String name, boolean urgent) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 取出下一个任务：紧急任务优先，否则按先进先出。 */
//     // 公开实例方法返回处理结果字符串；在 TaskDeque 中取出队首，在 UndoPractice 中还会记录操作历史。
//     public String process() {
//         // isEmpty 检查待处理列表是否为空；空列表时不能使用下标0取任务，否则会越界。
//         if (pending.isEmpty()) {
//             // 直接结束 process 并返回提示字符串，不修改 pending 或 history，因此失败的处理操作不进入撤销历史。
//             return "没有待处理任务";
//         // 右大括号结束 if (pending.isEmpty()) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//         // 调用 nextIndex 计算应处理任务的实际下标；前面已经排除空列表，返回下标必在有效范围内。
//         int index = nextIndex();
//         // List.remove(int) 按下标删除元素并返回被删 Task 的引用；后续元素会向前移动。
//         // 保存返回值才能记录正确的任务。
//         Task task = pending.remove(index);
//         // 将处理操作、实际任务引用及删除前下标一起记录在历史末尾，为撤销时恢复原位置提供依据。
//         history.add(new Action(Action.PROCESS, task, index));
//         // 返回被处理任务的可读字符串；若紧急则带紧急标记，不再访问已经从 pending 删除的位置。
//         return task.toString();
//     // 右大括号结束 public String process() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 撤销最近一次操作：撤销添加则移除该任务，撤销处理则把任务放回原位。 */
//     // 声明公开撤销方法，返回说明文字；每次只撤销最近一次成功操作，使用后进先出规则。
//     public String undo() {
//         // 判断历史列表是否为空，防止访问不存在的末尾操作。
//         // 空历史时不修改任何状态。
//         if (history.isEmpty()) {
//             // 结束 undo 并返回提示；不会从空列表删除元素，也不新增历史。
//             return "没有可撤销的操作";
//         // 右大括号结束 if (history.isEmpty()) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//         // size() 得到历史记录数量，减1是最后一个有效下标；remove 删除并返回最近的 Action，历史由此像栈一样弹出一项。
//         Action action = history.remove(history.size() - 1);
//         // equals 比较字符串内容是否相等，判断是否为添加记录；以常量作调用者可避免 action.type 意外为空时抛空指针异常。
//         // 不能用 == 来可靠比较字符串内容。
//         if (Action.ADD.equals(action.type)) {
//             // 传入历史中保存的确切任务对象，按引用身份移除；即使多个任务同名，也不会误删其他实例。
//             removeSameInstance(action.task);
//             // 拼接撤销提示和任务对象的字符串表示，结束此方法；不会再执行下面恢复处理的分支。
//             return "撤销添加 " + action.task;
//         // 右大括号结束 if (Action.ADD.equals(action.type)) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//         // Math.max 先将下标限制为至少0，Math.min 再限制为不超过当前列表长度；List.add 允许在 size 位置追加。
//         // 正常逆序撤销下原始下标本来就有效，此处保留原防御性限制。
//         int index = Math.min(Math.max(action.index, 0), pending.size());
//         // 按下标插入原来被处理的任务引用；插入位置及之后的元素向后移动，从而恢复处理前的加入顺序。
//         pending.add(index, action.task);
//         // 返回撤销处理提示及恢复任务的文本，结束方法；此恢复操作本身不再写入历史，因此没有重做功能。
//         return "撤销处理 " + action.task;
//     // 右大括号结束 public String undo() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     /** 当前待处理任务的快照。 */
//     // 返回待处理列表的字符串快照，注意这里与 TaskDeque 的 List 快照不同，返回类型为 String。
//     public String snapshot() {
//         // 将列表按加入顺序转为字符串；列表会调用各 Task 的 toString，显示紧急标志，但不重新排序或删除任务。
//         return pending.toString();
//     // 右大括号结束 public String snapshot() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 私有辅助方法返回下一个应处理任务的下标；process 确保列表非空后才调用，方法本身不删除任务。
//     private int nextIndex() {
//         // 从列表头开始扫描，size() 是当前元素数量；i 每轮加1，严格小于 size 避免越界。
//         for (int i = 0; i < pending.size(); i++) {
//             // get(i) 读取第 i 个 Task，点号访问其 urgent 布尔字段；为 true 即找到最早加入的紧急任务。
//             if (pending.get(i).urgent) {
//                 // 立即返回第一个紧急任务的下标，不再扫描后续任务，因此同级紧急任务按加入顺序处理。
//                 return i;
//             // 右大括号结束 if (pending.get(i).urgent) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//         // 右大括号结束 for (int i = 0; i < pending.size(); i++) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//         // 没有紧急任务时返回0，即待处理列表的第一个位置。
//         // process 已排除空列表，因此这个下标有效。
//         return 0;
//     // 右大括号结束 private int nextIndex() 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 私有方法接收要删除的具体任务引用，不返回值；它寻找对象身份而不是比较任务名字。
//     private void removeSameInstance(Task task) {
//         // 从列表头开始扫描，size() 是当前元素数量；i 每轮加1，严格小于 size 避免越界。
//         for (int i = 0; i < pending.size(); i++) {
//             // 此处两个操作数是 Task 引用，== 判断是否指向同一实例；不是比较名字，也不是比较紧急标志。
//             // 这个规则保证撤销同名任务正确。
//             if (pending.get(i) == task) {
//                 // 按 int 下标删除已确认是同一实例的任务；删除后后续元素移动，因此下一行立即退出方法，避免继续扫描。
//                 pending.remove(i);
//                 // 立即结束 removeSameInstance；已删除目标对象，无需继续扫描，避免下标移动引起问题。
//                 return;
//             // 右大括号结束 if (pending.get(i) == task) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//         // 右大括号结束 for (int i = 0; i < pending.size(); i++) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//     // 右大括号结束 private void removeSameInstance(Task task) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
// // 右大括号结束 public class UndoPractice 的代码块。
// // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
// }
