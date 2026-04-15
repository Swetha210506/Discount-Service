import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountServiceTest {

    DiscountService service = new DiscountService();

    @Test
    void testHighLoyaltyFestivalHighStock() {
        DiscountService.User user = new DiscountService.User(1200);
        DiscountService.Product product = new DiscountService.Product(150);

        int discount = service.calculateDiscount(user, product, "festival");

        assertEquals(35, discount);
    }

    @Test
    void testMediumLoyaltyOffSeasonLowStock() {
        DiscountService.User user = new DiscountService.User(600);
        DiscountService.Product product = new DiscountService.Product(5);

        int discount = service.calculateDiscount(user, product, "off-season");

        assertEquals(5, discount);
    }

    @Test
    void testNoDiscount() {
        DiscountService.User user = new DiscountService.User(100);
        DiscountService.Product product = new DiscountService.Product(5);

        int discount = service.calculateDiscount(user, product, "normal");

        assertEquals(0, discount);
    }

    @Test
    void testMaxLimit() {
        DiscountService.User user = new DiscountService.User(2000);
        DiscountService.Product product = new DiscountService.Product(500);

        int discount = service.calculateDiscount(user, product, "festival");

        assertTrue(discount <= 50);
    }
}