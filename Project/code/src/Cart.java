// This import is needed so the cart object can be saved inside an order file.
import java.io.Serializable;
// This import is needed to use a dynamic list for cart items.
import java.util.ArrayList;

// This class stores all items selected by the customer before checkout.
public class Cart implements Serializable {
    // This constant keeps the serialized cart format consistent.
    private static final long serialVersionUID = 1L;
    // This list stores all cart items currently added by the user.
    private ArrayList<CartItem> items = new ArrayList<>();

    // This method adds a new product with its quantity into the cart.
    public void addItem(Products product, int qty) {
        // This line creates a new CartItem object and adds it to the list.
        items.add(new CartItem(product, qty));
    }

    // This getter returns all items currently stored in the cart.
    public ArrayList<CartItem> getItems() {
        // This line returns the list of cart items for checkout and display.
        return items;
    }

    // This method removes cart items whose product name matches the given name.
    public void removeItem(String productName) {
        // This line scans the list and deletes matching items using a case-insensitive name comparison.
        items.removeIf(item -> item.getProduct().getName().equalsIgnoreCase(productName));
    }

    // This method prints every item in the cart and also shows the final total.
    public void viewCart() {
        // This variable keeps track of the sum of all item totals.
        double total = 0;

        // This loop goes through every item currently stored in the cart.
        for (CartItem item : items) {
            // This line prints the product name and quantity for one cart item.
            System.out.println(item.getProduct().getName() + " x" + item.getQuantity());
            // This line adds the current item's total cost into the overall cart total.
            total += item.getTotal();
        }

        // This line prints the final total amount after the loop finishes.
        System.out.println("Total: $" + total);
    }
}
