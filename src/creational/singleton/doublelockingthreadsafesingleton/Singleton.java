package creational.singleton.doublelockingthreadsafesingleton;

/**
 * Simple Singleton Pattern
 * It is thread safe by locking
 */
public class Singleton {
    private static volatile Singleton instance ;


    private String name;
    private int rollNo;

    // make this private so that other class should not create object of this class by new keyword
    private Singleton() {
        System.out.println("Student object created");
    }

    // Double check locking, if two threads call this method at same time, both will bypass first if check, but second
    // if check will add locking
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

