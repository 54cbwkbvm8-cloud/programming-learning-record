import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class StudentSort {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int n = input.nextInt();
            if (n < 0) {
                System.err.println("ERROR: count must be nonnegative");
                return;
            }
            List<Student> students = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String id = input.next();
                String name = input.next();
                String score = input.next();
                students.add(new Student(id, name, score));
            }
            sortByscore(students);
            System.out.println("SCORE");
            printStudents(students);
            sortByName(students);
            System.out.println("NAME");
            printStudents(students);
        } catch (NoSuchElementException e) {
            System.err.println("ERROR: missing or invalid input");
        }
    }

    public static void sortByscore(List<Student> students) {
        students.sort(Comparator.comparingDouble(Student::getScoreValue)
                .thenComparing(Student::getId));
    }

    public static void sortByName(List<Student> students) {
        students.sort(Comparator.comparing(Student::getName)
                .thenComparing(Student::getId));
    }

    public static void printStudents(List<Student> students) {
        for (Student student : students) {
            System.out.println(student.getId() + " " + student.getName() + " " + student.getScore());
        }
    }

    static class Student {
        private final String id;
        private final String name;
        private final String score;

        public Student(String id, String name, String score) {
            this.id = id;
            this.name = name;
            this.score = score;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getScore() {
            return score;
        }

        public double getScoreValue() {
            try {
                double value = Double.parseDouble(score);
                return Double.isFinite(value) ? value : 0;
            } catch (NumberFormatException e) {
                return 0;
            }
        }
    }
}

// ==================== 详细中文注释版（仅供阅读，不参与编译） ====================
// // import 是导入声明，使本文件可直接使用 ArrayList 而不用写完整包名。
// // java.util 是 Java 标准库包；ArrayList 用于可动态扩容的有序列表实现。
// // 导入本身不创建对象，分号结束声明。
// import java.util.ArrayList;
// // import 是导入声明，使本文件可直接使用 Comparator 而不用写完整包名。
// // java.util 是 Java 标准库包；Comparator 用于定义对象比较规则，可组合主键和次级排序键。
// // 导入本身不创建对象，分号结束声明。
// import java.util.Comparator;
// // import 是导入声明，使本文件可直接使用 List 而不用写完整包名。
// // java.util 是 Java 标准库包；List 用于有序列表接口，支持按下标访问。
// // 导入本身不创建对象，分号结束声明。
// import java.util.List;
// // import 是导入声明，使本文件可直接使用 NoSuchElementException 而不用写完整包名。
// // java.util 是 Java 标准库包；NoSuchElementException 用于表示输入已结束或无法取得所需元素；InputMismatchException 是其子类，因此也能处理整数格式错误。
// // 导入本身不创建对象，分号结束声明。
// import java.util.NoSuchElementException;
// // import 是导入声明，使本文件可直接使用 Scanner 而不用写完整包名。
// // java.util 是 Java 标准库包；Scanner 用于读取标准输入，支持 nextInt、next、nextLine 等方法。
// // 导入本身不创建对象，分号结束声明。
// import java.util.Scanner;
//
// // public 表示此顶层类对外可见，class 用来定义类（组织数据和方法的模板）。
// // StudentSort 负责按成绩及姓名排序学生记录；文件名必须为 StudentSort.java，左大括号开始类体。
// public class StudentSort {
//     // main 是 JVM 启动独立程序时调用的入口。
//     // public 对外可见，static 不用创建对象即可调用，void 不返回结果，String[] args 保存命令行参数；本练习使用标准输入或固定演示而不读取 args。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // try-with-resources 是带资源的异常处理语法；括号中 new Scanner(System.in) 创建读取标准输入的扫描器，input 保存其引用。
//         // 离开代码块（正常、return 或异常）时会自动关闭扫描器，避免遗漏 close。
//         try (Scanner input = new Scanner(System.in)) {
//             // int 是32位有符号整数，n 保存第一组元素或记录的数量。
//             // nextInt() 从 Scanner 读取下一个以空白分隔的整数；格式错误、超出 int 范围或输入结束会抛出异常。
//             // 等号初始化变量，分号结束语句。
//             int n = input.nextInt();
//             // if 根据括号中的布尔条件决定是否进入大括号内的代码。
//             // 小于号检查数量是否为负；负数不是合法的元素个数，必须在分配数组或循环之前拒绝。
//             if (n < 0) {
//                 // System.err 是标准错误输出流；println 输出括号中的字符串并换行。
//                 // 错误信息与正常结果 stdout 分开，避免污染正常数据输出。
//                 System.err.println("ERROR: count must be nonnegative");
//                 // return 不带值，立即结束 void main；非法数量不再继续读取或分配数组，Scanner 会由 try-with-resources 自动关闭。
//                 return;
//             // 右大括号结束 if (n < 0) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//             // 创建可扩容的学生对象列表；泛型 Student 限制元素类型，列表里保存对象引用而不是把每个属性拆开，排序时整体移动引用。
//             List<Student> students = new ArrayList<>();
//             // for 的三部分由分号隔开：声明下标 i=0、每轮前判断 i<n、每轮后 i++（加1）。
//             // 当 i 等于 n 时停止，刚好执行 n 次，避免访问长度为 n 的数组的非法下标。
//             for (int i = 0; i < n; i++) {
//                 // String 是字符串类型，id 保存下一段非空白文本作为学号；next() 不会读取包含空格的完整姓名或学号。
//                 // 保留字符串可以避免丢失学号前导0。
//                 String id = input.next();
//                 // 读取下一个非空白 token 作为姓名；String 保存文本。
//                 // 姓名包含空格时原输入协议不支持，不能误认为 next 等同于 nextLine。
//                 String name = input.next();
//                 // 用字符串保存原始成绩，便于打印原文本并保留小数格式；后面 getScoreValue 才将它转换为 double 以供数值排序。
//                 String score = input.next();
//                 // new Student 调用构造方法创建含学号、姓名、成绩的对象；add 把该对象引用追加到列表。
//                 // 三项属性作为整体保存，排序不会使姓名和成绩错配。
//                 students.add(new Student(id, name, score));
//             // 右大括号结束 for (int i = 0; i < n; i++) 的代码块。
//             // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//             }
//             // 调用按成绩排序的方法，传入列表引用；sort 原地改变元素顺序。
//             // 保留原方法名大小写，避免破坏已有调用。
//             sortByscore(students);
//             // 输出 SCORE 标记，表示下面是按成绩排序的记录；println 会换行。
//             System.out.println("SCORE");
//             // 调用统一的打印方法，按照列表此刻的顺序逐个打印学生；先按成绩调用一次，再按姓名调用一次。
//             printStudents(students);
//             // 调用姓名排序方法，直接修改当前列表顺序；后面的输出将体现新的排序规则。
//             sortByName(students);
//             // 输出 NAME 标记，表示随后是按姓名排序的记录。
//             System.out.println("NAME");
//             // 调用统一的打印方法，按照列表此刻的顺序逐个打印学生；先按成绩调用一次，再按姓名调用一次。
//             printStudents(students);
//         // 左侧右大括号结束 try 块；catch 捕获输入不足异常及其子类 InputMismatchException（格式错误或整数溢出），e 保存异常对象。
//         // 只有发生匹配异常才进入该块，正常输入不会打印错误。
//         } catch (NoSuchElementException e) {
//             // 向标准错误流打印输入缺失或无效的提示。
//             // 此处不输出 Java 的异常调用栈，也不生成一个虚假的正常计算结果。
//             System.err.println("ERROR: missing or invalid input");
//         // 右大括号结束 catch (NoSuchElementException e) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//     // 右大括号结束 public static void main(String[] args) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // public 允许外部调用，static 不需要创建 StudentSort 对象，void 表示不返回结果；参数为 Student 列表，方法直接改变列表顺序。
//     public static void sortByscore(List<Student> students) {
//         // sort 接收比较器（Comparator），comparingDouble 为每个 Student 调用 getScoreValue 取得 double 排序键，默认升序。
//         // :: 是方法引用，相当于传入一个提取成绩的函数；本行括号尚未闭合，下一行继续添加次级规则。
//         students.sort(Comparator.comparingDouble(Student::getScoreValue)
//                 // thenComparing 在主要排序键相同时按 getId 得到的学号字符串升序比较；点号连接上一行比较器，两个右括号分别结束方法调用。
//                 // 学号是字典序，不是整数大小顺序。
//                 .thenComparing(Student::getId));
//     // 右大括号结束 public static void sortByscore(List<Student> students) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 声明按姓名排序的公开静态方法，参数是 Student 对象列表；排序在原列表上完成，不新建另一份学生数据。
//     public static void sortByName(List<Student> students) {
//         // comparing 使用 getName 返回的 String 作为主要排序键，按照字符串自然顺序比较（不是中文拼音排序）；方法引用 :: 由比较器在排序过程中调用。
//         students.sort(Comparator.comparing(Student::getName)
//                 // thenComparing 在主要排序键相同时按 getId 得到的学号字符串升序比较；点号连接上一行比较器，两个右括号分别结束方法调用。
//                 // 学号是字典序，不是整数大小顺序。
//                 .thenComparing(Student::getId));
//     // 右大括号结束 public static void sortByName(List<Student> students) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 声明打印学生列表的公开静态方法，void 不返回值；与排序方法分离可以重复使用，避免复制输出代码。
//     public static void printStudents(List<Student> students) {
//         // 增强 for 依次取出列表中的 Student 引用到 student，按当前列表顺序访问；此循环不负责排序。
//         for (Student student : students) {
//             // 通过三个 getter 读取同一个对象的学号、姓名和原始成绩；+ 拼接字符串并插入空格，println 每名学生输出一行。
//             System.out.println(student.getId() + " " + student.getName() + " " + student.getScore());
//         // 右大括号结束 for (Student student : students) 的代码块。
//         // 循环体结束后回到循环条件或更新下标继续判断；若条件不成立则执行块后语句。
//         }
//     // 右大括号结束 public static void printStudents(List<Student> students) 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
//
//     // 静态嵌套类 Student 是学生对象的模板，位于 StudentSort 内部；static 表示创建学生无需先创建外层对象。
//     // 左大括号开始类定义。
//     static class Student {
//         // private 限制直接访问，final 要求此字段初始化后不可再赋值，String 保存学号文本；字段属于每个 Student 对象。
//         private final String id;
//         // 声明每个对象自己的姓名字段；private 实现封装，final 保护引用不被重新赋值，String 本身不可变。
//         private final String name;
//         // 保存原始成绩字符串而非 double，这使输出仍保留例如 90.00 的格式；final 确保排序期间成绩不会被改写。
//         private final String score;
//
//         // 构造方法与类同名且无返回类型，new Student 时执行；三个 String 形参接收学号、姓名、成绩，为当前对象初始化字段。
//         public Student(String id, String name, String score) {
//             // this 指当前创建的对象，左侧 this.id 是对象字段，右侧 id 是构造方法参数；赋值将参数保存到字段，避免同名变量遮蔽。
//             this.id = id;
//             // 把参数 name 保存到当前对象的 name 字段；使用 this 区分同名参数与成员，不能只写 name=name。
//             this.name = name;
//             // 把原成绩字符串保存到当前学生对象的 final 字段；此处不解析数值，后面排序方法才执行转换。
//             this.score = score;
//         // 右大括号结束 public Student(String id, String name, String score) 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//
//         // getter 是读取私有字段的方法；public 允许其他代码调用，返回类型 String，不接收参数。
//         public String getId() {
//             // 返回当前学生的学号字符串引用，结束方法；调用者可据此显示或比较学号。
//             return id;
//         // 右大括号结束 public String getId() 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//
//         // 公开的姓名读取方法，返回 String；括号为空表示无需传入参数。
//         public String getName() {
//             // 返回当前对象保存的姓名；不会修改姓名字段。
//             return name;
//         // 右大括号结束 public String getName() 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//
//         // 公开方法返回原始成绩字符串，用于打印，不是用于数值比较的 double 版本。
//         public String getScore() {
//             // 返回原始成绩字符串；例如输入 90.00 仍输出 90.00，不会因为数值转换而丢失格式。
//             return score;
//         // 右大括号结束 public String getScore() 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//
//         // 声明返回 double（64位浮点数）的公开方法，把成绩文本转换为可比较的数值。
//         // 排序比较器会多次调用它。
//         public double getScoreValue() {
//             // try 块包住可能抛出异常的数值转换；如果解析失败，Java 跳到对应 catch，避免排序因非法成绩文本而中止。
//             try {
//                 // Double 是 double 的包装类，静态 parseDouble 将 score 字符串解析为双精度数值；无法识别的文本会抛 NumberFormatException，但 NaN 或 Infinity 可能解析成功，所以还需下一行判断。
//                 double value = Double.parseDouble(score);
//                 // isFinite 判断 value 是否是有限实数；三元运算符 条件?真值:假值 在合法时返回 value，否则按原非法成绩回退策略返回0。
//                 // NaN 和正负无穷不作为真实成绩排序。
//                 return Double.isFinite(value) ? value : 0;
//             // 结束 try 块并捕获数字格式异常，e 是异常对象引用；只有解析失败才执行该 catch 块。
//             // 避免把正常负数或小数误判为格式异常。
//             } catch (NumberFormatException e) {
//                 // 解析成绩失败时返回0，int 常量会扩宽转换为 double；保留原先的排序回退规则，而非修改原始成绩字符串。
//                 return 0;
//             // 右大括号结束 catch (NumberFormatException e) 的代码块。
//             // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//             }
//         // 右大括号结束 public double getScoreValue() 的代码块。
//         // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//         }
//     // 右大括号结束 static class Student 的代码块。
//     // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
//     }
// // 右大括号结束 public class StudentSort 的代码块。
// // 该块内声明的局部变量不再能在块外直接使用；缺少此括号会造成结构错误或编译失败。
// }
