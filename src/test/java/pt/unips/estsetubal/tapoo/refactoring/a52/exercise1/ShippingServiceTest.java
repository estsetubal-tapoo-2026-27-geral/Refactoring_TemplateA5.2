package pt.unips.estsetubal.tapoo.refactoring.a52.exercise1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShippingServiceTest {
    @Test
    void initialDestinationProducesTheExpectedTexts() {
        ShippingService shipping = new ShippingService("Rua A", "Setúbal", "2900-100");

        assertEquals("Destination: Rua A | Setúbal | 2900-100", shipping.destinationLabel());
        assertEquals("Shipment to Rua A, Setúbal (2900-100)", shipping.shipmentSummary());
    }

    @Test
    void changingDestinationUpdatesBothTexts() {
        ShippingService shipping = new ShippingService("Rua A", "Setúbal", "2900-100");
        shipping.changeDestination("Av. da República", "Lisboa", "1000-001");

        assertEquals("Destination: Av. da República | Lisboa | 1000-001",
                shipping.destinationLabel());
        assertEquals("Shipment to Av. da República, Lisboa (1000-001)",
                shipping.shipmentSummary());
    }

    @Test
    void secondChangeReplacesAllPartsOfDestination() {
        ShippingService shipping = new ShippingService("Rua A", "Setúbal", "2900-100");
        shipping.changeDestination("Av. da República", "Lisboa", "1000-001");
        shipping.changeDestination("Rua do Porto", "Porto", "4000-123");

        assertEquals("Destination: Rua do Porto | Porto | 4000-123",
                shipping.destinationLabel());
    }
}
