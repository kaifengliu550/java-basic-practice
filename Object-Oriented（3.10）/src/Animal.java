public class Animal {
    public String name;
    public int id;

    public Animal(String myName, int myid) {
        //初始化属性值
        name = myName;
        id = myid;
    }

    public void eat() {
        //吃东西方法的具体实现
        System.out.println(name+"正在吃");
    }

    public void sleep() {
        //睡觉方法的具体实现
        System.out.println(name+"正在睡觉");
    }

    public void introduction(){
        System.out.println("我叫"+name+",我的id是"+id);
    }

    public void life(){
        System.out.println("anmial life");
    }

    public static void show(Animal a){
        a.eat();
        //类型判断
        if(a instanceof Cat){
            Cat a1 = (Cat) a;
            a1.work();
        }else if(a instanceof Dog){
            Dog a2 = (Dog) a;
            a2.work();
        }

    }

    public static void main(String[] args){
        show(new Cat("狸花",2));
        show(new Dog("小黄",3));
    }

}
