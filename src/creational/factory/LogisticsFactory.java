package creational.factory;

// Factory that will create different types of transports (RoadTransport, SeaTransport)
public interface LogisticsFactory {

    TransportType createTransport();
}
