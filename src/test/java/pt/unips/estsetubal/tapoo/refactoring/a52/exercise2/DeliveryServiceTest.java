package pt.unips.estsetubal.tapoo.refactoring.a52.exercise2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeliveryServiceTest {
    private final DeliveryService service = new DeliveryService();

    @Test
    void standardDeliveryKeepsDescriptionAfterPostponement() {
        Delivery delivery = new Delivery("D-17", 2, false);

        assertEquals("D-17 | 2 days | standard", service.describe(delivery));
        service.postpone(delivery, 2);
        assertEquals(4, delivery.getExpectedDays());
        assertEquals("D-17 | 4 days | standard", service.describe(delivery));
    }

    @Test
    void expressDeliveryKeepsItsTypeAfterMultiplePostponements() {
        Delivery delivery = new Delivery("D-18", 2, true);

        assertEquals("D-18 | 2 days | express", service.describe(delivery));
        service.postpone(delivery, 1);
        service.postpone(delivery, 2);
        assertEquals(5, delivery.getExpectedDays());
        assertEquals("D-18 | 5 days | express", service.describe(delivery));
    }

    @Test
    void descriptionReflectsChangesToPublicDeliveryState() {
        Delivery delivery = new Delivery("D-17", 2, false);
        delivery.setReference("D-19");
        delivery.setExpress(true);

        assertEquals("D-19 | 2 days | express", service.describe(delivery));
    }
}
