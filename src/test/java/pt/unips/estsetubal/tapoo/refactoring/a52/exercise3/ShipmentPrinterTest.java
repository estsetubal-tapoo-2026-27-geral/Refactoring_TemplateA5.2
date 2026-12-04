package pt.unips.estsetubal.tapoo.refactoring.a52.exercise3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShipmentPrinterTest {
    private final ShipmentPrinter printer = new ShipmentPrinter();

    @Test
    void labelUsesTheCustomersDestinationCity() {
        Shipment shipment = shipmentTo("Setúbal");

        assertEquals("Destination: Setúbal", printer.destinationLabel(shipment));
    }

    @Test
    void anotherShipmentMayHaveADifferentCity() {
        Shipment shipment = shipmentTo("Lisboa");

        assertEquals("Destination: Lisboa", printer.destinationLabel(shipment));
    }

    private Shipment shipmentTo(String city) {
        Address address = new Address("Rua A", city, "2900-100");
        return new Shipment(new Order(new Customer("Ana", address)));
    }
}
