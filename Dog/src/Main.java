public class Main{
    enum color{ red, blue, green}

    public static void main(String[] args){
        System.out.println("Hello World");
        Dog d = new Dog(10, "汪汪");
        Dog d1 = new Dog(20, "汪汪");
////        d.Voice();
//        d1.kind = "猫";
//        d1.Voice();
//        d.Voice();
        System.out.println(System.identityHashCode(d1.kind));
        System.out.println(System.identityHashCode(d.kind));
        String [] stringArray = new String[1];
        stringArray[0] = "Hello World";
        System.out.println(stringArray.toString());
    }

}