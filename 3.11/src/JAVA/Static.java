package JAVA;

public class Static {
    private static int num = 0;
    //静态方法只可以用静态变量
    public static int getnum(){
        return num;

    }

    private static void addnum(){
        num++;
    }

    Static(){
        Static.addnum();
    }

    public static void main(String[] args){
        for(int i= 0;i<100;i++){
            new Static();//调用构造函数

        }
        System.out.println("num是"+getnum());
    }
}
