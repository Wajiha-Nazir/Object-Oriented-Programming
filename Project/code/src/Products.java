// This import is needed so product objects can be serialized inside carts and orders.
import java.io.Serializable;

// This abstract class stores the common properties and behavior of all products.
public abstract class Products implements Serializable {
    // This constant helps Java verify compatibility when serialized objects are loaded back.
    private static final long serialVersionUID = 1L;
    // This field stores the product ID.
    protected int id;
    // This field stores the product name.
    protected String name;
    // This field stores the product price.
    protected double price;
    // This field stores the product quantity.
    protected int quantity;
    // This field stores the product category.
    protected String category;

    // This constructor sets the shared product information for subclasses.
    public Products(int id, String name, double price, int quantity, String category) {
        // This line stores the passed product ID in the current object.
        this.id = id;
        // This line stores the passed product name in the current object.
        this.name = name;
        // This line stores the passed product price in the current object.
        this.price = price;
        // This line stores the passed product quantity in the current object.
        this.quantity = quantity;
        // This line stores the passed product category in the current object.
        this.category = category;
    }

    // This constructor stores a product using only name and price.
    public Products(String name, double price) {
        // This line stores the passed product name in the current object.
        this.name = name;
        // This line stores the passed product price in the current object.
        this.price = price;
    }

    // This getter returns the product category when other classes need it.
    public String getCategory() {
        // This line returns the current product category.
        return category;
    }

    // This getter returns the product ID when other classes need it.
    public int getId() {
        // This line returns the current product ID.
        return id;
    }

    // This getter returns the product name when other classes need it.
    public String getName() {
        // This line returns the current product name.
        return name;
    }

    // This getter returns the product price when other classes need it.
    public double getPrice() {
        // This line returns the current product price.
        return price;
    }

    // This getter returns the product quantity when other classes need it.
    public int getQuantity() {
        // This line returns the current product quantity.
        return quantity;
    }

    // This setter updates the product name.
    public void setName(String name) {
        // This line stores the new product name.
        this.name = name;
    }

    // This setter updates the product price.
    public void setPrice(double price) {
        // This line stores the new product price.
        this.price = price;
    }

    // This setter updates the product quantity.
    public void setQuantity(int quantity) {
        // This line stores the new product quantity.
        this.quantity = quantity;
    }

    // This abstract method forces each product type to define how it displays its own information.
    public abstract void showInfo();
}
