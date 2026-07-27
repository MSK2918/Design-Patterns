package creational.singleton.enumsingleton;

public enum Singleton {
    INSTANCE;
    int i;

    public void show() {
        System.out.println(i);
    }
}

//class Client {
//
//    Singleton s1 = Singleton.INSTANCE;
//    s1.i = 5;
//    s1.show();
//
//    Singleton s2 = Singleton.INSTANCE;
//    s2.i = 6;
//        s2.show();
//
//        System.out.println(s1 == s2);
//}