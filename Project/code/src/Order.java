// This import is required so order objects can be serialized to a file.
import java.io.Serializable;
// This import is required to store the date and time when the order is created.
import java.util.Date;

// This class represents a placed order containing the customer's cart and the order date.
public class Order implements Serializable {
    // This constant keeps serialized order objects compatible across runs.
    private static final long serialVersionUID = 1L;
    // This field stores the cart that was checked out.
    private Cart cart;
    // This field stores the date and time of the order.
    private Date date;
    // This field stores the username of the customer who placed the order.
    private String customerName;

    // This constructor creates an order using the cart and the customer name.
    public Order(Cart cart, String customerName) {
        // This line stores the checked-out cart in the order.
        this.cart = cart;
        // This line stores the customer's username in the order.
        this.customerName = customerName;
        // This line stores the current date and time as the order date.
        this.date = new Date();
    }

    // This getter returns the cart saved inside the order.
    public Cart getCart() {
        // This line returns the saved cart so other classes can use it.
        return cart;
    }

    // This method confirms the order immediately after checkout and shows its contents.
    public void confirmOrder() {
        // This line tells the user who placed the order.
        System.out.println("Customer: " + customerName);
        // This line tells the user when the order was placed.
        System.out.println("Order placed on " + date);
        // This line displays all items that were included in the order.
        cart.viewCart();
    }

    // This method displays saved order information when reading history from the file.
    public void displayOrder() {
        // This line prints the saved order date in a clearer history-style label.
        System.out.println("Order date: " + date);
        // This line prints the cart contents that belong to this saved order.
        cart.viewCart();
    }
}
