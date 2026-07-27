package creational.factory;

public class AirLogistic implements LogisticsFactory {
    @Override
    public TransportType createTransport() {
        return new AirPlane();
    }
}
