import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class StudyTaskManagerTest {
    private static int count = 0;

    public static void main(String[] args) {
        count = 0;
        StudyTaskManager m = new StudyTaskManager();
        check("empty pending", "", ids(m.listPending()));
        check("empty sorted", "", ids(m.listByPriority()));
        check("empty completed", "", ids(m.listCompleted()));
        check("missing find", null, m.find("x"));
        check("missing complete", false, m.complete("x"));
        check("add B", true, m.add("B", "Java", 2, "Java", "SQL", "Java", " ", null));
        check("add A", true, m.add("A", "Algorithm", 2));
        check("duplicate A", false, m.add("A", "Duplicate", 9));
        check("original priority", 2, m.find("A").getPriority());
        check("original description", "Algorithm", m.find("A").getDescription());
        check("dedup tags", Arrays.asList("Java", "SQL"), m.find("B").getTags());
        check("no tags", 0, m.find("A").getTags().size());
        check("add C", true, m.add("C", "Project", 3));
        check("pending insertion order", "BAC", ids(m.listPending()));
        check("sorted priority and tie", "CAB", ids(m.listByPriority()));
        check("queue unchanged", "BAC", ids(m.listPending()));
        List<StudyTaskManager.Task> snapshot = m.listByPriority();
        snapshot.clear();
        check("snapshot independent", "CAB", ids(m.listByPriority()));
        m.listPending().clear();
        check("pending snapshot independent", "BAC", ids(m.listPending()));
        check("complete middle A", true, m.complete("A"));
        check("pending after A", "BC", ids(m.listPending()));
        check("completed retained", true, m.find("A").isCompleted());
        check("completed list", "A", ids(m.listCompleted()));
        check("sorted excludes completed", "CB", ids(m.listByPriority()));
        check("complete twice", false, m.complete("A"));
        check("reuse completed ID", false, m.add("A", "New task", 9));
        expectInvalidId(m, "");
        expectInvalidId(m, "   ");
        expectInvalidId(m, null);
        check("invalid add unchanged", "BC", ids(m.listPending()));
        try {
            m.find("B").getTags().add("New");
            throw new AssertionError("tags mutable");
        } catch (UnsupportedOperationException expected) {
            check("readonly tags", UnsupportedOperationException.class, expected.getClass());
        }
        check("tags unchanged", Arrays.asList("Java", "SQL"), m.find("B").getTags());
        check("complete B", true, m.complete("B"));
        check("complete C", true, m.complete("C"));
        check("all completed", "", ids(m.listPending()));
        check("sorted all completed", "", ids(m.listByPriority()));
        check("completed insertion order", "BAC", ids(m.listCompleted()));
        m.listCompleted().clear();
        check("completed snapshot independent", "BAC", ids(m.listCompleted()));

        StudyTaskManager extremes = new StudyTaskManager();
        extremes.add("L", "Low", Integer.MIN_VALUE);
        extremes.add("H", "High", Integer.MAX_VALUE);
        check("integer extremes", "HL", ids(extremes.listByPriority()));
        check("null tag array", true, extremes.add("N", "No tags", 0, (String[]) null));
        check("null tag array ignored", 0, extremes.find("N").getTags().size());
        String[] tags = {" SQL ", "SQL", "Java"};
        check("trimmed tags", true, extremes.add("T", "Tags", 0, tags));
        tags[0] = "Changed";
        check("tag input independent", Arrays.asList("SQL", "Java"), extremes.find("T").getTags());
        check("missing null lookup", null, extremes.find(null));
        check("missing null complete", false, extremes.complete(null));
        System.out.println("TOTAL PASS=" + count);
    }

    private static void check(String name, Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(name + " -> expected <" + expected + "> but was <" + actual + ">");
        }
        count++;
        System.out.println("PASS " + name + " | expected=" + expected + " | actual=" + actual);
    }

    private static String ids(List<StudyTaskManager.Task> tasks) {
        StringBuilder sb = new StringBuilder();
        for (StudyTaskManager.Task task : tasks) {
            sb.append(task.getId());
        }
        return sb.toString();
    }

    private static void expectInvalidId(StudyTaskManager manager, String id) {
        try {
            manager.add(id, "Invalid", 1);
            throw new AssertionError("invalid ID accepted: " + id);
        } catch (IllegalArgumentException expected) {
            check("invalid ID rejected: " + String.valueOf(id), IllegalArgumentException.class, expected.getClass());
        }
    }
}

// ==================== 中文教学版（不参与编译） ====================
// // 导入 Arrays 工具类，用 asList 创建预期标签列表，直接按元素内容和顺序进行比较，而不是比较字符串格式。
// import java.util.Arrays;
// // 导入 List 接口，用于声明任务列表和测试其快照是否独立。
// import java.util.List;
// // 导入 Objects 工具类，Objects.equals 支持 null 安全比较，并调用对象本身的 equals 进行语义比较。
// import java.util.Objects;
//
// // public class 声明独立测试程序，文件名必须为 StudyTaskManagerTest.java；它通过管理器公开 API 检查业务结果。
// public class StudyTaskManagerTest {
//     // private static int count 是类级别的测试计数器，初值为零；每成功通过一项断言增加一次，不需要每次创建测试对象。
//     private static int count = 0;
//
//     // main 是测试入口，public static 允许 JVM 直接调用，void 表示不返回结果，args 保存命令行参数，本测试不使用。
//     public static void main(String[] args) {
//         // 将计数器重置为 0，确保同一 JVM 再次调用 main 时不会累积旧的通过次数。
//         count = 0;
//         // new 创建空管理器，引用保存到 m；随后全部主要测试依次在该实例上执行，以验证状态变化。
//         StudyTaskManager m = new StudyTaskManager();
//         // 通过 ids 拼接空待办的任务 ID，预期为空字符串；与列表的 toString 返回的 [] 不同，这里验证的是任务 ID 序列。
//         check("empty pending", "", ids(m.listPending()));
//         // 查询空系统的优先级排序列表，ids 应返回空字符串；验证排序不要求至少有一个任务。
//         check("empty sorted", "", ids(m.listByPriority()));
//         // 查询空系统已完成列表，预期无任务；验证原先未实现的方法可正常处理空集合。
//         check("empty completed", "", ids(m.listCompleted()));
//         // 查询不存在的 x，应返回真正的 null 引用而非提示文本；Objects.equals 可以安全比较 null。
//         check("missing find", null, m.find("x"));
//         // 尝试完成不存在的 x，预期 false；验证管理器不会创建任务或抛空指针异常。
//         check("missing complete", false, m.complete("x"));
//         // 添加 B，优先级 2，输入重复 Java、普通空白和 null 标签，预期 true；为后续标签清洗和排序测试建立数据。
//         check("add B", true, m.add("B", "Java", 2, "Java", "SQL", "Java", " ", null));
//         // 添加同优先级 A，不传可变标签参数，预期成功；说明 String... 可接收零个标签。
//         check("add A", true, m.add("A", "Algorithm", 2));
//         // 尝试再次添加 A，传不同描述和优先级 9，预期 false；验证同一 ID 不能覆盖已经存在的任务。
//         check("duplicate A", false, m.add("A", "Duplicate", 9));
//         // 读取 A 的优先级，预期仍为 2；该断言不仅验证重复添加失败，还验证原任务没有被修改。
//         check("original priority", 2, m.find("A").getPriority());
//         // 读取 A 的描述，预期原值 Algorithm；如果重复添加误覆盖描述，本项就会失败。
//         check("original description", "Algorithm", m.find("A").getDescription());
//         // Arrays.asList 创建预期列表 [Java, SQL]，与实际标签列表按元素比较；顺序、去重、过滤空白和 null 都会被检查。
//         check("dedup tags", Arrays.asList("Java", "SQL"), m.find("B").getTags());
//         // 获取 A 的标签列表 size，预期 0；无标签时应返回可读取的空列表而非 null。
//         check("no tags", 0, m.find("A").getTags().size());
//         // 实际添加优先级 3 的 C，预期 true；原测试未添加 C 就要求列表包含它，这是必须修复的前置条件。
//         check("add C", true, m.add("C", "Project", 3));
//         // 待办按新增顺序应为 BAC；ids 逐项提取任务 ID，而非比较整个对象显示文本。
//         check("pending insertion order", "BAC", ids(m.listPending()));
//         // 排序应为 CAB：C 的优先级最高，A 和 B 同级时 A 先于 B。
//         // 验证两个排序条件。
//         check("sorted priority and tie", "CAB", ids(m.listByPriority()));
//         // 再次调用 listPending 仍为 BAC，验证排序操作没有改变内部映射的顺序；不能误用 listByPriority 检查插入顺序。
//         check("queue unchanged", "BAC", ids(m.listPending()));
//         // 获取排序结果的新列表，保存在 snapshot 引用中；泛型 StudyTaskManager.Task 明确元素是静态嵌套任务类。
//         List<StudyTaskManager.Task> snapshot = m.listByPriority();
//         // clear 清空这一份列表结构；故意修改返回结果，用来探测它是否直接指向内部集合。
//         snapshot.clear();
//         // 重新查询优先级排序仍应为 CAB，证明清空外部列表没有删除管理器中的任务。
//         check("snapshot independent", "CAB", ids(m.listByPriority()));
//         // 获取一份新的待办列表后立即清空它；该调用只修改返回列表结构而非 Map。
//         m.listPending().clear();
//         // 再次查询待办预期 BAC，验证 listPending 也返回独立列表。
//         check("pending snapshot independent", "BAC", ids(m.listPending()));
//         // 完成位于插入顺序中间的 A，预期 true；这是首次成功修改 A 的完成标志。
//         check("complete middle A", true, m.complete("A"));
//         // 查询待办预期 BC，已完成的 A 应被过滤而不是把 B 或 C 意外移除。
//         check("pending after A", "BC", ids(m.listPending()));
//         // 查询 A 并读取完成标志，预期 true；若对象被删除，直接 getter 调用也会失败，能发现历史丢失。
//         check("completed retained", true, m.find("A").isCompleted());
//         // 已完成列表预期只有 A，验证 listCompleted 与待办查询的过滤条件相反。
//         check("completed list", "A", ids(m.listCompleted()));
//         // 排序待办应为 CB，优先级更高的 C 在前，完成的 A 不应参与排序。
//         check("sorted excludes completed", "CB", ids(m.listByPriority()));
//         // 再次完成 A，预期 false，验证重复完成不会被视为新成功操作。
//         check("complete twice", false, m.complete("A"));
//         // 真正尝试用已完成的 ID A 新增任务，预期 false；与上一条重复完成测试不同，它验证 ID 不能复用。
//         check("reuse completed ID", false, m.add("A", "New task", 9));
//         // 调用辅助方法测试空字符串 ID；必须抛出 IllegalArgumentException，不能返回普通成功结果。
//         expectInvalidId(m, "");
//         // 测试仅有普通空格的 ID，trim 后为空，应同样拒绝。
//         expectInvalidId(m, "   ");
//         // 测试 null ID，验证短路逻辑先判断 null，避免错误的 NullPointerException。
//         expectInvalidId(m, null);
//         // 三次非法添加后待办仍为 BC，验证参数检查发生在写入数据之前，非法操作没有污染集合。
//         check("invalid add unchanged", "BC", ids(m.listPending()));
//         // try 开始尝试修改标签的测试代码；此处预期会抛出指定异常，而不是视作程序缺陷。
//         try {
//             // 从 B 取出只读标签列表并调用 add，刻意尝试加入 New；正确行为是抛出 UnsupportedOperationException。
//             m.find("B").getTags().add("New");
//             // 若 add 未抛异常则执行这行，主动抛 AssertionError 标记测试失败；不能让意外可修改的标签通过测试。
//             throw new AssertionError("tags mutable");
//         // catch 仅捕获预期的 UnsupportedOperationException；AssertionError 不会被这段代码吞掉，错误仍能报告。
//         } catch (UnsupportedOperationException expected) {
//             // 比较异常的实际 Class 对象与预期异常类型，确认只读保护产生了正确异常而不是其他故障。
//             check("readonly tags", UnsupportedOperationException.class, expected.getClass());
//         // 右大括号结束第 46 行开始的代码块（} catch (UnsupportedOperationException expected)）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // 再次读取 B 的标签，预期仍为 Java、SQL；验证失败的修改没有产生部分写入。
//         check("tags unchanged", Arrays.asList("Java", "SQL"), m.find("B").getTags());
//         // 完成 B，预期首次完成返回 true；用于逐步清空待办列表。
//         check("complete B", true, m.complete("B"));
//         // 完成 C，预期 true；所有三条原任务现在都应该标为已完成。
//         check("complete C", true, m.complete("C"));
//         // 待办 ID 序列应为空，验证完成最后一条任务后不会残留任何待办。
//         check("all completed", "", ids(m.listPending()));
//         // 排序后的待办同样为空，说明空排序结果安全且不包含历史任务。
//         check("sorted all completed", "", ids(m.listByPriority()));
//         // 已完成列表预期 BAC，验证保留原插入顺序（实际完成顺序是 A、B、C）。
//         check("completed insertion order", "BAC", ids(m.listCompleted()));
//         // 清空获取的已完成列表，用于测试该方法是否泄露内部集合结构。
//         m.listCompleted().clear();
//         // 重新读取已完成列表仍应 BAC，验证外部清空不会删除历史记录。
//         check("completed snapshot independent", "BAC", ids(m.listCompleted()));
//
//         // 创建第二个独立管理器 extremes，避免前一组任务干扰整数极值测试。
//         StudyTaskManager extremes = new StudyTaskManager();
//         // 添加 L，使用 Integer.MIN_VALUE 即 int 最小值 -2147483648，构造优先级比较的极端输入。
//         extremes.add("L", "Low", Integer.MIN_VALUE);
//         // 添加 H，使用 Integer.MAX_VALUE 即 int 最大值 2147483647；若用相减作比较可能溢出，Integer.compare 可正确处理。
//         extremes.add("H", "High", Integer.MAX_VALUE);
//         // 预期排序 HL，证明极端大小的优先级仍按降序排列，不因减法溢出而反转。
//         check("integer extremes", "HL", ids(extremes.listByPriority()));
//         // 显式把 null 强制转换为 String[] 作为整个可变参数数组传入，预期添加成功；与包含一个 null 标签的数组不同。
//         check("null tag array", true, extremes.add("N", "No tags", 0, (String[]) null));
//         // 查询 N 的标签数量为 0，验证 null 数组被视为无标签，而不是触发 for 循环空指针异常。
//         check("null tag array ignored", 0, extremes.find("N").getTags().size());
//         // 声明 String[] 数组并用大括号初始化三个标签，其中第一个带普通空格，第二个是其去空格后的重复内容。
//         String[] tags = {" SQL ", "SQL", "Java"};
//         // 将现成数组作为可变参数传给 add，预期 true；清洗过程应把两个 SQL 合并，并保留 Java。
//         check("trimmed tags", true, extremes.add("T", "Tags", 0, tags));
//         // 通过下标 0 修改调用者自己的数组元素；若管理器直接保留原数组，可能错误影响已存标签。
//         tags[0] = "Changed";
//         // 检查 T 的实际标签仍为 SQL、Java，验证去空格去重与输入数据隔离都有效。
//         check("tag input independent", Arrays.asList("SQL", "Java"), extremes.find("T").getTags());
//         // 查找 null 键，预期 null；由于添加阶段禁止 null ID，内部不可能存在此键。
//         check("missing null lookup", null, extremes.find(null));
//         // 尝试完成 null ID，预期 false；空值检查应防止访问不存在的 Task 对象。
//         check("missing null complete", false, extremes.complete(null));
//         // 打印通过断言总数，只有之前没有抛 AssertionError 才能执行到这里；输出用 + 将 int 转为文本。
//         System.out.println("TOTAL PASS=" + count);
//     // 右大括号结束第 8 行开始的代码块（public static void main(String[] args)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义静态断言辅助方法，三个形参依次是测试名称、期望值、实际值；Object 可接收字符串、列表、类对象以及自动装箱后的整数和布尔值。
//     private static void check(String name, Object expected, Object actual) {
//         // Objects.equals 比较期望与实际，两个 null 相等，一个 null 不等；! 取反后条件为真代表测试失败，不再用 String.valueOf 混淆不同类型。
//         if (!Objects.equals(expected, actual)) {
//             // throw 主动抛出 AssertionError，并拼接名称、期望和实际结果，方便定位失败的断言；失败时不应增加通过计数。
//             throw new AssertionError(name + " -> expected <" + expected + "> but was <" + actual + ">");
//         // 右大括号结束第 74 行开始的代码块（if (!Objects.equals(expected, actual))）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // count++ 把静态计数器增加 1；只有没有进入失败分支才能执行到此处。
//         count++;
//         // println 输出单项通过记录及两个值；即使期望为 null 也能安全拼接文本，为测试报告提供实际证据。
//         System.out.println("PASS " + name + " | expected=" + expected + " | actual=" + actual);
//     // 右大括号结束第 73 行开始的代码块（private static void check(String name, Object expected, Object actual)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义 ids 辅助方法，接收带具体元素类型的任务列表并返回任务 ID 拼接字符串，用于 A、B、C 这种单字符测试数据。
//     private static String ids(List<StudyTaskManager.Task> tasks) {
//         // new StringBuilder 创建可变字符串构建器；反复 append 比每次用 + 生成新字符串更适合循环拼接。
//         StringBuilder sb = new StringBuilder();
//         // 增强 for 按列表顺序依次读取任务引用 task；泛型使编译器知道 task 是 Task 类型，无需强制转换或反射。
//         for (StudyTaskManager.Task task : tasks) {
//             // 调用 getId 读取 ID，再由 append 将其追加到构建器尾部；不改变任务列表或任务对象。
//             sb.append(task.getId());
//         // 右大括号结束第 83 行开始的代码块（for (StudyTaskManager.Task task : tasks)）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//         // toString 将构建器内容转换成 String 并返回，供 check 比较；空列表返回空字符串。
//         return sb.toString();
//     // 右大括号结束第 81 行开始的代码块（private static String ids(List<StudyTaskManager.Task> tasks)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
//
//     // 定义非法 ID 专项测试方法，接收管理器引用和待验证字符串；void 表示通过计数由 check 记录，不返回业务值。
//     private static void expectInvalidId(StudyTaskManager manager, String id) {
//         // try 包围预计会抛参数异常的调用，允许接下来使用 catch 验证异常类型。
//         try {
//             // 调用 add 传入当前待测 ID 和合法的其他参数，确保测试针对 ID 校验而非其他原因。
//             manager.add(id, "Invalid", 1);
//             // 如果 add 没有抛异常就主动抛 AssertionError；即使 add 返回 false 而不是异常，也属于未达到本次约定。
//             throw new AssertionError("invalid ID accepted: " + id);
//         // 捕获 IllegalArgumentException 并保存为 expected；不会捕获 AssertionError，所以错误测试不能假装通过。
//         } catch (IllegalArgumentException expected) {
//             // 用 String.valueOf 安全显示可能为 null 的 ID，比较异常类的实际类型与期望类型，并通过 check 计数。
//             check("invalid ID rejected: " + String.valueOf(id), IllegalArgumentException.class, expected.getClass());
//         // 右大括号结束第 93 行开始的代码块（} catch (IllegalArgumentException expected)）。
//         // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//         }
//     // 右大括号结束第 89 行开始的代码块（private static void expectInvalidId(StudyTaskManager manager, String id)）。
//     // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
//     }
// // 右大括号结束第 5 行开始的代码块（public class StudyTaskManagerTest）。
// // 块内的局部变量在此结束作用域，控制流程回到外层；不要漏写或错配大括号。
// }
