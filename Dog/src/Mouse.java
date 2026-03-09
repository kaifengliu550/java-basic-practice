public class Mouse extends Animal{


    public Mouse(String myname, Integer myid) {
        super(myname, myid);
    }

    public void oneday(){
        super.eat();
        super.sleep();
    }

    public static void main(String[] args) {
        Mouse p = new Mouse("qq",11);
        p.oneday();
    }


}
