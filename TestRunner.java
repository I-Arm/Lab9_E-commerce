import datamodels.*;
import java.util.List;
import DecoratorPattern.*;
import FactoryMethodPattern.*;
import ObserverPattern.*;
import StategyPattern.*;
public class TestRunner {
    public static void main(String[] args) {
        System.out.println("---- E-commerce System Simulation ----");

       //1. step---
        Product PC = new Product("P001", "PC", 100000.0);
        Product PS5 = new Product("P002", "PS5", 35000.0);
        Order myOrder = new Order("ORD-001", List.of(PC,PS5), "Customer@example.com");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory ShipmentFactory = new ShipmentFactory();

        OrderProcessor orderProcessor = new OrderProcessor();
        InventoryService inventory = new InventoryService();
        EmailService emailer = new EmailService();
        orderProcessor.register(inventory);
        orderProcessor.register(emailer);
        
        System.out.println("\n--- 2. Testing Strategy Pattern (Discounts) ---");
        double originalPrice = myOrder.getTotalPrice();
        System.out.println("Original Price : " + originalPrice);

        DiscountStrategy tenPercentOff = new PercentageDiscount(10);
        double priceAfterPercentage = calculator.calculatorFinalPrice(myOrder, tenPercentOff);
        System.out.println("Price with 10% discount" + priceAfterPercentage);

        DiscountStrategy fiveHunderdOff = new FixedDiscount(500);
        double priceAfterFixed = calculator.calculatorFinalPrice(myOrder, fiveHunderdOff);
        System.out.println("Price with 500 discount" + priceAfterFixed);

        System.out.println("\n--- 3. Testing Factory and Decorator Patterns(Shipment) ---");
        Shipment standardShipment = shipmentFactory.CreateShipment("STANDARD");
        System.out.println("Base Shipment: " + standardShipment.getInfo() + ", cost: " + standardShipment.getCost());

        Shipment giftwarrped = new GiftWrapDecorator(standardShipment);
        System.out.println("Decoration: " + giftwarrped.getInfo() + ", cost: "+giftwarrped.getCost());

        Shipment fullyLoaded = new InsuranceDecorator(standardShipment, myOrder);
        System.out.println("Fully Decoration: "+ fullyLoaded.getInfo() + ", cost: " +fullyLoaded.getCost());

        System.out.println("\n--- Printing Final Summary ---");
        double finalPrice = priceAfterPercentage;
        double total = finalPrice+fullyLoaded.getCost();
        System.out.println("Final price after discount: "+finalPrice);
        System.out.println("Final shipment cost: "+fullyLoaded.getCost());
        System.out.println("TOTAL TO PAY: "+total);

        orderProcessor.processOrder(myOrder);
    }
}
