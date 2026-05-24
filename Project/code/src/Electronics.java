// This import allows electronics objects to be serialized when included in cart items and orders.
import java.io.Serializable;

// This class represents an electronic product, inherits basic product data, and provides tax behavior.
public class Electronics extends Products implements Taxable, Serializable {
    // This constant keeps the serialized class version stable.
    private static final long serialVersionUID = 1L;

    // This constructor creates an electronic product with its full details.
    public Electronics(int id, String name, double price, int quantity, String category) {
        // This line sends all shared product data to the parent class constructor.
        super(id, name, price, quantity, category);
    }

    // This annotation confirms that this method overrides the abstract showInfo method from Products.
    @Override
    // This method prints the basic details of the electronic product.
    public void showInfo() {
        // This line shows the product category, name, and price to the user.
        System.out.println("Electronics: " + name + " $" + price);
    }

    // This annotation confirms that this method implements the calculateTax method from Taxable.
    @Override
    // This method calculates 15% tax on the price of the product.
    public double calculateTax() {
        // This line multiplies the price by 0.15 to compute the tax amount.
        return price * 0.15;
    }
}
