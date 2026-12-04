package pt.unips.estsetubal.tapoo.refactoring.a52.exercise2;

public class DeliveryService {
    public void postpone(Delivery delivery, int days) {
        delivery.setExpectedDays(delivery.getExpectedDays() + days);
    }

    public String describe(Delivery delivery) {
        return delivery.getReference() + " | " + delivery.getExpectedDays() + " days | "
                + (delivery.isExpress() ? "express" : "standard");
    }
}
