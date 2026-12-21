import java.lang.reflect.Method;

public class ReflectionBasics {
    public static void main(String[] args) {
        Class<String> type = String.class;
        for (String name : new String[] { "length", "noSuchMethod" }) {
            try {
                Method method = type.getMethod(name);
                System.out.println(method.toGenericString());
                System.out.println(method.invoke("java"));
            } catch (NoSuchMethodException e) {
                System.out.println("NoSuchMethodException:  找不到公开无参 " + name);
            } catch (ReflectiveOperationException e) {
                System.out.println("ReflectiveOperationException: " + e);
            }
        }
    }
}

// ===== 详细注释教学版（整段仅供阅读，不参与编译） =====
// // ============================================================================
// // 文件名：ReflectionBasics.java
// // 本文件作用：零基础演示 Java 的“反射”（Reflection）机制。
// // 什么是反射？平时写代码是提前写死 "java".length()；而“反射”允许程序在运行期间，
// // 只凭一个字符串方法名（比如 "length"），动态去查询类里有没有这个方法并调用它！
// // ============================================================================
//
// // 导入 java.lang.reflect.Method 类。
// // reflect 意为“反射”，Method 意为“方法”；每一个 Method 对象就像一张“方法档案卡”，
// // 记录了某个类里某个方法的名字、参数、返回值，并且能通过它动态调用该方法。
// // 如果删除这行 import，下面声明 Method 变量时会编译报错。
// import java.lang.reflect.Method;
//
// // public 表示公开类；class 表示定义类；ReflectionBasics（反射基础）是类名，必须与文件名一致。
// // 左大括号 { 表示类定义开始。
// public class ReflectionBasics {
//     // 程序主入口 main 方法，JVM 从这里开始执行代码。
//     // 左大括号 { 表示 main 方法体开始。
//     public static void main(String[] args) {
//         // Class<String> 表示“String 类本身的蓝图/元数据对象”（大写的 Class 是专门描述“类”的类）。
//         // String.class 是 Java 的“类字面量”语法，用来直接拿到 String（字符串类）的“总档案室”，存入变量 type。
//         // 拿到 type 后，我们就可以像查字典一样，向它打听 String 类都有哪些公开方法。
//         Class<String> type = String.class;
//
//         // new String[] { "length", "noSuchMethod" } 创建一个包含 2 个字符串元素的临时数组：
//         // 第 1 个是 String 真实存在的方法名 "length"，第 2 个是故意编造的不存在的方法名 "noSuchMethod"。
//         // for (String name : 数组) 是“增强 for 循环”（for-each），依次把数组里的每个名字取出来放进变量 name，执行循环体。
//         // 左大括号 { 表示 for 循环体开始。
//         for (String name : new String[] { "length", "noSuchMethod" }) {
//             // try 代码块用来包住可能发生异常的反射操作（比如找不到方法、没有访问权限、方法内部报错等）。
//             // 左大括号 { 表示 try 代码块开始。
//             try {
//                 // type.getMethod(name) 向 String 类的档案室查询：有没有一个名为 name、且是 public（公开）、且不需要参数的方法？
//                 // 第 1 轮 name="length"：查询成功，返回代表 String.length() 的 Method 对象存入变量 method。
//                 // 第 2 轮 name="noSuchMethod"：查无此方法，立刻抛出 NoSuchMethodException，直接跳到下方对应的 catch 块！
//                 Method method = type.getMethod(name);
//
//                 // method.toGenericString() 把查到的方法完整签名转换成字符串（含修饰符、返回值、所属类、方法名和参数列表）。
//                 // 第 1 轮会打印：public int java.lang.String.length()
//                 System.out.println(method.toGenericString());
//
//                 // method.invoke("java")（invoke 意为“调用”）通过反射真正执行刚才查到的方法！
//                 // 括号里的 "java" 表示把这个方法作用在字符串对象 "java" 身上，效果等同于执行 "java".length()。
//                 // 字符串 "java" 有 4 个字母，invoke 返回结果 4（包装为 Integer 对象），随后由 println 打印出 4。
//                 // 初学者常见错误：调用实例方法时往 invoke 里传了 null，会立刻触发 NullPointerException。
//                 System.out.println(method.invoke("java"));
//
//             // } 结束 try 块；catch (NoSuchMethodException e) 专门捕获“找不到这个方法”的异常。
//             // 关键语法规则：NoSuchMethodException 是下面 ReflectiveOperationException 的“子类（更具体）”，
//             // 必须写在父类 catch 的前面！如果颠倒顺序，子类 catch 永远执行不到，Java 编译器会直接报错。
//             // 左大括号 { 表示该异常处理块开始。
//             } catch (NoSuchMethodException e) {
//                 // 打印友好的中文提示，告诉用户：在 String 类里找不到公开无参的方法 noSuchMethod。
//                 // （保留原字符串格式，确保与纯净版输出完全一致。）
//                 System.out.println("NoSuchMethodException:  找不到公开无参 " + name);
//
//             // } 结束上一个 catch；catch (ReflectiveOperationException e) 是反射异常的“总父类”兜底分支，
//             // 用于捕获其他反射错误（例如 IllegalAccessException 无权访问、InvocationTargetException 目标方法内部报错）。
//             // 左大括号 { 表示兜底异常处理块开始。
//             } catch (ReflectiveOperationException e) {
//                 // 打印异常类型和详细信息，方便排查其他反射问题。
//                 System.out.println("ReflectiveOperationException: " + e);
//
//             // 右大括号 } 表示最后一个 catch 块结束，也标志着整个 try-catch 结构结束。
//             }
//
//         // 右大括号 } 表示 for 循环体结束，如果有下一个方法名就继续循环，否则退出循环。
//         }
//
//     // 右大括号 } 表示 main 方法执行结束，程序退出。
//     }
//
// // 最外层右大括号 } 表示 ReflectionBasics 类的定义全部结束。
// }
