public interface Rule {
    boolean test(int x);
}

// ===== 中文教学版（以下每行均已注释，不参与编译） =====
// // public interface 声明名为 Rule 的公开接口，文件名需为 Rule.java；接口规定行为而非创建具体对象，单独编译不需要 main。
// public interface Rule {
//     // boolean test(int x) 声明接收一个 int、返回 true 或 false 的抽象方法，接口方法默认 public abstract；只有一个抽象方法，所以可用 Lambda 实现。
//     boolean test(int x);
// // 右大括号结束上方 Rule 接口 的代码块。
// // 该范围内声明的局部变量通常不能在范围外使用；不要漏写或多写括号。
// }
