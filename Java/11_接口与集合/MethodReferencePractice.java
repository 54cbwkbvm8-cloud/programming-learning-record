import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class MethodReferencePractice {
    public static void main(String[] args) {
        Function<String, Integer> a = Integer::parseInt;
        Function<String, Integer> aLambda = s -> Integer.parseInt(s);
        Function<String, Integer> b = Integer::valueOf;
        Function<String, Integer> bLambda = s -> Integer.valueOf(s);
        Consumer<String> show = System.out::println;
        Consumer<String> showLambda = s -> System.out.println(s);
        Supplier<ArrayList<String>> c = ArrayList::new;
        Supplier<ArrayList<String>> cLambda = () -> new ArrayList<>();
        showLambda.accept("静态引用：" + a.apply("42") + " / " + aLambda.apply("42"));
        showLambda.accept("静态引用 valueOf：" + b.apply("42") + " / " + bLambda.apply("42"));
        ArrayList<String> first = c.get();
        ArrayList<String> second = c.get();
        first.add("A");
        show.accept("构造器不同对象：" + (first != second));
        show.accept("独立列表：" + first + " / " + second);
        show.accept("Lambda新列表：" + (cLambda.get() != cLambda.get()));
        Student student = new Student("S01", "Ada", 90);
        ToIntFunction<Student> scoreRef = Student::getScore;
        ToIntFunction<Student> scoreLambda = s -> s.getScore();
        Function<Student, String> idRef = Student::getId;
        Function<Student, String> idLambda = s -> s.getId();
        Function<Student, String> nameRef = Student::getName;
        Function<Student, String> nameLambda = s -> s.getName();
        show.accept("分数：" + scoreRef.applyAsInt(student) + " / " + scoreLambda.applyAsInt(student));
        show.accept("学号：" + idRef.apply(student) + " / " + idLambda.apply(student));
        show.accept("姓名：" + nameRef.apply(student) + " / " + nameLambda.apply(student));
    }
}

class Student {
    private final String id;
    private final String name;
    private final int score;

    public Student(String id, String name, int score) {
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

    public int getScore() {
        return score;
    }
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // import 导入标准库中的 ArrayList：可动态增长的有序列表实现，支持 add 等操作。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.ArrayList;
// // import 导入标准库中的 Consumer：接收一个参数而不返回值的函数式接口，通过 accept 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Consumer;
// // import 导入标准库中的 Function：接收一个输入并返回一个结果的函数式接口，通过 apply 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Function;
// // import 导入标准库中的 Supplier：不接收参数而返回一个值的函数式接口，通过 get 调用。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.Supplier;
// // import 导入标准库中的 ToIntFunction：接收对象并返回基本 int 的接口，使用 applyAsInt 避免装箱。
// // 点号分隔包名与类型名，分号结束导入语句，导入后可使用简短类名。
// import java.util.function.ToIntFunction;
//
// // public class 声明公开类 MethodReferencePractice，是本文件的程序主体；Java 要求文件名与公开类名一致。
// // 左大括号开始类的成员定义。
// public class MethodReferencePractice {
//     // main 是 JVM 的程序入口；public 允许 JVM 调用，static 无须创建实例，void 表示不返回值，String[] args 保存命令行参数。
//     // 左大括号开始方法体。
//     public static void main(String[] args) {
//         // Function<String,Integer> 的输入是字符串、输出为 Integer；Integer::parseInt 引用静态方法，返回的 int 自动装箱为 Integer。
//         Function<String, Integer> a = Integer::parseInt;
//         // 等价 Lambda 写法 s -> Integer.parseInt(s)，s 是传入的字符串；与上一行的静态引用比较。
//         Function<String, Integer> aLambda = s -> Integer.parseInt(s);
//         // Integer::valueOf 同样是静态方法引用，直接返回 Integer；不是未绑定实例方法引用，因为不需要 Integer 对象接收调用。
//         Function<String, Integer> b = Integer::valueOf;
//         // 使用 Lambda 调用同一个 valueOf，展示 :: 语法是直接调用方法的简写，而不是立即执行方法。
//         Function<String, Integer> bLambda = s -> Integer.valueOf(s);
//         // System.out 是已存在的 PrintStream 对象；System.out::println 绑定该对象上的实例方法，符合 Consumer<String> 的 void accept 形式。
//         Consumer<String> show = System.out::println;
//         // Lambda 版本接收 s 然后执行 println，行为与绑定引用一致。
//         Consumer<String> showLambda = s -> System.out.println(s);
//         // Supplier<ArrayList<String>> 不需要参数，ArrayList::new 引用无参构造器；每次 get 都创建新的列表实例。
//         Supplier<ArrayList<String>> c = ArrayList::new;
//         // 等价 Lambda 使用 () 表示没有参数，new ArrayList<>() 创建新对象，泛型由目标类型推断。
//         Supplier<ArrayList<String>> cLambda = () -> new ArrayList<>();
//         // 两种 Function 的 apply 都传入字符串 42；把返回值和分隔符拼成文本，由 showLambda 输出，验证静态引用与 Lambda 等价。
//         showLambda.accept("静态引用：" + a.apply("42") + " / " + aLambda.apply("42"));
//         // 同样比较 valueOf 的两种写法，输出标签明确为静态引用；避免把静态方法误学为未绑定引用。
//         showLambda.accept("静态引用 valueOf：" + b.apply("42") + " / " + bLambda.apply("42"));
//         // 调用 c.get 才实际执行构造器，first 保存新 ArrayList 的引用。
//         ArrayList<String> first = c.get();
//         // 第二次调用 c.get 得到另一个新列表 second；两次返回的对象独立，而不是共享缓存列表。
//         ArrayList<String> second = c.get();
//         // 将字符串 A 追加到 first；second 应保持空列表，验证对象独立性。
//         first.add("A");
//         // 引用比较 != 判断两个引用是否指向不同对象，预期 true；若用 == 则是判断同一对象，与输出文字相反。
//         show.accept("构造器不同对象：" + (first != second));
//         // 将 first 与 second 转换为字符串展示，分别应是 [A] 与 []。
//         show.accept("独立列表：" + first + " / " + second);
//         // 连续两次调用 cLambda.get，再用 != 比较对象身份，验证 Lambda 构造同样生成两个独立对象。
//         show.accept("Lambda新列表：" + (cLambda.get() != cLambda.get()));
//         // new Student 调用三参数构造器创建学号 S01、姓名 Ada、成绩 90 的对象；student 保存引用。
//         Student student = new Student("S01", "Ada", 90);
//         // ToIntFunction<Student> 接收 Student 并返回原始 int；Student::getScore 是未绑定实例方法引用，相当于让传入对象调用自身方法。
//         ToIntFunction<Student> scoreRef = Student::getScore;
//         // Lambda s -> s.getScore 与上一行等价，s 是以后才提供的 Student 引用。
//         ToIntFunction<Student> scoreLambda = s -> s.getScore();
//         // Function<Student,String> 接收学生对象、返回学号；Student::getId 未绑定接收者，apply 时提供它。
//         Function<Student, String> idRef = Student::getId;
//         // 显式 Lambda 通过 s.getId() 获取同一个字段，便于比较引用语法。
//         Function<Student, String> idLambda = s -> s.getId();
//         // Student::getName 将任意传入的 Student 对象映射到其姓名字符串。
//         Function<Student, String> nameRef = Student::getName;
//         // 姓名获取的 Lambda 版本，与 nameRef 功能一致。
//         Function<Student, String> nameLambda = s -> s.getName();
//         // applyAsInt 是 ToIntFunction 的调用方法；分别执行方法引用与 Lambda 获取成绩，拼接后输出 90 / 90。
//         show.accept("分数：" + scoreRef.applyAsInt(student) + " / " + scoreLambda.applyAsInt(student));
//         // 对两个学号 Function 调用 apply(student)，输出相同的 S01 以验证行为一致。
//         show.accept("学号：" + idRef.apply(student) + " / " + idLambda.apply(student));
//         // 对两个姓名 Function 调用 apply(student)，输出相同的 Ada。
//         show.accept("姓名：" + nameRef.apply(student) + " / " + nameLambda.apply(student));
//     // 右大括号结束上方 方法 main 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 MethodReferencePractice 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
//
// // 声明包级可见的 Student 类，不是 public，所以允许与 public 主类同处一个文件；作为方法引用演示的数据模型。
// class Student {
//     // private 限制外部直接访问，final 禁止初始化后重新赋值；String id 保存学号。
//     private final String id;
//     // 声明不可重新赋值的姓名字符串字段 name，构造时初始化。
//     private final String name;
//     // 声明 private final int 成绩字段，使用整数保存分数；没有 setter，演示对象的字段固定。
//     private final int score;
//
//     // 构造器名称与类名相同，没有返回类型；接收 id、name、score 三个参数，用于 new Student 时初始化对象。
//     public Student(String id, String name, int score) {
//         // this.id 是当前对象的字段，右侧 id 是构造器参数；用 this 区分同名变量，避免把参数赋给自身。
//         this.id = id;
//         // 将传入 name 保存为当前对象的姓名字段，确保 getter 可以取回它。
//         this.name = name;
//         // 将传入整数 score 保存到当前 Student 的成绩字段。
//         this.score = score;
//     // 右大括号结束上方 方法 Student 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 公开 getter 返回 String 型学号，不需要额外参数；可被 Function 方法引用调用。
//     public String getId() {
//         // return 将字段 id 的值交给调用者，不是打印到终端。
//         return id;
//     // 右大括号结束上方 方法 getId 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 公开 getter 返回姓名字符串；方法引用的目标必须与函数式接口签名兼容。
//     public String getName() {
//         // 返回当前对象保存的 name，不创建新对象也不修改数据。
//         return name;
//     // 右大括号结束上方 方法 getName 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
//
//     // 公开 getter 返回 int 成绩；对应 ToIntFunction 的原始整数返回类型。
//     public int getScore() {
//         // 将 score 字段的整数值返回给调用者。
//         return score;
//     // 右大括号结束上方 方法 getScore 的代码块。
//     // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
//     }
// // 右大括号结束上方 类 Student 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
