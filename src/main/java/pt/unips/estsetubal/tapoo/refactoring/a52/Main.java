package pt.unips.estsetubal.tapoo.refactoring.a52;

import pt.unips.estsetubal.tapoo.refactoring.a52.exercise1.ShippingService;
import pt.unips.estsetubal.tapoo.refactoring.a52.exercise2.Delivery;
import pt.unips.estsetubal.tapoo.refactoring.a52.exercise2.DeliveryService;
import pt.unips.estsetubal.tapoo.refactoring.a52.exercise3.Address;
import pt.unips.estsetubal.tapoo.refactoring.a52.exercise3.Customer;
import pt.unips.estsetubal.tapoo.refactoring.a52.exercise3.Order;
import pt.unips.estsetubal.tapoo.refactoring.a52.exercise3.Shipment;
import pt.unips.estsetubal.tapoo.refactoring.a52.exercise3.ShipmentPrinter;

public class Main {
    public static void main(String[] args) {
        System.out.println("Exercise 1 - destination");
        ShippingService shipping = new ShippingService("Rua A", "Setúbal", "2900-100");
        System.out.println(shipping.destinationLabel());
        System.out.println(shipping.shipmentSummary());
        shipping.changeDestination("Av. da República", "Lisboa", "1000-001");
        System.out.println(shipping.destinationLabel());

        System.out.println("Exercise 2 - delivery");
        Delivery delivery = new Delivery("D-17", 2, false);
        DeliveryService deliveries = new DeliveryService();
        System.out.println(deliveries.describe(delivery));
        deliveries.postpone(delivery, 2);
        System.out.println(deliveries.describe(delivery));

        System.out.println("Exercise 3 - shipment");
        Address address = new Address("Rua A", "Setúbal", "2900-100");
        Shipment shipment = new Shipment(new Order(new Customer("Ana", address)));
        System.out.println(new ShipmentPrinter().destinationLabel(shipment));
    }
}
