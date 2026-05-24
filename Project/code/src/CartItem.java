// This import is required so cart items can be stored inside serialized carts and orders.
import java.io.Serializable;

// This class represents one line item in the shopping cart.
public class CartItem implements Serializable {
    // This constant keeps serialization compatible across saves and loads.
    private static final long serialVersionUID = 1L;
    // This field stores the product that the customer added.
    private Products product;
    // This field stores how many units of that product were added.
    private int quantity;

    // This constructor creates a cart item using a selected product and quantity.
    public CartItem(Products product, int quantity) {
        // This line stores the chosen product in the cart item.
        this.product = product;
        // This line stores the chosen quantity in the cart item.
        this.quantity = quantity;
    }

    // This getter returns the product stored in this cart item.
    public Products getProduct() {
        // This line returns the saved product reference.
        return product;
    }

    // This getter returns the quantity stored in this cart item.
    public int getQuantity() {
        // This line returns how many units were added to the cart.
        return quantity;
    }

    // This method calculates the total price for this cart item.
    public double getTotal() {
        // This line multiplies the product price by quantity to get the line total.
        return product.getPrice() * quantity;
    }
}
