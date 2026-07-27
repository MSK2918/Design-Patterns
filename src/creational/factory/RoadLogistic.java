package creational.factory;

// concrete class that will implement all methods of Logistics interface
public class RoadLogistic implements LogisticsFactory{

    @Override
    public TransportType createTransport() {
        return new Truck();
    }
}
