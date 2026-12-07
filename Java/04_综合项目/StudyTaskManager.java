import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StudyTaskManager {
    public static final class Task {
        private final String name;
        private final String description;
        private final List<String> tags;
        private final int priority;
        private boolean completed;

        private Task(String name, String description, int priority, List<String> tags) {
            this.name = name;
            this.description = description;
            this.priority = priority;
            this.tags = Collections.unmodifiableList(new ArrayList<>(tags));
        }

        public String getId() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public int getPriority() {
            return priority;
        }

        public List<String> getTags() {
            return tags;
        }

        public boolean isCompleted() {
            return completed;
        }

        @Override
        public String toString() {
            return name + "(描述=" + description + ", 优先级=" + priority
                    + (tags.isEmpty() ? "" : ", 标签=" + tags)
                    + (completed ? ", 已完成)" : ", 待完成)");
        }
    }

    private final Map<String, Task> tasks = new LinkedHashMap<>();

    public static void main(String[] args) {
        StudyTaskManager manager = new StudyTaskManager();
        System.out.println("空系统：" + manager.listPending());
        System.out.println("新增B：" + manager.add("B", "复习Java", 2, "Java", "SQL", "Java"));
        System.out.println("新增A：" + manager.add("A", "算法练习", 2, "Java", "算法"));
        System.out.println("新增C：" + manager.add("C", "完成项目", 3, "项目"));
        System.out.println("重复A：" + manager.add("A", "重复任务", 9));
        System.out.println("查询A：" + manager.find("A"));
        System.out.println("查询X：" + manager.find("X"));
        System.out.println("原始待办：" + manager.listPending());
        System.out.println("排序待办：" + manager.listByPriority());
        System.out.println("排序后原队列：" + manager.listPending());
        System.out.println("完成任务A：" + manager.complete("A"));
        System.out.println("完成后待办：" + manager.listPending());
        System.out.println("完成后查询A：" + manager.find("A"));
        System.out.println("已完成任务：" + manager.listCompleted());
        System.out.println("再次完成A：" + manager.complete("A"));
        try {
            manager.add("", "无效任务", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("参数错误：" + e.getMessage());
        }
    }

    public boolean add(String name, String description, int priority, String... tags) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("任务名称不能为空");
        }
        if (tasks.containsKey(name)) {
            return false;
        }
        Set<String> uniqueTags = new LinkedHashSet<>();
        if (tags != null) {
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    uniqueTags.add(tag.trim());
                }
            }
        }
        Task task = new Task(name, description, priority, new ArrayList<>(uniqueTags));
        tasks.put(name, task);
        return true;
    }

    public Task find(String name) {
        return tasks.get(name);
    }

    public List<Task> listPending() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (!task.completed) {
                result.add(task);
            }
        }
        return result;
    }

    public List<Task> listByPriority() {
        List<Task> sorted = listPending();
        sorted.sort((a, b) -> {
            int comparison = Integer.compare(b.priority, a.priority);
            if (comparison != 0) {
                return comparison;
            }
            return a.name.compareTo(b.name);
        });
        return sorted;
    }

    public boolean complete(String name) {
        Task task = tasks.get(name);
        if (task == null || task.completed) {
            return false;
        }
        task.completed = true;
        return true;
    }

    public List<Task> listCompleted() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.completed) {
                result.add(task);
            }
        }
        return result;
    }
}

// ==================== 中文教学版（不参与编译） ====================
// // 导入 java.util 包中的 ArrayList（动态数组类），用于创建可增减元素的列表；import 不会创建对象，只让下文能使用简短类名。
// import java.util.ArrayList;
// // 导入 Collections（集合工具类），稍后使用 unmodifiableList 包装列表，使调用者不能通过返回值修改标签。
// import java.util.Collections;
// // 导入 LinkedHashMap（保持插入顺序的映射），用任务名称作为键保存任务对象，同时维持新增顺序。
// import java.util.LinkedHashMap;
// // 导入 LinkedHashSet（保持插入顺序的集合），重复标签只存一次且不打乱第一次出现的位置。
// import java.util.LinkedHashSet;
// // 导入 List（列表接口），它规定有序集合的通用方法；声明用接口、创建用 ArrayList，可降低对具体实现的依赖。
// import java.util.List;
// // 导入 Map（键值映射接口），通过键快速查找对应对象，不必每次遍历全部任务。
// import java.util.Map;
// // 导入 Set（集合接口），与 List 不同，它不允许相等元素重复存在。
// import java.util.Set;
//
// // public 表示类可以被外部代码访问，class 定义对象模板；公开类名必须与文件名 StudyTaskManager.java 一致。
// // 左大括号开始管理器类的范围。
// public class StudyTaskManager {
//     // 定义公开的静态嵌套类 Task：它描述一条任务，static 使创建 Task 不必携带外部管理器引用；final 禁止继承，避免子类改变任务行为。
//     // 公开类型允许测试直接访问 getter。
//     public static final class Task {
//         // private 限制外部直接访问；final 字段只能初始化一次；String 是字符串引用类型。
//         // name 既是显示名称又是唯一 ID，不能在加入 Map 后重新赋值。
//         private final String name;
//         // description 保存任务描述，和名称是两个独立字段；final 防止创建后重新赋值，String 对象本身不可变。
//         private final String description;
//         // List<String> 是只接收字符串的泛型列表引用；final 仅禁止重新绑定引用，不能单靠 final 阻止 add，因此构造时还需要只读包装。
//         private final List<String> tags;
//         // int 为 32 位有符号整数；priority 是调用者显式指定的优先级，数值越大越优先，不再由标签数量决定。
//         // final 防止外部任务状态被任意改动。
//         private final int priority;
//         // boolean 只能保存 true 或 false；实例字段未显式初始化时默认为 false，表示新任务未完成。
//         // 此字段不加 final，因为 complete 方法需要更新它。
//         private boolean completed;
//
//         // 构造方法与类同名、没有返回类型；private 限制只有管理器内部可创建任务。
//         // 圆括号中是四个形参，调用 new Task 时逐一传入。
//         // 左大括号开始初始化过程。
//         private Task(String name, String description, int priority, List<String> tags) {
//             // this 指当前正在创建的 Task 对象，this.name 是字段，右侧 name 是形参；赋值将传入名称引用保存到对象中，避免同名变量混淆。
//             this.name = name;
//             // 把描述参数赋给当前对象的 description 字段；如果误写 description = description，只会给形参自身赋值，字段没有得到初始化。
//             this.description = description;
//             // 将传入的整数优先级复制到对象字段，而不是计算标签个数；不同任务即使标签相同仍可有不同优先级。
//             this.priority = priority;
//             // 先 new ArrayList<>(tags) 复制列表结构，再用 Collections.unmodifiableList 返回禁止写入的视图；这样既与输入列表隔离，又禁止外部 add/remove。
//             // String 元素不可变，浅复制足够。
//             this.tags = Collections.unmodifiableList(new ArrayList<>(tags));
//         // 右大括号结束第 17 行开始的代码块（private Task(String name, String description, int priority, List<String> tags)）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//
//         // public getter 允许调用者读取任务 ID；String 是返回类型，无参数的圆括号表示无需传入数据，方法内部不修改任务。
//         public String getId() {
//             // return 将当前任务的 name 引用交给调用者并结束方法；这里约定 name 就是 ID，不另外维护可能不一致的第二个字段。
//             return name;
//         // 右大括号结束第 24 行开始的代码块（public String getId()）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//
//         // 定义读取描述的公开方法；名称 getDescription 体现 Java getter 命名习惯，返回类型必须与 description 兼容。
//         public String getDescription() {
//             // 返回该任务的描述字符串；由于 String 不可变，调用者不能通过它直接改变字段中的字符串。
//             return description;
//         // 右大括号结束第 28 行开始的代码块（public String getDescription()）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//
//         // 定义返回 int 的优先级读取方法；测试通过它检查重复 ID 是否误改原任务优先级。
//         public int getPriority() {
//             // 将 priority 的整数值返回给调用者；不会改变原字段，不能误返回标签数量。
//             return priority;
//         // 右大括号结束第 32 行开始的代码块（public int getPriority()）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//
//         // 定义返回 List<String> 的标签读取方法，泛型保证读取的元素是字符串，而非任意 Object。
//         public List<String> getTags() {
//             // 返回构造时创建的只读列表；调用者可以遍历和读取，但试图 add 会抛 UnsupportedOperationException，保护内部标签。
//             return tags;
//         // 右大括号结束第 36 行开始的代码块（public List<String> getTags()）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//
//         // 定义返回 boolean 的状态读取方法，is 前缀常用于布尔 getter；它只查询任务是否已经完成。
//         public boolean isCompleted() {
//             // 返回 completed 当前值；新任务为 false，完成操作成功后为 true。
//             // getter 自身不应改变状态。
//             return completed;
//         // 右大括号结束第 40 行开始的代码块（public boolean isCompleted()）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//
//         // Override 是注解，要求编译器验证下面的方法确实覆盖父类方法；toString 来自所有对象的父类 Object，拼错方法名会被发现。
//         @Override
//         // public String toString() 定义对象的文本表示，println 或 List.toString 在转换任务为字符串时会调用它；没有参数。
//         public String toString() {
//             // return 开始返回一个拼接表达式；+ 遇到字符串时执行连接，把名称、描述和整数优先级转换为可阅读文本。
//             // 此行未写分号因为表达式继续到后两行。
//             return name + "(描述=" + description + ", 优先级=" + priority
//                     // 三元运算符 条件 ? 真值 : 假值：tags.isEmpty() 为真时不显示标签，为假时拼接列表的文本。
//                     // 圆括号保证先计算条件表达式。
//                     + (tags.isEmpty() ? "" : ", 标签=" + tags)
//                     // 根据 completed 决定显示已完成或待完成，并补上右圆括号；末尾分号结束整条 return 语句，返回完整字符串。
//                     + (completed ? ", 已完成)" : ", 待完成)");
//         // 右大括号结束第 45 行开始的代码块（public String toString()）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//     // 右大括号结束第 10 行开始的代码块（public static final class Task）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // Map<String, Task> 表示键是字符串、值是 Task 引用；new LinkedHashMap<>() 创建空映射，菱形括号由编译器推断泛型。
//     // final 保持映射引用稳定，但允许 put 新任务。
//     private final Map<String, Task> tasks = new LinkedHashMap<>();
//
//     // main 是 JVM 启动程序的入口；public 允许访问、static 无需预先创建对象、void 无返回值、String[] args 是命令行参数数组，本演示不使用它。
//     public static void main(String[] args) {
//         // new StudyTaskManager() 创建独立管理器，其 tasks 映射最初为空；等号把对象引用保存到局部变量 manager，后续通过点号调用实例方法。
//         StudyTaskManager manager = new StudyTaskManager();
//         // 调用 listPending() 取得空列表，再通过 + 拼接标题，System.out.println 输出并换行；预期显示 []，不会新增任务。
//         System.out.println("空系统：" + manager.listPending());
//         // 调用 add 传入 B、描述、优先级 2 和三个标签；重复 Java 应被去重。
//         // println 输出 boolean 成功状态，任务本身可以稍后查询。
//         System.out.println("新增B：" + manager.add("B", "复习Java", 2, "Java", "SQL", "Java"));
//         // 加入 A 并显式设置同样的优先级 2，便于演示优先级相同时按 ID 排序，而不是保持插入顺序。
//         System.out.println("新增A：" + manager.add("A", "算法练习", 2, "Java", "算法"));
//         // 加入 C，优先级 3 大于 A 和 B；标签只有一个也不影响优先级，排序时 C 应排在最前。
//         System.out.println("新增C：" + manager.add("C", "完成项目", 3, "项目"));
//         // 再次使用 ID A 添加任务；即使描述和优先级不同，containsKey 也会识别重复键并返回 false，原对象不变。
//         System.out.println("重复A：" + manager.add("A", "重复任务", 9));
//         // 调用 find 查找已存在的 A，返回 Task 引用；与字符串拼接时自动调用对象的 toString，显示完整详情。
//         System.out.println("查询A：" + manager.find("A"));
//         // 查找不存在的 X 应得到 null，字符串拼接会将 null 显示为文本，而不是对空引用调用方法。
//         System.out.println("查询X：" + manager.find("X"));
//         // 输出原始待办列表；LinkedHashMap 按新增顺序遍历，此处的任务顺序为 B、A、C。
//         System.out.println("原始待办：" + manager.listPending());
//         // 调用 listByPriority 获得排序后的新列表；优先级降序、同级 ID 升序，所以输出 C、A、B。
//         System.out.println("排序待办：" + manager.listByPriority());
//         // 再次读取待办，验证排序没有改动原 Map 的插入顺序，仍为 B、A、C。
//         System.out.println("排序后原队列：" + manager.listPending());
//         // complete 接收 A 的 ID，第一次找到未完成对象时设置其状态并返回 true；不会从 Map 中删除任务。
//         System.out.println("完成任务A：" + manager.complete("A"));
//         // 完成 A 后再次筛选未完成任务，A 不再满足条件，待办列表只剩 B、C。
//         System.out.println("完成后待办：" + manager.listPending());
//         // find 仍能返回已完成的 A，因此证明任务被保留；toString 依据布尔状态显示已完成。
//         System.out.println("完成后查询A：" + manager.find("A"));
//         // 调用已实现的 listCompleted，取出完成状态为 true 的任务；当前只有 A，方便验证完成记录。
//         System.out.println("已完成任务：" + manager.listCompleted());
//         // 再次完成 A，应返回 false 而不是重复执行成功；该操作不会改变已经完成的状态。
//         System.out.println("再次完成A：" + manager.complete("A"));
//         // try 开始可能抛出异常的代码块；把故意输入的非法 ID 放在这里，避免演示程序因此非正常终止。
//         try {
//             // 空字符串作为任务 ID 是非法参数，调用 add 后在校验处抛异常，不会执行任务写入。
//             manager.add("", "无效任务", 1);
//         // 结束 try 并开始 catch；IllegalArgumentException 表示传入参数不合法，变量 e 保存捕获的异常对象，处理类型必须与抛出类型匹配。
//         } catch (IllegalArgumentException e) {
//             // 通过 e.getMessage() 读取异常携带的原因，拼接后打印给用户；本例只处理预期的非法参数异常。
//             System.out.println("参数错误：" + e.getMessage());
//         // 右大括号结束第 73 行开始的代码块（} catch (IllegalArgumentException e)）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//     // 右大括号结束第 54 行开始的代码块（public static void main(String[] args)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义公开 add 方法，boolean 表示成功或重复失败；String... tags 是可变参数，允许传零个或多个字符串，方法内按 String[] 使用。
//     // int priority 是必传参数，不能混入标签。
//     public boolean add(String name, String description, int priority, String... tags) {
//         // if 检查 ID 是否为 null 或去掉首尾普通空白后为空；|| 是短路逻辑或，左边为真时不计算右侧，因此不会在 null 上调用 trim。
//         // isEmpty 判断字符串长度是否为零。
//         if (name == null || name.trim().isEmpty()) {
//             // throw 将 new 创建的 IllegalArgumentException 抛给调用者，立即终止本次添加；错误的输入参数不应用 IllegalStateException 表示。
//             throw new IllegalArgumentException("任务名称不能为空");
//         // 右大括号结束第 79 行开始的代码块（if (name == null || name.trim().isEmpty())）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // containsKey(name) 判断映射中是否已存在同名键，包括已经完成的任务；必须在 put 之前检查，以免覆盖原对象。
//         if (tasks.containsKey(name)) {
//             // return false 表示本次未新增任务，并立即结束 add；既不替换旧值，也不改变排序或完成状态。
//             return false;
//         // 右大括号结束第 82 行开始的代码块（if (tasks.containsKey(name))）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // 创建局部 Set<String> 并使用 LinkedHashSet 实现；集合根据字符串内容判重，保留首次出现顺序，适合标签清洗。
//         Set<String> uniqueTags = new LinkedHashSet<>();
//         // 检查整个可变参数数组是否为 null；普通省略参数会得到空数组，但调用者也可能显式传 (String[]) null，先判断才能安全遍历。
//         if (tags != null) {
//             // 增强 for 循环依次从 tags 数组取得一个 String 并赋给局部变量 tag，遍历结束自动退出，不需要维护下标。
//             for (String tag : tags) {
//                 // && 是短路逻辑与：只有 tag 非 null 才调用 trim 和 isEmpty；! 对布尔值取反，保证空白标签不进入集合。
//                 if (tag != null && !tag.trim().isEmpty()) {
//                     // 将去掉首尾普通空白的标签加入 Set；相同内容会被自动拒绝，例如 Java 出现两次只保留第一次。
//                     // 忽略 add 的返回值是因为这里只关心最终集合。
//                     uniqueTags.add(tag.trim());
//                 // 右大括号结束第 88 行开始的代码块（if (tag != null && !tag.trim().isEmpty())）。
//                 // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//                 }
//             // 右大括号结束第 87 行开始的代码块（for (String tag : tags)）。
//             // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//             }
//         // 右大括号结束第 86 行开始的代码块（if (tags != null)）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // 调用私有构造方法创建 Task；new ArrayList<>(uniqueTags) 将集合按迭代顺序转成列表，构造器再建立只读副本。
//         // 此时尚未写入 Map。
//         Task task = new Task(name, description, priority, new ArrayList<>(uniqueTags));
//         // put(name, task) 把唯一名称和任务对象引用关联起来，后续 get 可以直接找到；前面已经检查重复键，因此不会覆盖旧任务。
//         tasks.put(name, task);
//         // 返回 true 告诉调用者任务已成功写入，必须在 put 之后执行，不能提前报告成功。
//         return true;
//     // 右大括号结束第 78 行开始的代码块（public boolean add(String name, String description, int priority, String... tags)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义按 ID 查询的方法，返回类型 Task 而非 String，这样调用者可以读优先级、标签和状态；没有修改操作。
//     public Task find(String name) {
//         // Map.get 按键返回已保存的 Task 引用，找不到时返回 null；调用者在访问未知任务的 getter 前要先做空值判断。
//         return tasks.get(name);
//     // 右大括号结束第 98 行开始的代码块（public Task find(String name)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义查询未完成任务的方法；List<Task> 表示列表元素是任务引用，返回列表而不是输出字符串，方便排序和测试。
//     public List<Task> listPending() {
//         // 创建独立空 ArrayList 作为结果容器，每次调用都得到新列表结构；外部清空它不会删除 Map 中的任务。
//         List<Task> result = new ArrayList<>();
//         // tasks.values() 获取映射的值视图，增强 for 按 LinkedHashMap 的插入顺序逐一读取 Task 对象。
//         for (Task task : tasks.values()) {
//             // !task.completed 取反；只有 completed 为 false 时条件成立，即只有待办任务进入结果列表。
//             if (!task.completed) {
//                 // 将任务引用加入 result 尾部，不复制整个 Task 对象；列表结构独立，但其中任务状态仍反映管理器后续完成操作。
//                 result.add(task);
//             // 右大括号结束第 105 行开始的代码块（if (!task.completed)）。
//             // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//             }
//         // 右大括号结束第 104 行开始的代码块（for (Task task : tasks.values())）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // 遍历完毕后返回 result，若没有未完成任务就返回空列表而非 null，调用者可以直接迭代。
//         return result;
//     // 右大括号结束第 102 行开始的代码块（public List<Task> listPending()）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义优先级排序查询；返回的仍是未完成 Task 列表，但排序方式与插入顺序不同。
//     public List<Task> listByPriority() {
//         // 复用 listPending() 先筛选未完成任务并取得独立列表，避免重复筛选代码，也避免直接排序内部数据。
//         List<Task> sorted = listPending();
//         // List.sort 接收 Comparator（比较器）；(a, b) -> 是 Lambda 表达式，a 和 b 是两个待比较任务，左大括号开始比较逻辑。
//         sorted.sort((a, b) -> {
//             // Integer.compare 比较两个 int 并返回负数、零或正数；先传 b 后传 a 实现降序，避免使用 b.priority - a.priority 时发生整数溢出。
//             int comparison = Integer.compare(b.priority, a.priority);
//             // 如果 comparison 不等于零，说明两个任务优先级不同；!= 是不等比较运算符，只有同级任务才需比较名称。
//             if (comparison != 0) {
//                 // 返回优先级比较结果，提前结束本次比较器调用；负数表示 a 在 b 前，正数表示 a 在 b 后。
//                 return comparison;
//             // 右大括号结束第 116 行开始的代码块（if (comparison != 0)）。
//             // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//             }
//             // 优先级相同才执行 String.compareTo，根据字符串自然顺序比较 ID；例如 A 排在 B 前。
//             // 这里不是按汉语拼音或数字大小排序。
//             return a.name.compareTo(b.name);
//         // 右大括号结束 Lambda 主体，右圆括号结束 sort 调用，分号结束语句；排序只在 sorted 列表中调整引用顺序。
//         });
//         // 返回已排序的列表；原 tasks 映射和 listPending 的插入顺序均未改变。
//         return sorted;
//     // 右大括号结束第 112 行开始的代码块（public List<Task> listByPriority()）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义完成任务操作，接收名称并返回布尔值；true 表示首次成功完成，false 表示找不到或此前已完成。
//     public boolean complete(String name) {
//         // 按 name 从 tasks 映射取出对象并存到局部变量 task；没有该键时 task 为 null，接下来需要检查。
//         Task task = tasks.get(name);
//         // 先判断 task == null，再通过 || 短路判断其 completed 状态；确保空引用不会被解引用，重复完成也不会被误报为成功。
//         if (task == null || task.completed) {
//             // 任务不存在或已经完成时返回 false 并结束方法；原数据没有发生改变。
//             return false;
//         // 右大括号结束第 126 行开始的代码块（if (task == null || task.completed)）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // 把对象字段 completed 赋值为 true；task 与 Map 中的值引用指向同一个对象，因此不用重新 put，也不应 remove 掉历史记录。
//         task.completed = true;
//         // 完成状态已经更新，返回 true 供调用者判断操作成功。
//         return true;
//     // 右大括号结束第 124 行开始的代码块（public boolean complete(String name)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义已完成任务查询方法，返回 List<Task>；原代码这里是未实现的 TODO，现在采用与待办查询相同的筛选方式。
//     public List<Task> listCompleted() {
//         // 创建空列表保存结果，避免直接暴露 Map 的内部值视图；无已完成任务时也会得到空列表。
//         List<Task> result = new ArrayList<>();
//         // 按插入顺序遍历 tasks 中保存的所有任务，包括完成和未完成两种状态。
//         for (Task task : tasks.values()) {
//             // 仅当 completed 为 true 时进入 if 代码块；此条件与 listPending 的取反条件相对应。
//             if (task.completed) {
//                 // 把满足条件的任务引用追加至结果列表；已完成任务按原始添加顺序展示，而非完成时间。
//                 result.add(task);
//             // 右大括号结束第 136 行开始的代码块（if (task.completed)）。
//             // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//             }
//         // 右大括号结束第 135 行开始的代码块（for (Task task : tasks.values())）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // 返回筛选完成的独立列表，允许调用者清空或重新排列结果而不影响管理器中的任务。
//         return result;
//     // 右大括号结束第 133 行开始的代码块（public List<Task> listCompleted()）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
// // 右大括号结束第 9 行开始的代码块（public class StudyTaskManager）。
// // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
// }
