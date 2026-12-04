package pt.unips.estsetubal.tapoo.refactoring.a52.exercise3;

public class Order {
    private final Customer customer;

    public Order(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }
}
