public class Animal {
    public String name;
    public Integer id;
    public Animal(String myname,Integer myid){
        name = myname;
        id = myid;
    }
    public void eat(){
        System.out.println(name + "正在吃");
    }

    public void sleep() {
        System.out.println(name + "正在睡");
    }
    public void introduction() {
        System.out.println("我是" + id + "号" + name + ".");
    }
}
