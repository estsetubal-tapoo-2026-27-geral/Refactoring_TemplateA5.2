package pt.unips.estsetubal.tapoo.refactoring.a52.exercise2;

public class Delivery {
    private String reference;
    private int expectedDays;
    private boolean express;

    public Delivery(String reference, int expectedDays, boolean express) {
        this.reference = reference;
        this.expectedDays = expectedDays;
        this.express = express;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public int getExpectedDays() {
        return expectedDays;
    }

    public void setExpectedDays(int expectedDays) {
        this.expectedDays = expectedDays;
    }

    public boolean isExpress() {
        return express;
    }

    public void setExpress(boolean express) {
        this.express = express;
    }
}
