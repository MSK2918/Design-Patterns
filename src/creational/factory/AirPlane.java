package creational.factory;

public class AirPlane implements TransportType {
    @Override
    public void deliver() {
        System.out.println("Air Transport: Delivering by Airplane...");
    }
}
