public class DiscountService {

    // Method to calculate discount
    public int calculateDiscount(User user, Product product, String season) {
        int discount = 0;

        // 1. User behavior
        if (user.loyaltyPoints > 1000) {
            discount += 10;
        } else if (user.loyaltyPoints > 500) {
            discount += 5;
        }

        // 2. Seasonal discount
        if ("festival".equalsIgnoreCase(season)) {
            discount += 15;
        } else if ("off-season".equalsIgnoreCase(season)) {
            discount += 5;
        }

        // 3. Inventory-based discount
        if (product.stock > 100) {
            discount += 10;
        } else if (product.stock < 10) {
            discount -= 5;
        }

        // Limit discount between 0 and 50
        return Math.max(0, Math.min(discount, 50));
    }

    // Inner class for User
    public static class User {
        int loyaltyPoints;

        public User(int loyaltyPoints) {
            this.loyaltyPoints = loyaltyPoints;
        }
    }

    // Inner class for Product
    public static class Product {
        int stock;

        public Product(int stock) {
            this.stock = stock;
        }
    }
}