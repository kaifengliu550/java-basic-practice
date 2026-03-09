/*
以下实例中定义了一个 RunoobTest 类，其中包含了一个成员变量 instanceVar 和一个静态变量 staticVar。

method() 方法中定义了一个参数变量 paramVar 和一个局部变量 localVar。在方法内部，我们将局部变量的值赋给成员变量，将参数变量的值赋给静态变量，然后打印出这些变量的值。
 */
public class RunoobTest {
    public int instanceVar;

    public static int staticVar;

    public void method(int paramVar) {
        int lacalVar = 10;

        instanceVar = lacalVar;
        staticVar = paramVar;

        System.out.println("成员" + instanceVar);
        System.out.println("静态" + staticVar);
        System.out.println("参数" + paramVar);
        System.out.println("局部" + lacalVar);
    }

    public static void main(String[] args) {
        RunoobTest r = new RunoobTest();//创建对象
        r.method(20);
    }
}
/*
1.创建对象怎没写:类名 对象 = new 类名（）
2.局部变量需要初始化
 */