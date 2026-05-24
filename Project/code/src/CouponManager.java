// This import is needed to store coupon codes and their discount percentages in a map.
import java.util.HashMap;

// This class manages discount coupons that customers can apply at checkout.
public class CouponManager {

    // This map stores all valid coupon codes paired with their discount percentages.
    private static final HashMap<String, Double> coupons = new HashMap<>();

    // This static block runs once when the class loads and registers all available coupons.
    static {
        // This line registers a coupon that gives 10% off the total.
        coupons.put("SAVE10", 10.0);
        // This line registers a coupon that gives 20% off the total.
        coupons.put("SAVE20", 20.0);
        // This line registers a coupon that gives 15% off the total.
        coupons.put("WELCOME15", 15.0);
    }

    // This method prints all available coupon codes along with their discount amounts.
    public static void listCoupons() {
        System.out.println("\n--- Available Coupons ---");
        // This loop prints each coupon code and its corresponding discount percentage.
        for (String code : coupons.keySet()) {
            System.out.println(code + " → " + coupons.get(code) + "% off");
        }
    }

    // This method calculates the discounted price when a valid coupon code is entered.
    public static double applyDiscount(double subtotal, String code) {
        // This condition checks whether the entered code exists in the coupon map.
        if (coupons.containsKey(code.toUpperCase())) {
            // This line retrieves the discount percentage for the matching coupon.
            double discountPercent = coupons.get(code.toUpperCase());
            // This line computes the actual dollar amount being deducted.
            double discountAmount = subtotal * (discountPercent / 100);
            // This line calculates the final price after removing the discount.
            double finalTotal = subtotal - discountAmount;
            System.out.printf("Coupon applied! You saved $%.2f (%.0f%% off).%n",
                    discountAmount, discountPercent);
            return finalTotal;
        } else {
            // This line tells the customer the entered code was not valid.
            System.out.println("Invalid coupon code. No discount applied.");
            // This line returns the original subtotal unchanged when the coupon is invalid.
            return subtotal;
        }
    }
}
