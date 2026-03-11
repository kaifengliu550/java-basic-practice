package JAVA;
import java.util.Scanner;

public class Modifier {

    //访问控制修饰符

    public static void main(String[] args){
        //default
        Default object1 = new Default();
        object1.display();

        //private属性的获取方法
        Private obj2 = new Private();
        //先set
        obj2.setX(1);
        //再get
        System.out.println("得到x是"+obj2.getX());
        //父类中的private方法不能被子类继承


        //protect的范围，同包随便用，不同包子类对象只能自己用
        Protectbase obj3 = new Protectbase();
        obj3.display();

        //static


    }
}
