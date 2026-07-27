package creational.factory;

public class Truck implements TransportType{

    @Override
    public void deliver() {
        System.out.println("Road Transport: Delivering by truck...");
    }
}
