package creational.factory;

// Actual Transport medium that will define from which medium to deliver (Road , Sea)
public interface TransportType {
    // transportType -> truck, ship
    void deliver();
}
