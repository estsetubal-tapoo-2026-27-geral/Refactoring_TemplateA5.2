package pt.unips.estsetubal.tapoo.refactoring.a52.exercise3;

public class ShipmentPrinter {
    public String destinationLabel(Shipment shipment) {
        return "Destination: " + shipment.getOrder().getCustomer().getAddress().getCity();
    }
}
