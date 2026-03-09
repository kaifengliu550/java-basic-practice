
public class Dog {
    public static String kind = "狗";


    int age;
    String name;

    public Dog(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public void Voice(){
        String info = String.format("我是一条%s, 姓名：%s，年龄：%d", kind, this.name, age);
        System.out.println(info);
    }
}
