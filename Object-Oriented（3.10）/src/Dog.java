public class Dog extends Animal {
    public Dog (String myName, int myid) {
        super(myName,myid);
    }

    public void eat() {
        //吃东西方法的具体实现
        System.out.println(name+"吃骨头");
    }

    public void work(){
        System.out.println(name+"看家");
    }
}
