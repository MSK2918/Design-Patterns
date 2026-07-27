package creational.factory;

public class Ship implements TransportType{

    @Override
    public void deliver() {
        System.out.println("Sea Transport: Delivering by ship...");
    }
}
