// This import is required to use a dynamic list when searching products in the admin menu.
import java.util.ArrayList;
// This import is required to read input from the keyboard.
import java.util.Scanner;

// This class contains the main program flow and menus for customers and admins.
public class Main {
    // This scanner object is shared across the class to read user input from the console.
    private static Scanner sc = new Scanner(System.in);

    // This is the starting point of the Java program.
    public static void main(String[] args) {
        // This infinite loop keeps the main menu running until the user chooses to exit.
        while (true) {
            System.out.println("\n=== Welcome to Marketplace ===");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> customerMenu();
                case 2 -> adminMenu();
                case 3 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // This method handles the admin login and admin options.
    private static void adminMenu() {
        System.out.print("Enter admin password: ");
        String pass = sc.nextLine();

        if (!pass.equals("admin123")) {
            System.out.println("Incorrect admin password.");
            return;
        }

        System.out.println("Admin verified!");

        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Remove Product");
            System.out.println("5. View Orders");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    ProductManager.addProduct(new Electronics(id, name, price, qty, cat));
                    System.out.println("Product added!");
                }
                case 2 -> ProductManager.viewProducts();
                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter new name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter new price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter new quantity: ");
                    int qty = sc.nextInt(); sc.nextLine();

                    ArrayList<Products> list = ProductManager.loadProducts();
                    Products selected = null;
                    for (Products prod : list) {
                        if (prod.getId() == id) { selected = prod; break; }
                    }

                    if (selected != null) {
                        ProductManager.updateProduct(id, name, price, qty);
                        System.out.println("Product updated!");
                    } else {
                        System.out.println("Product not found!");
                    }
                }
                case 4 -> {
                    System.out.print("Enter ID to remove: ");
                    int id = sc.nextInt(); sc.nextLine();
                    ProductManager.removeProduct(id);
                    System.out.println("Product removed!");
                }
                case 5 -> FileHandler.viewOrderHistory();
                case 6 -> { System.out.println("Exiting admin menu."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // This method shows the sign-up / login gate for customers.
    private static void customerMenu() {
        System.out.println("\n--- Customer Menu ---");
        System.out.println("1. Sign Up");
        System.out.println("2. Login");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter username: ");
            String uname = sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            if (FileHandler.registerUser(uname, pass)) {
                Customer c = new Customer(uname, pass);
                System.out.println("Signup successful!");
                customerActions(c);
            } else {
                System.out.println("Username already exists. Please login instead.");
            }
        } else if (choice == 2) {
            System.out.print("Enter username: ");
            String uname = sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            if (FileHandler.validateUser(uname, pass)) {
                Customer c = new Customer(uname, pass);
                System.out.println("Login successful!");
                customerActions(c);
            } else {
                System.out.println("Invalid username or password. Please sign up first.");
            }
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // This method handles all actions available after a customer signs in.
    private static void customerActions(Customer c) {
        // This line creates a new empty cart for the current customer session.
        Cart cart = new Cart();
        // This line creates a new empty wishlist for the current customer session.
        Wishlist wishlist = new Wishlist();

        while (true) {
            System.out.println("\n--- Customer Actions ---");
            System.out.println("1.  Browse Products");
            System.out.println("2.  Sort Products");
            System.out.println("3.  Add to Cart");
            System.out.println("4.  View Cart");
            System.out.println("5.  Remove from Cart");
            System.out.println("6.  Checkout");
            System.out.println("7.  View Order History");
            System.out.println("8.  Wishlist");
            System.out.println("9.  Rate a Product");
            System.out.println("10. View All Ratings");
            System.out.println("11. Logout");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ── 1. Browse products (default order) ──────────────────────────
                case 1 -> ProductManager.viewProducts();

                // ── 2. Sort products submenu ─────────────────────────────────────
                case 2 -> {
                    System.out.println("\n--- Sort Products By ---");
                    System.out.println("1. Price: Low → High");
                    System.out.println("2. Price: High → Low");
                    System.out.println("3. Best Rated");
                    System.out.print("Choose option: ");
                    int sortChoice = sc.nextInt();
                    sc.nextLine();

                    switch (sortChoice) {
                        case 1 -> ProductManager.viewProductsSortedByPriceAsc();
                        case 2 -> ProductManager.viewProductsSortedByPriceDesc();
                        case 3 -> ProductManager.viewProductsSortedByRating();
                        default -> System.out.println("Invalid sort option!");
                    }
                }

                // ── 3. Add to cart ───────────────────────────────────────────────
                case 3 -> {
                    ProductManager.viewProducts();
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    Products p = ProductManager.getProduct(id);
                    if (p != null && qty > 0 && p.getQuantity() >= qty) {
                        cart.addItem(p, qty);
                        System.out.println("Added to cart!");
                    } else if (p != null) {
                        System.out.println("Requested quantity is not available!");
                    } else {
                        System.out.println("Invalid product!");
                    }
                }

                // ── 4. View cart ─────────────────────────────────────────────────
                case 4 -> cart.viewCart();

                // ── 5. Remove from cart ──────────────────────────────────────────
                case 5 -> {
                    System.out.print("Enter product name to remove from cart: ");
                    String name = sc.nextLine();
                    cart.removeItem(name);
                    System.out.println("Item removed from cart (if it was present).");
                }

                // ── 6. Checkout with optional coupon ─────────────────────────────
                case 6 -> {
                    if (cart.getItems().isEmpty()) {
                        System.out.println("Cart is empty!");
                        break;
                    }

                    // This block calculates the cart subtotal before applying any coupon.
                    double subtotal = 0;
                    for (CartItem item : cart.getItems()) {
                        subtotal += item.getTotal();
                    }
                    System.out.printf("Subtotal: $%.2f%n", subtotal);

                    // This block asks the customer whether they have a coupon code.
                    System.out.print("Do you have a coupon code? (yes/no): ");
                    String hasCoupon = sc.nextLine().trim().toLowerCase();

                    if (hasCoupon.equals("yes")) {
                        // This line shows all available promo codes for reference.
                        CouponManager.listCoupons();
                        System.out.print("Enter coupon code: ");
                        String code = sc.nextLine().trim();
                        // This line applies the coupon and prints the discounted total.
                        double finalTotal = CouponManager.applyDiscount(subtotal, code);
                        System.out.printf("Final Total (after discount): $%.2f%n", finalTotal);
                    }

                    // This block validates stock and completes the order.
                    if (ProductManager.hasEnoughStock(cart) && ProductManager.reduceStock(cart)) {
                        Order order = new Order(cart, c.getUsername());
                        order.confirmOrder();
                        FileHandler.saveOrder(order);
                        // This line resets the cart after a successful checkout.
                        cart = new Cart();
                    } else {
                        System.out.println("Not enough stock available for checkout!");
                    }
                }

                // ── 7. Order history ─────────────────────────────────────────────
                case 7 -> FileHandler.viewOrderHistory();

                // ── 8. Wishlist submenu ──────────────────────────────────────────
                case 8 -> {
                    System.out.println("\n--- Wishlist ---");
                    System.out.println("1. View Wishlist");
                    System.out.println("2. Add Product to Wishlist");
                    System.out.println("3. Remove from Wishlist");
                    System.out.println("4. Move Wishlist Item to Cart");
                    System.out.print("Choose option: ");
                    int wChoice = sc.nextInt();
                    sc.nextLine();

                    switch (wChoice) {
                        case 1 -> wishlist.viewWishlist();
                        case 2 -> {
                            ProductManager.viewProducts();
                            System.out.print("Enter product ID to wishlist: ");
                            int wid = sc.nextInt(); sc.nextLine();
                            Products wp = ProductManager.getProduct(wid);
                            if (wp != null) {
                                wishlist.addToWishlist(wp);
                            } else {
                                System.out.println("Product not found!");
                            }
                        }
                        case 3 -> {
                            wishlist.viewWishlist();
                            System.out.print("Enter product ID to remove from wishlist: ");
                            int wid = sc.nextInt(); sc.nextLine();
                            wishlist.removeFromWishlist(wid);
                        }
                        case 4 -> {
                            wishlist.viewWishlist();
                            System.out.print("Enter product ID to move to cart: ");
                            int wid = sc.nextInt();
                            System.out.print("Enter quantity: ");
                            int wqty = sc.nextInt(); sc.nextLine();
                            wishlist.moveToCart(wid, wqty, cart);
                        }
                        default -> System.out.println("Invalid option!");
                    }
                }

                // ── 9. Rate a product ────────────────────────────────────────────
                case 9 -> {
                    ProductManager.viewProducts();
                    System.out.print("Enter product ID to rate: ");
                    int rateId = sc.nextInt();
                    System.out.print("Enter your rating (1-5): ");
                    int rating = sc.nextInt();
                    sc.nextLine();
                    RatingManager.rateProduct(rateId, c.getUsername(), rating);
                }

                // ── 10. View all ratings ──────────────────────────────────────────
                case 10 -> RatingManager.viewAllRatings();

                // ── 11. Logout ────────────────────────────────────────────────────
                case 11 -> {
                    System.out.println("Logging out...");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
