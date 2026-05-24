// This import is needed to use a dynamic list for storing wishlist products.
import java.util.ArrayList;

// This class lets a customer save products they are interested in for later.
public class Wishlist {

    // This list stores all products the customer has added to the wishlist.
    private ArrayList<Products> items = new ArrayList<>();

    // This method adds a product to the wishlist if it is not already present.
    public void addToWishlist(Products product) {
        // This loop checks whether the product is already saved in the wishlist.
        for (Products p : items) {
            // This condition compares product IDs to detect duplicates.
            if (p.getId() == product.getId()) {
                System.out.println("Product already in wishlist!");
                return;
            }
        }
        // This line adds the product to the wishlist when no duplicate was found.
        items.add(product);
        System.out.println(product.getName() + " added to wishlist!");
    }

    // This method removes a product from the wishlist by matching its ID.
    public void removeFromWishlist(int productId) {
        // This line scans the list and deletes any product whose ID matches the given ID.
        boolean removed = items.removeIf(p -> p.getId() == productId);
        // This condition prints a confirmation or a not-found message depending on the result.
        if (removed) {
            System.out.println("Product removed from wishlist.");
        } else {
            System.out.println("Product not found in wishlist.");
        }
    }

    // This method prints all products currently saved in the wishlist.
    public void viewWishlist() {
        // This condition handles the case where the wishlist is empty.
        if (items.isEmpty()) {
            System.out.println("Wishlist is empty.");
            return;
        }
        System.out.println("\n--- Your Wishlist ---");
        // This loop prints the ID, name, and price of every product in the wishlist.
        for (Products p : items) {
            System.out.printf("#%d | %-20s | $%.2f%n", p.getId(), p.getName(), p.getPrice());
        }
    }

    // This method moves a wishlist product into the cart with a specified quantity.
    public void moveToCart(int productId, int qty, Cart cart) {
        // This loop searches the wishlist for the product that matches the given ID.
        for (Products p : items) {
            if (p.getId() == productId) {
                // This condition checks whether the requested quantity is available in stock.
                if (p.getQuantity() >= qty && qty > 0) {
                    // This line adds the product to the cart.
                    cart.addItem(p, qty);
                    // This line removes the product from the wishlist after moving it.
                    items.remove(p);
                    System.out.println(p.getName() + " moved to cart!");
                } else {
                    System.out.println("Requested quantity is not available in stock.");
                }
                return;
            }
        }
        // This line runs when no matching product ID was found in the wishlist.
        System.out.println("Product not found in wishlist.");
    }
}
