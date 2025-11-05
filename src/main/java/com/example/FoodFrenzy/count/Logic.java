package com.example.FoodFrenzy.count;

public class Logic {

    /**
     * Calculates the total price for a product given its unit price and quantity.
     * Ensures non-negative input for both fields.
     *
     * @param price    The price of a single unit (should be >= 0)
     * @param quantity The quantity of units (should be >= 0)
     * @return The total price (price * quantity) or 0 if inputs are invalid
     */
    public static double countTotal(double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        return price * quantity;
    }
}
