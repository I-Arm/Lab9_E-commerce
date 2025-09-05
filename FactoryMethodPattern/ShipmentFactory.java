package FactoryMethodPattern;

public class ShipmentFactory {
    public Shipment createShipment(String type) throws IllegalAccessException {
        if ("STANDARD".equalsIgnoreCase(type)) {
            return new StandardShipment();
        }else if ("EXPRESS".equalsIgnoreCase(type)) {
            return new ExpressShipment();
        }
        throw new IllegalAccessException("Unknow Shipment"+type);
    }
}
