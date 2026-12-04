package pt.unips.estsetubal.tapoo.refactoring.a52.exercise1;

public class ShippingService {
    private String[] destination;

    public ShippingService(String street, String city, String postalCode) {
        destination = new String[] {street, city, postalCode};
    }

    public void changeDestination(String street, String city, String postalCode) {
        destination = new String[] {street, city, postalCode};
    }

    public String destinationLabel() {
        return "Destination: " + destination[0] + " | " + destination[1]
                + " | " + destination[2];
    }

    public String shipmentSummary() {
        return "Shipment to " + destination[0] + ", " + destination[1]
                + " (" + destination[2] + ")";
    }
}
