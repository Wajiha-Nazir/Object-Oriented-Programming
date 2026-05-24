// This class represents a customer and reuses the shared behavior from the User class.
public class Customer extends User {
    // This constructor creates a customer by passing the username and password to the parent User class.
    public Customer(String username, String password) {
        // This line calls the superclass constructor so the inherited fields are initialized properly.
        super(username, password);
    }

    // This annotation shows that this method is replacing the abstract method from the User class.
    @Override
    // This method defines how customer details should be shown on the screen.
    public void displayDetails() {
        // This line prints the customer label and username for display purposes.
        System.out.println("Customer: " + username);
    }
}
