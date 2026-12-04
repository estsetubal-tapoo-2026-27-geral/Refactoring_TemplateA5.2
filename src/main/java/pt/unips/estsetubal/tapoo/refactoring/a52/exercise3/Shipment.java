package pt.unips.estsetubal.tapoo.refactoring.a52.exercise3;

public class Shipment {
    private final Order order;

    public Shipment(Order order) {
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }
}
