public class BstFloor {
    static class Node {
        int key;
        Node left;
        Node right;

        Node(int key, Node left, Node right) {
            this.key = key;
            this.left = left;
            this.right = right;
        }
    }

    public static boolean contains(Node t, int key) {
        if (t == null) {
            return false;
        }
        if (key == t.key) {
            return true;
        }
        return key < t.key ? contains(t.left, key) : contains(t.right, key);
    }

    public static Integer floor(Node t, int key) {
        if (t == null) {
            return null;
        }
        if (t.key == key) {
            return t.key;
        }
        if (key < t.key) {
            return floor(t.left, key);
        }
        Integer r = floor(t.right, key);
        return r != null ? r : t.key;
    }

    public static Integer ceiling(Node t, int key) {
        if (t == null) {
            return null;
        }
        if (t.key == key) {
            return t.key;
        }
        if (key > t.key) {
            return ceiling(t.right, key);
        }
        Integer l = ceiling(t.left, key);
        return l != null ? l : t.key;
    }

    public static void main(String[] args) {
        Node t = new Node(8, new Node(3, null, new Node(6, null, null)), new Node(12, null, null));
        System.out.println("=== 1. contains 存在性查找测试 ===");
        System.out.println("contains(t,6) = " + contains(t, 6));
        System.out.println("contains(t,5) = " + contains(t, 5));
        System.out.println("contains(null,6) = " + contains(null, 6));
        System.out.println("=== 2. floor 下界查找测试 (不超过目标的最大键) ===");
        int[] targets = new int[]{1, 6, 7, 10, 15};
        for (int x : targets) {
            System.out.println("floor(t, " + x + ") = " + floor(t, x));
        }
        System.out.println("floor(null, 7) = " + floor(null, 7));
        System.out.println("=== 3. ceiling 上界查找测试(不小于目标的最小键) ===");
        for (int x : targets) {
            System.out.println("ceiling(t, " + x + ") = " + ceiling(t, x));
        }
        System.out.println("ceiling(null, 7) = " + ceiling(null, 7));
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：BstFloor.java
// // 本文件作用：演示“二叉搜索树”（BST，Binary Search Tree）的三种经典查找操作：
// //   1. contains(t, key)：判断树中是否存在等于 key 的数字；
// //   2. floor(t, key)：查找树中“小于或等于 key 的最大数字”（称为“下界”）；
// //   3. ceiling(t, key)：查找树中“大于或等于 key 的最小数字”（称为“上界”）。
// // 核心规律（BST 性质）：对于任意节点，左子树里所有数字都严格小于它，右子树里所有数字都严格大于它。
// // 修复说明：原文件第 68 行将 System.out.println 误拼为 Sysem.out.println，本版本已修复为 System。
// // ============================================================================
//
// // public（公开的）表示这个类可以被外部程序访问；class（类）用来定义一个 Java 类模板。
// // BstFloor 是类名，因为前面加了 public，所以源文件名必须与类名大小写完全一致，叫 BstFloor.java。
// // 左大括号 { 表示 BstFloor 类的代码块从这里开始。
// public class BstFloor {
//     // static（静态的）修饰内部类 Node（节点），表示 Node 属于 BstFloor 这个类本身，
//     // 不需要先创建 BstFloor 的对象就能直接 new Node(...)，在下面的 static 方法中就能直接使用。
//     // class Node 定义树的“节点”蓝图，每个节点就像一节挂着两个分叉（左孩子、右孩子）的储物盒。
//     // 注意：作为静态内部类，它编译后叫 BstFloor$Node.class，不会与同目录下独立的 Node.java 冲突。
//     // 左大括号 { 表示 Node 内部类的定义开始。
//     static class Node {
//         // int 是 32 位整数数据类型；key（英语意为“键/关键字”）用来保存当前节点存放的整数数值。
//         // 末尾分号 ; 表示一条字段声明语句结束。
//         int key;
//
//         // Node 是刚刚定义好的节点类型；left（左）是引用变量，指向当前节点的“左子节点”（更小的一边）。
//         // 如果没有左孩子，这个变量就保存 null（空引用，表示“什么也没指向”）。
//         Node left;
//
//         // right（右）是引用变量，指向当前节点的“右子节点”（更大的一边）；没有右孩子时保存 null。
//         Node right;
//
//         // 这是 Node 的“构造方法”（Constructor），名字必须与类名 Node 完全一致且没有返回值类型。
//         // 当执行 new Node(8, 左子树, 右子树) 时，JVM 会自动调用它来给新节点的三个字段赋初始值。
//         // 括号里的 (int key, Node left, Node right) 是三个形式参数，分别接收传入的数值和左右子树引用。
//         // 左大括号 { 表示构造方法体开始。
//         Node(int key, Node left, Node right) {
//             // this（当前对象）指代正在被创建的这个 Node 实例。
//             // 因为参数名 key 和字段名 key 重名，所以必须写 this.key 表示“给当前对象的字段赋值”，
//             // 等号 = 是赋值运算符，把右边传入的参数 key 放进左边对象的字段 this.key 中。
//             // 初学者常见错误：漏写 this. 写成 key = key;，那样只是参数自己赋给自己，字段会保持默认值 0！
//             this.key = key;
//
//             // 把传入的左子树引用 left 保存到当前节点的 left 字段中。
//             this.left = left;
//
//             // 把传入的右子树引用 right 保存到当前节点的 right 字段中。
//             this.right = right;
//
//         // 右大括号 } 表示构造方法定义结束。
//         }
//
//     // 右大括号 } 表示静态内部类 Node 定义结束。
//     }
//
//     // public 表示公开方法；static 表示静态方法，无需创建 BstFloor 对象就能直接调用。
//     // boolean（布尔类型）是返回值类型，只能返回 true（真，存在）或 false（假，不存在）。
//     // contains（英语意为“包含”）是方法名；参数 Node t 表示当前子树的根节点，int key 表示要找的目标数字。
//     // 左大括号 { 表示 contains 方法体开始。
//     public static boolean contains(Node t, int key) {
//         // 递归终止条件 1（空树/走到尽头）：如果当前节点 t 等于 null，说明一路找下来已经没路可走了。
//         // == 在引用类型上用来判断变量是不是空指针 null。
//         // 如果删除这一行，下面访问 t.key 时就会直接抛出 NullPointerException（空指针异常）崩溃！
//         // 左大括号 { 表示 if 分支开始。
//         if (t == null) {
//             // 既然已经走到空位置还没找到，就返回 false，告诉调用者“树里没有这个 key”。
//             return false;
//
//         // 右大括号 } 表示第一个 if 分支结束。
//         }
//
//         // 递归终止条件 2（命中目标）：判断要找的 key 是否正好等于当前节点里存的 t.key。
//         // 左大括号 { 表示 if 分支开始。
//         if (key == t.key) {
//             // 找到了！立刻返回 true 结束查找，不再往下递归。
//             return true;
//
//         // 右大括号 } 表示第二个 if 分支结束。
//         }
//
//         // 利用二叉搜索树“左小右大”的核心性质做折半决策，这里使用了“三元条件运算符”：条件 ? 结果A : 结果B。
//         // 如果 key < t.key（目标比当前节点小），根据 BST 性质目标只可能出现在左子树，于是递归调用 contains(t.left, key)；
//         // 否则（此时必然 key > t.key，因为相等已在上面返回），目标只可能出现在右子树，于是递归调用 contains(t.right, key)。
//         // 每次递归都会直接排除一整半子树，所以查找时间只与树高 h 成正比（O(h)）。
//         return key < t.key ? contains(t.left, key) : contains(t.right, key);
//
//     // 右大括号 } 表示 contains 方法结束。
//     }
//
//     // 定义 floor（英语意为“地板/向下取整”，这里指“下界”）方法：在以 t 为根的 BST 中，找 <= key 的最大键。
//     // 注意返回值类型是包装类 Integer 而不是基本类型 int！
//     // 为什么必须用 Integer？因为当树里所有数字都比 key 大（或树为空）时，“不存在下界”需要返回 null 表示“无解”，
//     // 而基本类型 int 不能保存 null（如果勉强返回 -1，会和树里本来就存着负数 -1 混淆）。
//     // 左大括号 { 表示 floor 方法体开始。
//     public static Integer floor(Node t, int key) {
//         // 递归终止条件 1：如果当前子树为空（t == null），说明这条路径上没有任何 <= key 的候选节点。
//         // 左大括号 { 表示 if 分支开始。
//         if (t == null) {
//             // 返回 null，表示在当前子树中没找到合法的下界。
//             return null;
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 递归终止条件 2：如果当前节点正好等于 key（t.key == key）。
//         // 因为“小于或等于 key 的最大数字”最大也就是 key 自己，不可能再有更接近 key 的了。
//         // 左大括号 { 表示 if 分支开始。
//         if (t.key == key) {
//             // 直接返回 t.key（Java 会自动把 int 装箱成 Integer 对象，称为“自动装箱” Autoboxing）。
//             return t.key;
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 情况 A：目标 key 严格小于当前节点 t.key（例如当前节点是 8，要找 7 的下界）。
//         // 此时当前节点 8 和它右子树里所有比 8 更大的数都超过 7，绝对不可能是 <= 7 的下界！
//         // 左大括号 { 表示 if 分支开始。
//         if (key < t.key) {
//             // 答案只能往左子树里找，直接递归调用 floor(t.left, key) 并把结果原样返回。
//             return floor(t.left, key);
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 情况 B（执行到这里必然满足 key > t.key，例如当前节点是 3，要找 7 的下界）：
//         // 当前节点 t.key (3) 已经满足 <= key (7)，它是一个“保底候选答案”；
//         // 但右子树里可能还藏着比 3 更大、却依然 <= 7 的更优答案（比如 6）！
//         // 所以先递归去右子树试探，把右子树返回的更优候选结果暂存到 Integer 变量 r（right 的首字母）中。
//         Integer r = floor(t.right, key);
//
//         // 回溯决策（floor 算法最关键的一行！）：
//         // 如果右子树找到了更优的合法下界（r != null），就选更大的 r；
//         // 如果右子树返回 null（说明右子树里全是比 key 还大的数，或者右子树为空），就回退采用当前节点 t.key 作为保底答案！
//         // 初学者常见错误：漏掉 r != null 判断而直接 return floor(t.right, key)，那样只要右子树无解就会丢掉当前节点这个正确答案！
//         return r != null ? r : t.key;
//
//     // 右大括号 } 表示 floor 方法结束。
//     }
//
//     // 定义 ceiling（英语意为“天花板/向上取整”，这里指“上界”）方法：在以 t 为根的 BST 中，找 >= key 的最小键。
//     // 同样返回 Integer，无解时返回 null；它与 floor 是完全对称的镜像逻辑。
//     // 左大括号 { 表示 ceiling 方法体开始。
//     public static Integer ceiling(Node t, int key) {
//         // 递归终止条件 1：遇到空树或走到空指针，当前子树没有 >= key 的节点。
//         // 左大括号 { 表示 if 分支开始。
//         if (t == null) {
//             // 返回 null 表示当前子树无上界。
//             return null;
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 递归终止条件 2：当前节点的值正好等于 key，它就是 >= key 的最小值。
//         // 左大括号 { 表示 if 分支开始。
//         if (t.key == key) {
//             // 直接自动装箱返回 t.key。
//             return t.key;
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 情况 A：目标 key 严格大于当前节点 t.key（例如当前节点是 8，要找 10 的上界）。
//         // 当前节点 8 和左子树所有数都比 10 小，不可能满足 >= 10，因此答案只可能在右子树。
//         // 左大括号 { 表示 if 分支开始。
//         if (key > t.key) {
//             // 直接递归去右子树查找并返回结果。
//             return ceiling(t.right, key);
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 情况 B（执行到这里必然满足 key < t.key，例如当前节点是 8，要找 7 的上界）：
//         // 当前节点 t.key (8) 已经满足 >= key (7)，是“保底候选上界”；
//         // 但左子树里可能存在比 8 更小、却仍 >= 7 的更紧上界，于是先递归去左子树试探，结果存入 l（left 的首字母）。
//         Integer l = ceiling(t.left, key);
//
//         // 回溯决策：如果左子树找到了更小的合法上界（l != null），返回 l；否则回退返回当前保底节点 t.key。
//         return l != null ? l : t.key;
//
//     // 右大括号 } 表示 ceiling 方法结束。
//     }
//
//     // main 是 Java 程序的固定启动入口方法；JVM 启动 BstFloor 类时自动从这里开始逐行执行。
//     // String[] args 用于接收命令行传入的参数数组（本程序未使用命令行参数）。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) {
//         // 手动嵌套调用 new Node(...) 构造一棵包含 4 个节点的合法二叉搜索树 t：
//         // 根节点为 8；左孩子为 3（3 没有左孩子，右孩子为 6）；右孩子为 12（左右孩子都为 null）。
//         // 树形结构为：8 的左边是 3 -> 右边挂 6；8 的右边是 12。中序顺序为 3 < 6 < 8 < 12，满足 BST 性质。
//         Node t = new Node(8, new Node(3, null, new Node(6, null, null)), new Node(12, null, null));
//
//         // System.out.println 是标准控制台打印方法，输出字符串并在末尾自动换行。
//         // 这里打印第 1 组测试的标题，方便在终端里分段查看输出。
//         System.out.println("=== 1. contains 存在性查找测试 ===");
//
//         // 测试查找树中存在的键 6：路径 8 -> 左(3) -> 右(6) 命中，返回 true；+ 号用于把字符串和布尔值拼成一句话。
//         System.out.println("contains(t,6) = " + contains(t, 6));
//
//         // 测试查找树中不存在的键 5：路径 8 -> 左(3) -> 右(6) -> 左(null)，走到空节点返回 false。
//         System.out.println("contains(t,5) = " + contains(t, 5));
//
//         // 测试空树边界：传入 null 作为根节点，触发 contains 首行 if (t == null)，安全返回 false 而不崩溃。
//         System.out.println("contains(null,6) = " + contains(null, 6));
//
//         // 打印第 2 组 floor 下界查找测试的标题。
//         System.out.println("=== 2. floor 下界查找测试 (不超过目标的最大键) ===");
//
//         // 创建一个包含 5 个代表性测试目标的 int 数组 targets：
//         // 1（比全树最小值 3 还小，测无解 null）、6（精确命中节点）、7（落在 6 和 8 之间，测左子树右分支回溯）、
//         // 10（落在 8 和 12 之间，测右子树无解回退根节点 8）、15（比全树最大值 12 还大，测返回最大键 12）。
//         int[] targets = new int[]{1, 6, 7, 10, 15};
//
//         // 增强 for 循环（for-each）：依次把数组 targets 里的每个整数取出来放进临时变量 x 中执行循环体。
//         // 左大括号 { 表示循环体开始。
//         for (int x : targets) {
//             // 调用 floor(t, x) 并打印结果；当返回 null 时，字符串拼接会友好地显示 "null" 而不会报错。
//             System.out.println("floor(t, " + x + ") = " + floor(t, x));
//
//         // 右大括号 } 表示 floor 测试循环结束。
//         }
//
//         // 测试 floor 的空树边界：传入 null，预期返回 null。
//         System.out.println("floor(null, 7) = " + floor(null, 7));
//
//         // 打印第 3 组 ceiling 上界查找测试的标题。
//         System.out.println("=== 3. ceiling 上界查找测试(不小于目标的最小键) ===");
//
//         // 再次用增强 for 循环遍历同一组 5 个测试目标，验证 ceiling（上界）在全部典型位置的对称行为：
//         // 1 -> 3，6 -> 6，7 -> 8，10 -> 12，15 -> null（比全树最大值 12 还大，无上界）。
//         // 左大括号 { 表示循环体开始。
//         for (int x : targets) {
//             // 调用 ceiling(t, x) 并把目标和结果拼接输出到终端。
//             System.out.println("ceiling(t, " + x + ") = " + ceiling(t, x));
//
//         // 右大括号 } 表示 ceiling 测试循环结束。
//         }
//
//         // 测试 ceiling 的空树边界：传入 null，预期返回 null。
//         // 注意：原文件这里把 System 误拼成了 Sysem，会导致 javac 直接报“找不到程序包 Sysem”编译失败；已修复为 System。
//         System.out.println("ceiling(null, 7) = " + ceiling(null, 7));
//
//     // 右大括号 } 表示 main 方法结束，程序正常退出（退出码 0）。
//     }
//
// // 最外层右大括号 } 表示 BstFloor 类定义全部结束。
// }
