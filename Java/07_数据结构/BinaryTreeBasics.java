public class BinaryTreeBasics {
    static class Node {
        int val;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
        }
    }

    static int height(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(height(root.left), height(root.right));
    }

    static Node sample() {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        return root;
    }

    public static void main(String[] args) {
        System.out.println("空树： " + height(null));
        System.out.println("单节点： " + height(new Node(1)));
        System.out.println("样例：" + height(sample()));
        Node chain = new Node(1);
        chain.right = new Node(2);
        chain.right.right = new Node(3);
        chain.right.right.right = new Node(4);
        System.out.println("单链4节点： " + height(chain));
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：BinaryTreeBasics.java
// // 本文件作用：演示二叉树（Binary Tree）的基础定义，以及如何用“递归”计算一棵二叉树的高度（层数）。
// // 什么是“高度”？从根节点走到最远的叶子节点，一共经过了多少个节点（空树高度为 0，单节点高度为 1）。
// // ============================================================================
//
// // public 表示这个类是公开的，Java 虚拟机（JVM）运行时可以找到并启动它。
// // class 表示定义一个类；BinaryTreeBasics 是类名，必须与文件名 BinaryTreeBasics.java 完全一致。
// // 左大括号 { 表示 BinaryTreeBasics 类的内容从这里开始。
// public class BinaryTreeBasics {
//     // static（英语意为“静态的”）修饰内部类，表示这个 Node 类直接归属于 BinaryTreeBasics 类本身，
//     // 不需要先创建 BinaryTreeBasics 对象就能直接写 new Node(1)。
//     // class Node 表示在 BinaryTreeBasics 内部定义一个“节点图纸”。
//     // 注意：这里的 Node 是内部类，只在 BinaryTreeBasics 内部生效，不会和外部的 Node.java 冲突。
//     // 左大括号 { 表示静态内部类 Node 的定义开始。
//     static class Node {
//         // int 表示整数类型；val（value 的缩写）是成员变量名，用来存储这个节点保存的数字。
//         // 分号 ; 表示语句结束。如果不定义 val，节点就无法携带数据。
//         int val;
//
//         // Node 是类型名，left 是成员变量名，用来存放“左子节点”在内存中的地址（引用）。
//         // 刚创建节点时还没连上左子节点，Java 会自动把 left 初始化为 null（空）。
//         Node left;
//
//         // Node 是类型名，right 是成员变量名，用来存放“右子节点”在内存中的地址（引用），默认值也是 null。
//         // 靠着 left 和 right 两个引用，就能把许多个独立的 Node 对象串成一棵树。
//         Node right;
//
//         // 这是 Node 类的构造方法（名字和类名 Node 完全相同，没有返回值类型）。
//         // 当执行 new Node(1) 时，Java 会先在内存开辟一块空间，再自动调用这个方法把 1 填进去。
//         // int val 是参数，用来接收外部传进来的整数；左大括号 { 表示方法体开始。
//         Node(int val) {
//             // this.val 指的是当前节点对象里的字段 val；右边的 val 是传进来的参数。
//             // 赋值符号 = 把参数的值复制保存到当前对象的 val 空间里。
//             // 初学者常见错误：漏写 this. 写成 val = val，会导致对象里的 val 永远是 0。
//             this.val = val;
//
//         // 右大括号 } 表示构造方法 Node(int val) 结束。
//         }
//
//     // 右大括号 } 表示静态内部类 Node 的定义结束。
//     }
//
//     // static 表示这是一个静态方法，可以直接在 main 方法中写 height(...) 来调用，无需先 new BinaryTreeBasics()。
//     // int 表示这个方法算完后会向调用者返回一个整数（即这棵树的高度）。
//     // height（英语意为“高度”）是方法名；圆括号里的 Node root 是参数，表示传入一棵树的“根节点”（最顶端的节点）。
//     // 左大括号 { 表示 height 方法的代码块从这里开始。
//     static int height(Node root) {
//         // if（英语意为“如果”）用于条件判断；圆括号里是判断条件。
//         // ==（两个等号）是比较运算符，用来判断左右两边是否相等（注意：单个 = 是赋值，两个 == 才是比较！）。
//         // null 表示“空引用”，即当前这里没有任何节点（空树，或者已经走出了叶子节点的下边缘）。
//         // 这是递归的“终止条件（出口）”，如果没有这行判断，后面访问 root.left 会立刻抛出 NullPointerException（空指针异常）并崩溃。
//         // 左大括号 { 表示条件成立时要执行的代码块开始。
//         if (root == null) {
//             // return（英语意为“返回”）立刻结束当前这一次 height 方法的调用，并把数字 0 交回给调用方。
//             // 为什么返回 0？因为空树里一个节点也没有，所以它的高度定义为 0。
//             return 0;
//
//         // 右大括号 } 表示 if 条件分支的代码块结束。
//         }
//
//         // 这一行是整段代码的核心：用“递归”（方法自己调用自己）计算树的高度。
//         // height(root.left)：先请自己算出“左子树”有多高；
//         // height(root.right)：再请自己算出“右子树”有多高；
//         // Math.max(a, b) 是 Java 内置数学工具类的方法，用来取两个数里较大的那一个；
//         // 前面的 1 + 表示“算上当前根节点自己这一层”，再加上左右两棵子树中更高的那一边的高度。
//         // return 把最终算出的整数高度交回给上一层调用者；分号 ; 结束语句。
//         // 初学者常见错误：忘记加 1，导致所有树的高度算出来都是 0。
//         return 1 + Math.max(height(root.left), height(root.right));
//
//     // 右大括号 } 表示 height 方法定义结束。
//     }
//
//     // static 表示静态方法；Node 是返回值类型，表示调用完 sample() 后会交回一棵树的根节点。
//     // sample（英语意为“样例”）是方法名，空圆括号 () 表示调用它时不需要传任何参数。
//     // 左大括号 { 表示 sample 方法开始。
//     static Node sample() {
//         // Node root 声明一个名为 root 的变量，用来记住树的最顶端节点。
//         // new Node(1) 在堆内存中新建一个数值为 1 的节点对象，并把它的地址赋给 root。
//         Node root = new Node(1);
//
//         // root.left 访问根节点 1 的左子树引用；= new Node(2) 新建节点 2 并挂到节点 1 的左边。
//         root.left = new Node(2);
//
//         // root.right 访问根节点 1 的右子树引用；= new Node(3) 新建节点 3 并挂到节点 1 的右边。
//         root.right = new Node(3);
//
//         // root.left.left 先通过 root.left 找到节点 2，再访问节点 2 的 left，把新建的节点 4 挂到节点 2 的左边。
//         // 注意：必须先确保 root.left 不是 null 才能继续写 .left，否则会报空指针异常。
//         root.left.left = new Node(4);
//
//         // root.left.right 找到节点 2 的右边，把新建的节点 5 挂到节点 2 的右边。
//         // 到此为止，整棵样例树的结构是：第 1 层 [1]，第 2 层 [2, 3]，第 3 层 [4, 5]（挂在 2 下面）。
//         root.left.right = new Node(5);
//
//         // return root 把最顶端的根节点地址交回给调用者；有了根节点，就能顺着 left/right 找到整棵树。
//         return root;
//
//     // 右大括号 } 表示 sample 方法定义结束。
//     }
//
//     // public static void main(String[] args) 是所有可独立运行的 Java 程序的固定“主入口”。
//     // public：公开，JVM 才能调用；static：静态，无需先创建对象就能启动；void：无返回值；
//     // main：固定入口名，拼错一个字母都无法运行；String[] args：接收命令行传入的字符串参数数组。
//     // 左大括号 { 表示 main 方法从这里开始执行。
//     public static void main(String[] args) {
//         // System.out.println(...) 是 Java 标准输出语句，把括号里的内容打印到屏幕并自动换行。
//         // "空树： " 是字符串文字（双引号括起来）；加号 + 在字符串旁边起“拼接”作用，会把数字拼成一段文字。
//         // height(null) 把空树传给 height 方法，预期返回 0，最终屏幕打印：空树： 0。
//         System.out.println("空树： " + height(null));
//
//         // new Node(1) 临时创建一个只有 1 个节点的树（左右孩子都是 null），直接传给 height 方法。
//         // height 计算 1 + max(0, 0) = 1，屏幕打印：单节点： 1。
//         System.out.println("单节点： " + height(new Node(1)));
//
//         // 先调用 sample() 拼出那棵 5 个节点、3 层高的样例树并拿到根节点，再把根节点交给 height 计算高度。
//         // height 返回 3，屏幕打印：样例：3。
//         System.out.println("样例：" + height(sample()));
//
//         // 创建一个新节点 1，存入变量 chain（英语意为“链条”），准备演示“退化成一条直线的树”。
//         Node chain = new Node(1);
//
//         // 把新建的节点 2 挂在节点 1 的右边（节点 1 的左边保持为 null）。
//         chain.right = new Node(2);
//
//         // 把新建的节点 3 挂在节点 2 的右边。
//         chain.right.right = new Node(3);
//
//         // 把新建的节点 4 挂在节点 3 的右边，形成 1 -> 2 -> 3 -> 4 共 4 层的纯右斜链条树。
//         chain.right.right.right = new Node(4);
//
//         // 计算这条 4 节点单链的高度（预期为 4），并与说明文字拼接后打印到屏幕。
//         System.out.println("单链4节点： " + height(chain));
//
//     // 右大括号 } 表示 main 方法执行结束，程序至此正常退出。
//     }
//
// // 最外层右大括号 } 表示 BinaryTreeBasics 类的定义全部结束。
// }
