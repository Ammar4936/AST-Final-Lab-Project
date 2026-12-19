package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private static final Map<String, Double> CATALOGUE = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private final Map<String, Integer> items = new HashMap<>();

    private String discountCode = "";

    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Invalid item");
        }

        int currentQuantity = items.getOrDefault(item, 0);

        if (quantity > 10 - currentQuantity) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10"
            );
        }

        items.put(item, currentQuantity + quantity);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double getSubtotal() {

        double subtotal = 0.0;

        for (Map.Entry<String, Integer> entry : items.entrySet()) {

            String item = entry.getKey();
            int quantity = entry.getValue();

            subtotal += CATALOGUE.get(item) * quantity;
        }

        return subtotal;
    }

    public void applyDiscount(String code) {

        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    public double getDiscount() {

        double subtotal = getSubtotal();

        if ("SAVE10".equals(discountCode)) {
            return subtotal * 0.10;
        }

        if ("SAVE20".equals(discountCode) && subtotal >= 100.0) {
            return subtotal * 0.20;
        }

        return 0.0;
    }

    public double getDiscountedSubtotal() {
        return getSubtotal() - getDiscount();
    }

    public double getShipping() {

        if (items.isEmpty()) {
            return 0.0;
        }

        if (getDiscountedSubtotal() >= 50.0) {
            return 0.0;
        }

        return 5.0;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }

    public void clear() {
        items.clear();
        discountCode = "";
    }
}