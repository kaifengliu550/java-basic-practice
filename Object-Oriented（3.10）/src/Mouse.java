final public class Mouse extends Animal{
    public Mouse(String myName, int myid) {
        super(myName, myid);
    }

    public void life(){
        System.out.println("dog life");
    }

    public String life(String S){
        System.out.println("don life"+S);
        return "S1";
    }


    void lifetest() {
        this.life();   // this 调用自己的方法
        super.life();  // super 调用父类方法
    }


}

