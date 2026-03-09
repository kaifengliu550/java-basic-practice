public class Penguin extends Animal{


    public Penguin(String myname, Integer myid) {
        super(myname, myid);
    }

    public static void main(String[] args) {
        Penguin p = new Penguin("qq",11);
        p.eat();
        p.sleep();
        p.introduction();
    }

}
