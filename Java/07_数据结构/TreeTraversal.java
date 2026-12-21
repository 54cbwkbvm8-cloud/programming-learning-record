public class TreeTraversal {
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        show(root);
        System.out.println("空树： ");
        show(null);
    }

    static void show(Node root) {
        if (root == null) {
            System.out.println("null");
            return;
        }
        preorder(root);
        System.out.println();
    }

    static void preorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.val + " ");
        preorder(node.left);
        preorder(node.right);
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：TreeTraversal.java
// // 本文件作用：演示二叉树的“前序遍历”（Pre-order Traversal，访问顺序：根节点 -> 左子树 -> 右子树），
// // 并演示空树（null）的边界处理。
// // 本文件依赖同目录下的 Node.java（保存二叉树节点定义）。
// // ============================================================================
//
// // public 表示公开类；class 表示定义类；TreeTraversal（意为“树的遍历”）是类名，必须和文件名一致。
// // 左大括号 { 表示 TreeTraversal 类的代码块开始。
// public class TreeTraversal {
//     // Java 程序的固定启动入口 main 方法，程序运行后第一条执行的指令从这里开始。
//     // public（公开）、static（静态）、void（无返回值）、String[] args（命令行字符串数组参数）。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) {
//         // 使用外部独立的 Node.java 类创建一个数值为 1 的节点，作为整棵树的根节点存入变量 root。
//         // new 是关键字，用来在内存中新建一个对象并调用其构造方法 Node(1)。
//         Node root = new Node(1);
//
//         // 新建数值为 2 的节点，通过赋值符号 = 挂到根节点 1 的左子树位置（root.left）。
//         root.left = new Node(2);
//
//         // 新建数值为 3 的节点，挂到根节点 1 的右子树位置（root.right）。
//         root.right = new Node(3);
//
//         // 先顺着 root.left 找到节点 2，再把新建的数值为 4 的节点挂到节点 2 的左子树位置。
//         // 此时树的形状为：1 的左孩子是 2、右孩子是 3；2 的左孩子是 4（其余孩子都是 null）。
//         root.left.left = new Node(4);
//
//         // 调用下方定义的静态方法 show，把根节点 root 传进去，按“根 -> 左 -> 右”顺序打印整棵树并换行。
//         // 计算机执行到这行时会暂停 main，跳转进入 show 方法执行，等 show 执行完再回到下一行。
//         show(root);
//
//         // System.out.println(...) 打印提示文字“空树： ”并换行，用来分隔普通树和空树的输出结果。
//         System.out.println("空树： ");
//
//         // 再次调用 show 方法，这次故意传入 null（表示一棵空树），专门测试空树的边界情况。
//         // 如果 show 方法没有先检查 root == null，这里就会崩溃报 NullPointerException。
//         show(null);
//
//     // 右大括号 } 表示 main 方法结束，整个程序运行完毕。
//     }
//
//     // static 表示静态方法，可以直接被 main 调用；void（英语意为“空的/无返回”）表示只负责打印，不返回数据。
//     // show（英语意为“展示”）是面向外部调用的入口方法，接收整棵树的根节点 Node root。
//     // 为什么把原来的 show 拆成 show + preorder 两个方法？
//     // 原代码把“打印 null 并换行”直接写在了递归出口里，导致每个叶子节点的空左右子树都疯狂打印 null 并换行！
//     // 拆开后，show 只负责“整棵树为空时打印一次 null”以及“遍历结束后统一换行”，输出清晰整洁。
//     // 左大括号 { 表示 show 方法体开始。
//     static void show(Node root) {
//         // if 判断传入的整棵树根节点 root 是否等于 null（空树）。
//         // == 是相等比较运算符；左大括号 { 表示条件成立时要执行的分支开始。
//         if (root == null) {
//             // 如果整棵树真的为空，就在屏幕上打印一次 "null" 并换行。
//             System.out.println("null");
//
//             // return 在 void 方法里表示“立刻结束当前方法，不再往下执行后面的 preorder(root)”。
//             // 如果漏写 return，后面还会多打印一个多余的空行。
//             return;
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 执行到这里说明 root 一定不是 null，于是调用真正的递归遍历方法 preorder，把所有节点值依次打印在一行里。
//         preorder(root);
//
//         // System.out.println() 括号里什么都不写，作用是“只输出一个换行符”，
//         // 这样遍历完 1 2 4 3 后光标会跳到下一行，不会和后面 main 打印的“空树： ”粘在同一行里。
//         System.out.println();
//
//     // 右大括号 } 表示 show 方法结束。
//     }
//
//     // static void preorder(Node node) 是真正执行“递归前序遍历”的辅助方法。
//     // preorder（英语意为“前序”）指遍历顺序为：先处理当前节点（根），再处理左子树，最后处理右子树。
//     // 参数 Node node 代表当前正在访问的那一个节点；左大括号 { 表示方法体开始。
//     static void preorder(Node node) {
//         // 递归的终止条件（Base Case）：如果当前走到了空子树（node == null），什么也不打印，直接返回。
//         // 如果删掉这个判断，下一行读取 node.val 会立即抛出 NullPointerException（空指针异常）。
//         // 左大括号 { 表示 if 代码块开始。
//         if (node == null) {
//             // 直接结束本次递归调用，退回到上一层节点继续执行未完成的代码。
//             return;
//
//         // 右大括号 } 表示 if 代码块结束。
//         }
//
//         // 【前序第 1 步：访问根】使用 System.out.print（注意是 print 而不是 println，不会自动换行！）
//         // 取出当前节点保存的整数 node.val，并在后面拼接一个空格 " "，使所有数字整齐排在同一行。
//         System.out.print(node.val + " ");
//
//         // 【前序第 2 步：递归访问左子树】调用 preorder 自己，去处理当前节点的左孩子 node.left。
//         // 计算机会在“调用栈（Call Stack）”里记住当前位置，先一路往左走到底，再逐层退回来。
//         preorder(node.left);
//
//         // 【前序第 3 步：递归访问右子树】等整个左子树全部打印完并退回后，再调用 preorder 处理右孩子 node.right。
//         // 思考：如果把 System.out.print 移到两行递归之间，就变成“中序遍历”；移到最后，就变成“后序遍历”。
//         preorder(node.right);
//
//     // 右大括号 } 表示 preorder 方法结束，返回上一层调用者。
//     }
//
// // 最外层右大括号 } 表示 TreeTraversal 类的定义结束。
// }
