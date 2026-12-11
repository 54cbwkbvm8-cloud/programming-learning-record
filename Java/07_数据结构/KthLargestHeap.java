import java.util.NoSuchElementException;
import java.util.Scanner;

public class KthLargestHeap {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            int n = in.nextInt();
            int k = in.nextInt();
            if (n < 0 || k < 1 || k > n) {
                throw new IllegalArgumentException("非法长度或 K");
            }
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = in.nextInt();
            }
            System.out.println(kthLargest(a, k));
        } catch (NoSuchElementException | IllegalArgumentException e) {
            System.err.println("输入错误：" + (e.getMessage() == null ? "缺少数据或格式不正确" : e.getMessage()));
        }
    }








    public static int kthLargest(int[] a, int k) {
        if (a == null || k < 1 || k > a.length) {
            throw new IllegalArgumentException("非法数组或 K");
        }


        int[] heap = new int[k];
        int size = 0;

        for (int value : a) {
            if (size < k) {
                heap[size] = value;
                siftUp(heap, size);
                size++;
            } else if (value > heap[0]) {
                heap[0] = value;
                siftDown(heap, 0, size);
            }
        }
        return heap[0];
    }

    private static void siftUp(int[] heap, int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[parent] <= heap[index]) {
                break;
            }
            swap(heap, parent, index);
            index = parent;
        }
    }

    private static void siftDown(int[] heap, int index, int size) {
        while (index < size / 2) {
            int left = 2 * index + 1;
            int right = left + 1;
            int smallest = index;

            if (left < size && heap[left] < heap[smallest]) {
                smallest = left;
            }
            if (right < size && heap[right] < heap[smallest]) {
                smallest = right;
            }
            if (smallest == index) {
                break;
            }
            swap(heap, index, smallest);
            index = smallest;
        }
    }

    private static void swap(int[] heap, int i, int j) {
        int tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 NoSuchElementException：读取不存在元素的运行时异常，Scanner 输入不足或格式错误可由此捕获。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.NoSuchElementException;
// // import 导入标准库中的 Scanner：将输入流中的文本切分为 token，并读取整数或字符串。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.Scanner;
//
// // public class 声明公开类 KthLargestHeap，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class KthLargestHeap {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // try-with-resources 在圆括号内创建 Scanner，System.in 是标准输入；无论正常结束还是异常退出，Scanner 都会自动关闭。
//         try (Scanner in = new Scanner(System.in)) {
//             // nextInt 读取下一个整数 token，赋值给 n（数组长度）；int 是 32 位有符号整数，非法字符或超范围数会触发输入异常。
//             int n = in.nextInt();
//             // 读取第二个整数 k；它表示第 K 大的名次或窗口长度，从 1 开始，必须不大于 n。
//             int k = in.nextInt();
//             // if 检查非法参数；逻辑或符号 || 只要一个条件为真就进入大括号，必须在分配数组前完成检查。
//             if (n < 0 || k < 1 || k > n) {
//                 // throw new 创建并抛出参数异常，中止当前正常路径，交由下方 catch 处理；不能把非法长度继续用于数组分配。
//                 throw new IllegalArgumentException("非法长度或 K");
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // int[] 表示整型数组引用；new int[n] 创建 n 个初始为 0 的单元，下标从 0 到 n-1。
//             int[] a = new int[n];
//             // for 的三个部分分别初始化 i 为 0、检查 i 小于 n、每轮 i++ 加一；避免写成 i <= n 导致越界。
//             for (int i = 0; i < n; i++) {
//                 // in.nextInt 读取一个整数，a[i] 用方括号定位当前元素，将输入写入数组；循环保证读取 n 个元素。
//                 a[i] = in.nextInt();
//             // 右大括号结束上方 for 循环 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // 调用 kthLargest，将数组 a 和名次 k 传给算法，返回整数后 println 输出；重复值按出现次数参与排名。
//             System.out.println(kthLargest(a, k));
//         // catch 的竖线表示同时捕获两种不同异常；输入不足或非整数属于 NoSuchElementException 家族，长度不合法属于 IllegalArgumentException。
//         } catch (NoSuchElementException | IllegalArgumentException e) {
//             // System.err 是标准错误输出，不混入合法结果；三元运算符根据异常是否带消息选择默认提示或原消息。
//             System.err.println("输入错误：" + (e.getMessage() == null ? "缺少数据或格式不正确" : e.getMessage()));
//         // 右大括号结束上方 catch 异常处理 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     /**
//      * 求数组中第 K 大的元素（使用大小为 K 的小顶堆）。
//      *
//      * @param a 数组
//      * @param k 第 K 大，从 1 开始
//      * @return 第 K 大的元素
//      */
//     // 公开静态方法接收整型数组和从 1 开始的 k，返回第 k 大的 int；调用者无需创建类实例。
//     public static int kthLargest(int[] a, int k) {
//         // 先检查 a 是否为 null，再检查 k 范围；|| 短路保证空数组引用时不会继续求 a.length，k 等于 0 或超过长度都非法。
//         if (a == null || k < 1 || k > a.length) {
//             // 非法数组或名次抛 IllegalArgumentException；避免从长度为 0 的堆读取 heap[0]。
//             throw new IllegalArgumentException("非法数组或 K");
//         // 右大括号结束上方 if 条件分支 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//
//         // 小顶堆：堆顶为当前 K 个元素中的最小值
//         // 创建长度固定为 k 的数组来模拟小顶堆；堆是父节点不大于孩子的完全二叉树，并不是整个数组有序。
//         int[] heap = new int[k];
//         // size 保存当前堆的有效元素数，初始为 0；数组容量 k 不等于当前已插入的元素数。
//         int size = 0;
//
//         // 增强 for 将 a 中每个整数依次赋给 value，无须手写下标；每轮维护当前最大的 k 个数。
//         for (int value : a) {
//             // 如果 size 小于 k，堆尚未填满，直接插入当前元素而无需和堆顶比较。
//             if (size < k) {
//                 // heap[size] 是下一个空位，将 value 放到堆数组末端；必须先确认 size 小于容量。
//                 heap[size] = value;
//                 // 调用 siftUp 对刚放入的下标进行上浮，交换较大的父节点，恢复小顶堆性质。
//                 siftUp(heap, size);
//                 // size++ 将有效长度加一；插入后才更新大小，避免把未初始化单元计入堆。
//                 size++;
//             // else if 表示堆已满时才比较 value 和堆顶；新值更大才值得替换当前最大 k 个中的最小值。
//             } else if (value > heap[0]) {
//                 // 用当前更大的 value 覆盖根节点 heap[0]，淘汰旧的最小候选；此时可能破坏堆性质。
//                 heap[0] = value;
//                 // 从根下标 0 开始执行下沉，size 是实际有效元素数；重新找到最小候选放在根。
//                 siftDown(heap, 0, size);
//             // 右大括号结束上方 else if 分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//         // 右大括号结束上方 for 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//         // 遍历结束，堆保留最大 k 个元素（包括重复），根是其中最小值，所以恰好是第 k 大；无需把堆完全排序。
//         return heap[0];
//     // 右大括号结束上方 方法 kthLargest 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // siftUp 是私有静态辅助方法，heap 传入同一数组引用，index 是待修复节点的位置；void 表示直接修改数组无需返回。
//     private static void siftUp(int[] heap, int index) {
//         // 根的下标为 0；只有 index 大于 0 才有父节点，避免计算无效父下标。
//         while (index > 0) {
//             // 零基堆父节点公式 (index - 1) / 2；整数除法丢弃小数部分，例如下标 4 的父节点是 1。
//             int parent = (index - 1) / 2;
//             // 若父值已经小于或等于子值，当前路径满足小顶堆规则，不需要交换相等元素。
//             if (heap[parent] <= heap[index]) {
//                 // break 立即结束最近的 while 循环；继续上浮只会浪费操作。
//                 break;
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // swap 交换父子位置，把较小的值向根方向移动；数组引用使修改对调用者可见。
//             swap(heap, parent, index);
//             // 将当前下标更新为 parent，下一轮继续检查更高一层；遗漏更新可能造成死循环。
//             index = parent;
//         // 右大括号结束上方 while 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 siftUp 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // siftDown 接收堆、当前下标、有效长度；只在有效区间内下沉，不能访问数组未使用的部分。
//     private static void siftDown(int[] heap, int index, int size) {
//         // 只有 index 小于 size/2 才可能拥有左孩子；到达叶节点就停止，也避免极大下标乘二溢出。
//         while (index < size / 2) {
//             // 完全二叉树用零基数组存储时，左孩子下标为 2*index+1；先确认有孩子才计算。
//             int left = 2 * index + 1;
//             // 右孩子下标等于左孩子加一；最后一个父节点可能没有右孩子，因此后面仍需边界检查。
//             int right = left + 1;
//             // 假定当前节点最小，smallest 保存候选下标而不是元素数值，后续与孩子比较更新它。
//             int smallest = index;
//
//             // && 短路：先验证左孩子下标有效，再访问 heap[left] 比较值；反过来写可能数组越界。
//             if (left < size && heap[left] < heap[smallest]) {
//                 // 左孩子更小时更新最小候选下标，供右孩子比较和后续交换使用。
//                 smallest = left;
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // 验证右孩子有效后，与当前最小候选比较，不是只和根比较；保证最终选出三个中的最小者。
//             if (right < size && heap[right] < heap[smallest]) {
//                 // 右孩子更小时把 smallest 更新为 right；相等时无需改变候选。
//                 smallest = right;
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // 如果最小候选仍是 index，表示父值不大于孩子，局部堆性质已经恢复。
//             if (smallest == index) {
//                 // break 结束下沉循环，避免无意义的自我交换和死循环。
//                 break;
//             // 右大括号结束上方 if 条件分支 的代码块。
//             // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//             }
//             // 将当前节点与最小孩子交换，使较小值上移、较大值下移，保持父节点最小。
//             swap(heap, index, smallest);
//             // index 更新为被交换的孩子位置，继续检查刚下沉的值；下一轮层级更深。
//             index = smallest;
//         // 右大括号结束上方 while 循环 的代码块。
//         // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//         }
//     // 右大括号结束上方 方法 siftDown 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 交换方法接受数组引用与两个下标 i、j；不创建新数组，直接修改这两个元素。
//     private static void swap(int[] heap, int i, int j) {
//         // 临时变量 tmp 先保存 heap[i] 的旧值；否则下一行覆盖后就丢失该值。
//         int tmp = heap[i];
//         // 把 j 位置的值复制到 i 位置，此时旧 i 值仍保存在 tmp 中。
//         heap[i] = heap[j];
//         // 把 tmp 写回 j 位置，完成交换；两次赋值不能简单写成 a=b; b=a。
//         heap[j] = tmp;
//     // 右大括号结束上方 方法 swap 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 KthLargestHeap 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
