package creational.factory;

public class SeaLogistic implements LogisticsFactory{

    @Override
    public TransportType createTransport() {
        return new Ship();
    }
}
