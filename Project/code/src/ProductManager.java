// This wildcard import brings in Java file classes used for product storage.
import java.io.*;
// This wildcard import brings in collection classes used for product lists.
import java.util.*;

// This class manages product loading, saving, updating, stock validation, and sorting.
public class ProductManager {
    // This constant stores the name of the file that contains products.
    private static final String FILE = "products.txt";

    // This method adds a new product to the saved product list.
    public static void addProduct(Products newP) {
        ArrayList<Products> list = loadProducts();
        list.add(newP);
        saveProducts(list);
    }

    // This method loads all saved products from the file.
    public static ArrayList<Products> loadProducts() {
        ArrayList<Products> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                int id = Integer.parseInt(p[0]);
                String name = p[1];
                double price = Double.parseDouble(p[2]);
                int qty = Integer.parseInt(p[3]);
                String cat = p[4];
                list.add(new Electronics(id, name, price, qty, cat));
            }
        } catch (Exception e) {
            System.out.println("Error loading products: " + e.getMessage());
        }
        return list;
    }

    // This method checks whether every item in the cart still has enough stock available.
    public static boolean hasEnoughStock(Cart cart) {
        ArrayList<Products> list = loadProducts();
        for (CartItem item : cart.getItems()) {
            Products storedProduct = null;
            for (Products product : list) {
                if (product.getId() == item.getProduct().getId()) {
                    storedProduct = product;
                    break;
                }
            }
            if (storedProduct == null || storedProduct.getQuantity() < item.getQuantity()) {
                return false;
            }
        }
        return true;
    }

    // This method returns one product that matches the given ID.
    public static Products getProduct(int id) {
        for (Products p : loadProducts()) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    // This method decreases product stock after a successful checkout.
    public static boolean reduceStock(Cart cart) {
        ArrayList<Products> list = loadProducts();
        for (CartItem item : cart.getItems()) {
            Products storedProduct = null;
            for (Products product : list) {
                if (product.getId() == item.getProduct().getId()) {
                    storedProduct = product;
                    break;
                }
            }
            if (storedProduct == null || storedProduct.getQuantity() < item.getQuantity()) {
                return false;
            }
        }
        for (CartItem item : cart.getItems()) {
            for (Products product : list) {
                if (product.getId() == item.getProduct().getId()) {
                    product.setQuantity(product.getQuantity() - item.getQuantity());
                    break;
                }
            }
        }
        saveProducts(list);
        return true;
    }

    // This method removes a product from the saved product list by ID.
    public static void removeProduct(int id) {
        ArrayList<Products> list = loadProducts();
        list.removeIf(p -> p.getId() == id);
        saveProducts(list);
    }

    // This method writes all products back into the product file.
    public static void saveProducts(ArrayList<Products> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Products p : list) {
                bw.write(p.getId() + "," + p.getName() + "," + p.getPrice()
                        + "," + p.getQuantity() + "," + p.getCategory());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    // This method updates the saved values of one product.
    public static void updateProduct(int id, String name, double price, int qty) {
        ArrayList<Products> list = loadProducts();
        for (Products p : list) {
            if (p.getId() == id) {
                p.setName(name);
                p.setPrice(price);
                p.setQuantity(qty);
            }
        }
        saveProducts(list);
    }

    // This helper method prints one product row including its live rating.
    private static void printProduct(Products p) {
        // This line loads the current average rating for this product from the ratings file.
        double avgRating = RatingManager.getAverageRating(p.getId());
        // This line formats the rating string or shows a placeholder when no ratings exist.
        String ratingDisplay = avgRating > 0 ? String.format("%.1f/5 ★", avgRating) : "No ratings";
        // This line prints all product details on one formatted line.
        System.out.printf("#%d | %-20s | $%8.2f | Stock: %3d | Rating: %s%n",
                p.getId(), p.getName(), p.getPrice(), p.getQuantity(), ratingDisplay);
    }

    // This method displays all saved products to the console in default order.
    public static void viewProducts() {
        ArrayList<Products> list = loadProducts();
        System.out.println("\n--- All Products ---");
        // This loop prints each product using the shared helper method.
        for (Products p : list) printProduct(p);
    }

    // This method displays products sorted by price from lowest to highest.
    public static void viewProductsSortedByPriceAsc() {
        // This line loads all products then sorts them by price in ascending order.
        ArrayList<Products> list = loadProducts();
        list.sort(Comparator.comparingDouble(Products::getPrice));
        System.out.println("\n--- Products: Price Low → High ---");
        for (Products p : list) printProduct(p);
    }

    // This method displays products sorted by price from highest to lowest.
    public static void viewProductsSortedByPriceDesc() {
        // This line loads all products then sorts them by price in descending order.
        ArrayList<Products> list = loadProducts();
        list.sort(Comparator.comparingDouble(Products::getPrice).reversed());
        System.out.println("\n--- Products: Price High → Low ---");
        for (Products p : list) printProduct(p);
    }

    // This method displays products sorted by their average rating from best to worst.
    public static void viewProductsSortedByRating() {
        // This line loads all products then sorts them by average rating descending.
        ArrayList<Products> list = loadProducts();
        list.sort((a, b) -> Double.compare(
                RatingManager.getAverageRating(b.getId()),
                RatingManager.getAverageRating(a.getId())));
        System.out.println("\n--- Products: Best Rated First ---");
        for (Products p : list) printProduct(p);
    }
}
