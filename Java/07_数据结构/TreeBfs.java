import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TreeBfs {
    public static List<Integer> bfs(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            Node cur = queue.poll();
            result.add(cur.val);
            if (cur.left != null) {
                queue.offer(cur.left);
            }
            if (cur.right != null) {
                queue.offer(cur.right);
            }
        }
        return result;
    }

    public static List<List<Integer>> levels(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node cur = queue.poll();
                level.add(cur.val);
                if (cur.left != null) {
                    queue.offer(cur.left);
                }
                if (cur.right != null) {
                    queue.offer(cur.right);
                }
            }
            result.add(level);
        }
        return result;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        System.out.println(bfs(root));
        System.out.println(levels(root));
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：TreeBfs.java
// // 本文件作用：演示二叉树的“广度优先搜索”（BFS，也叫“层序遍历”），即一层一层从左到右访问节点。
// // 本文件提供两个方法：
// //   1. bfs(root)：把所有节点按层序放进一个一维列表返回，如 [1, 2, 3, 4]；
// //   2. levels(root)：把每一层分别放进独立小列表，返回二维列表，如 [[1], [2, 3], [4]]。
// // 本文件依赖同目录下的 Node.java。
// // ============================================================================
//
// // import（英语意为“导入”）语句告诉 Java 编译器：下面代码会用到官方工具箱里的某个现成类。
// // java.util.ArrayList 是“动态数组列表”，像一个可以自动变长的小盒子清单，用来存放结果。
// // 分号 ; 结束导入语句；如果不导入，写 ArrayList 时编译器会报“找不到符号”。
// import java.util.ArrayList;
//
// // 导入 java.util.LinkedList（链表），在这里我们把它当作“队列”（Queue）的具体实现来用。
// // 为什么需要它？因为 Queue 只是一个“接口（规范）”，不能直接 new Queue()，必须用 LinkedList 这样的实现类来创建对象。
// import java.util.LinkedList;
//
// // 导入 java.util.List（列表接口），它是 ArrayList 的上级抽象类型，编程规范推荐用 List 作为变量和返回值类型。
// import java.util.List;
//
// // 导入 java.util.Queue（队列接口）。队列的特点是“先进先出”（FIFO，First In First Out），就像超市排队结账，
// // 先排进来的节点先被取出处理，这正好天然符合“一层一层访问”的层序遍历规律。
// import java.util.Queue;
//
// // public 表示公开类；class 表示定义类；TreeBfs 是类名，必须与文件名 TreeBfs.java 完全一致。
// // 左大括号 { 表示 TreeBfs 类定义开始。
// public class TreeBfs {
//     // public 表示外部其他类也能调用此方法；static 表示静态方法，可直接用 TreeBfs.bfs(...) 调用。
//     // List<Integer> 是返回值类型，表示返回一个“装满整数的列表”（尖括号 <> 叫“泛型”，Integer 是 int 的包装类，因为列表里不能直接写基本类型 int）。
//     // bfs 是方法名（Breadth-First Search 缩写）；Node root 是参数，表示传入二叉树的根节点。
//     // 左大括号 { 表示 bfs 方法的代码块开始。
//     public static List<Integer> bfs(Node root) {
//         // 创建一个空的动态列表 result（英语意为“结果”），用来按顺序收集访问到的每一个节点数字。
//         // 右边的 new ArrayList<>() 中的空尖括号 <> 叫“菱形语法”，Java 会自动推断里面装的是 Integer。
//         List<Integer> result = new ArrayList<>();
//
//         // 边界检查：如果传入的根节点 root 等于 null（空树），就不需要排队遍历了。
//         // 左大括号 { 表示空树分支开始。
//         if (root == null) {
//             // 直接返回一个空列表 []（而不是返回 null），这样调用方拿到结果后不会轻易报空指针异常。
//             return result;
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 创建一个专门存放二叉树节点（Node）的队列 queue，底层用 LinkedList 实现。
//         // 队列就像一条单向通道：新来的节点从队尾进（offer），轮到处理的节点从队头出（poll）。
//         Queue<Node> queue = new LinkedList<>();
//
//         // offer（英语意为“放入/入队”）把根节点 root 放到队列的末尾，作为整个层序遍历的“第 1 个排队者”。
//         // 此时队列状态：[节点1]。
//         queue.offer(root);
//
//         // while（英语意为“当……时重复执行”）是循环语句。
//         // queue.isEmpty() 判断队列是不是空的（空返回 true，不空返回 false）；
//         // 前面的感叹号 ! 是“逻辑非（取反）”运算符，所以 !queue.isEmpty() 的意思是“只要队列里还有节点，就继续循环”。
//         // 左大括号 { 表示 while 循环体开始。
//         while (!queue.isEmpty()) {
//             // poll（英语意为“拉出/出队”）把排在最前面的节点从队列头部取出来并移除，存进变量 cur（current 当前的缩写）。
//             // 如果忘记调用 poll，队列永远不会变空，程序会陷入死循环！
//             Node cur = queue.poll();
//
//             // 把当前取出的节点里的数字 cur.val 追加到结果列表 result 的末尾。
//             result.add(cur.val);
//
//             // 检查当前节点 cur 有没有左孩子（!= 表示“不等于”）。
//             // 必须先判断不为 null 再入队，否则把 null 放进队列后，后面访问 cur.val 会报 NullPointerException。
//             // 左大括号 { 表示左孩子判断分支开始。
//             if (cur.left != null) {
//                 // 如果有左孩子，就把左孩子排到队列末尾，等当前这一层全部处理完后再轮到它。
//                 queue.offer(cur.left);
//
//             // 右大括号 } 表示左孩子判断分支结束。
//             }
//
//             // 检查当前节点 cur 有没有右孩子（注意：这里是独立的 if，不是 else if，因为左右孩子可能同时存在！）。
//             // 左大括号 { 表示右孩子判断分支开始。
//             if (cur.right != null) {
//                 // 如果有右孩子，也排到队列末尾（排在左孩子后面，从而保证同一层严格“从左到右”的顺序）。
//                 queue.offer(cur.right);
//
//             // 右大括号 } 表示右孩子判断分支结束。
//             }
//
//         // 右大括号 } 表示 while 循环体结束；程序会跳回 while 条件行再次检查队列是否为空。
//         }
//
//         // 队列已空，说明整棵树的所有节点都访问完毕，用 return 把收集好的结果列表 result 返回给调用者。
//         return result;
//
//     // 右大括号 } 表示 bfs 方法结束。
//     }
//
//     // 定义第二个公开静态方法 levels（英语意为“各层”），按“分层”的格式返回整棵树。
//     // List<List<Integer>> 表示“列表里面套着列表”（外层列表装每一层，内层列表装这一层的所有数字）。
//     // 参数 Node root 是树的根节点；左大括号 { 表示 levels 方法开始。
//     public static List<List<Integer>> levels(Node root) {
//         // 创建一个空的外层列表 result，最终存放形如 [[1], [2, 3], [4]] 的分层结果。
//         List<List<Integer>> result = new ArrayList<>();
//
//         // 空树边界检查：如果 root 为 null，直接返回空的二维列表 []。
//         // 左大括号 { 表示 if 分支开始。
//         if (root == null) {
//             // 结束方法并返回空列表 result。
//             return result;
//
//         // 右大括号 } 表示 if 分支结束。
//         }
//
//         // 创建一个新的空队列 queue，用于存放等待访问的节点。
//         Queue<Node> queue = new LinkedList<>();
//
//         // 先把第 1 层的根节点放进队列。
//         queue.offer(root);
//
//         // 外层 while 循环：每执行完整的一轮，就恰好处理完二叉树的“一整层”。
//         // 左大括号 { 表示 while 循环体开始。
//         while (!queue.isEmpty()) {
//             // 【分层核心技巧！】在开始处理这一层之前，先立刻记下当前队列里一共有多少个节点，存入变量 size。
//             // 为什么必须提前用 int size 存起来，而不能直接写在下面 for 循环条件里的 i < queue.size()？
//             // 因为循环过程中我们会不断把“下一层的孩子”放进队列，queue.size() 会实时变大！
//             // 如果不提前拍快照锁定 size，当前层和下一层就会混在一起，分层就失败了！
//             int size = queue.size();
//
//             // 创建一个新的小列表 level，专门存放“当前这一层”的所有节点数值。
//             List<Integer> level = new ArrayList<>();
//
//             // 内层 for 循环：精准循环 size 次，确保只把“当前这一层”的节点全部取出，不碰刚入队的下一层节点。
//             // int i = 0：计数器从 0 开始；i < size：只要还没取够 size 个就继续；i++：每取一个计数器加 1。
//             // 左大括号 { 表示 for 循环体开始。
//             for (int i = 0; i < size; i++) {
//                 // 从队头取出属于当前层的第 i+1 个节点，存入 cur。
//                 Node cur = queue.poll();
//
//                 // 把当前节点的数值加入本层的小列表 level 中。
//                 level.add(cur.val);
//
//                 // 如果当前节点有左孩子，就把左孩子排进队尾（留给下一轮外层 while 处理）。
//                 // 左大括号 { 表示 if 分支开始。
//                 if (cur.left != null) {
//                     // 将左孩子入队。
//                     queue.offer(cur.left);
//
//                 // 右大括号 } 表示 if 分支结束。
//                 }
//
//                 // 如果当前节点有右孩子，也把右孩子排进队尾。
//                 // 左大括号 { 表示 if 分支开始。
//                 if (cur.right != null) {
//                     // 将右孩子入队。
//                     queue.offer(cur.right);
//
//                 // 右大括号 } 表示 if 分支结束。
//                 }
//
//             // 右大括号 } 表示内层 for 循环结束，此时当前这一层的所有节点都已收集进 level，队列里剩下的全是下一层节点。
//             }
//
//             // 把已经收集好的“当前层小列表” level 整体加入外层结果列表 result 中。
//             result.add(level);
//
//         // 右大括号 } 表示外层 while 循环结束，回到 while 条件检查是否还有下一层节点。
//         }
//
//         // 所有层都处理完毕，返回最终的二维分层列表 result。
//         return result;
//
//     // 右大括号 } 表示 levels 方法结束。
//     }
//
//     // 程序启动入口 main 方法，用于构造示例二叉树并测试上面两个方法。
//     // 左大括号 { 表示 main 方法开始。
//     public static void main(String[] args) {
//         // 创建根节点 1（利用同目录下独立的 Node.java 类）。
//         Node root = new Node(1);
//
//         // 给根节点 1 挂上左子节点 2。
//         root.left = new Node(2);
//
//         // 给根节点 1 挂上右子节点 3。
//         root.right = new Node(3);
//
//         // 给节点 2 挂上左子节点 4（整棵树共 3 层：第 1 层 1，第 2 层 2 和 3，第 3 层 4）。
//         root.left.left = new Node(4);
//
//         // 调用 bfs(root) 得到 [1, 2, 3, 4] 并打印到控制台（ArrayList 自带友好的 [元素1, 元素2] 打印格式）。
//         System.out.println(bfs(root));
//
//         // 调用 levels(root) 得到 [[1], [2, 3], [4]] 并打印到控制台。
//         System.out.println(levels(root));
//
//     // 右大括号 } 表示 main 方法结束，程序退出。
//     }
//
// // 最外层右大括号 } 表示 TreeBfs 类定义全部结束。
// }
