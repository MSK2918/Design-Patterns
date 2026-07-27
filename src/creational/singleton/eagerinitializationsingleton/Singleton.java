package creational.singleton.eagerinitializationsingleton;

/**
 * Simple Singleton Pattern
 * Eager initialization (fast initialize)
 * pros : good for classes which has less expensive or ess memory consuming operations
 * cons :  if the object is created on loading the app, but the getInstance() method is never used, then memory, time all waste
 */
public class Singleton {
    private static final Singleton instance = new Singleton();

    private String name;
    private int rollNo;

    // make this private so that other class should not create object of this class by new keyword
    private Singleton() {
        System.out.println("Student object created");
    }

    public static Singleton getInstance() {
        return instance;
    }
}
