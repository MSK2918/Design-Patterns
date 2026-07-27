package creational.factory;


public class Client {
    private static LogisticsFactory logisticsFactory;
    // deliveryType -> road, sea
    public static void doDelivery(int type) {
       if (type == 1) {
           logisticsFactory = new RoadLogistic();
           TransportType transportType = logisticsFactory.createTransport();
           transportType.deliver();
       }
       else if (type == 2)  {
           logisticsFactory = new SeaLogistic();
           TransportType transportType = logisticsFactory.createTransport();
           transportType.deliver();
       } else {
           logisticsFactory = new AirLogistic();
           TransportType transportType = logisticsFactory.createTransport();
           transportType.deliver();
       }
    }
}
