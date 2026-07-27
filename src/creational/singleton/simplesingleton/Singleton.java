package creational.singleton.simplesingleton;

/**
 * Simple Singleton Pattern
 * Note : This pattern is not thread safe -> meaning if in multithreaded environment if two threads try to call getInstance at same time
 * it will then create 2 objects
 */
public class Singleton {
    private static Singleton instance = null;

    private String name;
    private int rollNo;

    // make this private so that other class should not create object of this class by new keyword
    private Singleton() {
        System.out.println("Student object created");
    }

    public static Singleton getInstance() {
        if (instance == null)
            instance = new Singleton();
        return instance;
    }
}


