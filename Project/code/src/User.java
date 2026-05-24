// This import is required so user objects can be written to or read from files if needed.
import java.io.Serializable;

// This abstract class stores common data for all user types and supports serialization.
public abstract class User implements Serializable {
    // This field stores the username shared by all users.
    protected String username;
    // This field stores the password shared by all users.
    protected String password;

    // This constructor initializes the common user data whenever a subclass creates a user.
    public User(String username, String password) {
        // This line saves the provided username inside the current object.
        this.username = username;
        // This line saves the provided password inside the current object.
        this.password = password;
    }

    // This abstract method forces each specific user type to define how its details are displayed.
    public abstract void displayDetails();

    // This getter returns the password so other classes can read it if needed.
    public String getPassword() {
        // This line returns the current password.
        return password;
    }

    // This getter returns the username so other classes can read it safely.
    public String getUsername() {
        // This line returns the current username.
        return username;
    }
}
