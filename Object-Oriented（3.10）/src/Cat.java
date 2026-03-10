public class Cat extends Animal {
    public Cat (String myName, int myid) {
        super(myName,myid);
    }

    public void eat() {
        //吃东西方法的具体实现
        System.out.println(name+"吃鱼");
    }

    public void work(){
        System.out.println(name+"抓老鼠");
    }
}
