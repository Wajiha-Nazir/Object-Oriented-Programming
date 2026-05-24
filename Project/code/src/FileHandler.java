// This wildcard import brings in Java file classes used for order and user storage.
import java.io.*;
// This wildcard import brings in utility classes used for dates and maps.
import java.util.*;

// This class handles all file operations related to storing and reading order history.
public class FileHandler {
    // This constant stores the file name used to save order data.
    private static final String ORDERS_FILE = "orders.txt";
    // This constant stores the file name used to save registered customer accounts.
    private static final String USERS_FILE = "users.txt";

    // This method registers a new user if the username is not already taken.
    public static boolean registerUser(String username, String password) {
        // This line loads the current saved users so we can check for duplicates.
        HashMap<String, String> users = loadUsers();

        // This condition stops signup when the username already exists.
        if (users.containsKey(username)) {
            // This line returns false to show registration failed.
            return false;
        }

        // This line stores the new username and password in the map.
        users.put(username, password);
        // This line saves the updated user map and returns whether saving succeeded.
        return saveUsers(users);
    }

    // This method saves one order object to the order history file.
    public static void saveOrder(Order order) {
        // This block opens the order file in append mode so new orders are added at the end.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ORDERS_FILE, true))) {
            // This line writes the order date header into the file.
            writer.write("Order Date: " + new Date());
            writer.newLine();

            // This loop writes each cart item as a separate line in the order file.
            for (CartItem item : order.getCart().getItems()) {
                // This line writes the product name, quantity, and price in comma-separated format.
                writer.write(item.getProduct().getName() + "," +
                        item.getQuantity() + "," +
                        item.getProduct().getPrice());
                writer.newLine();
            }

            // This line writes a separator so one saved order is visually separated from the next.
            writer.write("----");
            writer.newLine();
        } catch (IOException e) {
            // This line shows the file error message if saving fails.
            System.out.println("Error saving order: " + e.getMessage());
        }
    }

    // This method checks whether the given username and password match a saved account.
    public static boolean validateUser(String username, String password) {
        // This line loads all registered users from the file.
        HashMap<String, String> users = loadUsers();
        // This line returns true only when the username exists and the password matches.
        return password.equals(users.get(username));
    }

    // This method reads all saved orders from the file and displays them one by one.
    public static void viewOrderHistory() {
        // This line creates a file object for the stored orders file.
        File file = new File(ORDERS_FILE);

        // This condition stops the method when no orders have been saved yet.
        if (!file.exists()) {
            System.out.println("No orders found.");
            return;
        }

        // This block opens the order file for reading line by line.
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            // This variable stores each line as it is read from the file.
            String line;

            // This loop keeps reading until there are no more lines in the file.
            while ((line = reader.readLine()) != null) {
                // This condition prints a blank line between separate saved orders.
                if (line.equals("----")) {
                    System.out.println();
                } else {
                    // This line prints the saved order line to the console.
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            // This line shows the file error message if reading fails.
            System.out.println("Error reading orders: " + e.getMessage());
        }
    }

    // This helper method loads saved users from disk or returns an empty map if no file exists yet.
    private static HashMap<String, String> loadUsers() {
        // This line creates a map to store usernames and passwords from the file.
        HashMap<String, String> users = new HashMap<>();
        // This line creates a file object for the users file.
        File file = new File(USERS_FILE);

        // This condition returns an empty map when the users file does not exist yet.
        if (!file.exists()) {
            return users;
        }

        // This block opens the users file so it can be read line by line.
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            // This variable stores each line that is read from the file.
            String line;

            // This loop keeps reading user data until the file ends.
            while ((line = reader.readLine()) != null) {
                // This line splits the file line into username and password parts.
                String[] parts = line.split(",");

                // This condition only saves lines that contain exactly two values.
                if (parts.length == 2) {
                    // This line stores the username and password inside the map.
                    users.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            // This line shows the file error message if reading fails.
            System.out.println("Error reading users: " + e.getMessage());
        }

        // This line returns the map of loaded users.
        return users;
    }

    // This helper method writes the full user map to disk.
    private static boolean saveUsers(HashMap<String, String> users) {
        // This block opens the users file in write mode so it can be recreated from the map.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {
            // This loop writes every username and password pair to the file.
            for (String username : users.keySet()) {
                // This line writes one username and password in comma-separated format.
                writer.write(username + "," + users.get(username));
                writer.newLine();
            }

            // This line returns true to show that saving completed successfully.
            return true;
        } catch (IOException e) {
            // This line shows the file error message if saving fails.
            System.out.println("Error saving users: " + e.getMessage());
            // This line returns false to show that saving did not complete.
            return false;
        }
    }
}
