// This import is needed to use Java file reading and writing classes.
import java.io.*;
// This import is needed for list and map data structures.
import java.util.*;

// This class manages product ratings: saving, loading, averaging, and displaying them.
public class RatingManager {

    // This constant stores the name of the file where all ratings are persisted.
    private static final String RATINGS_FILE = "ratings.txt";

    // This method saves a new rating for a product submitted by a specific user.
    public static void rateProduct(int productId, String username, int rating) {
        // This condition validates that the rating is within the allowed 1–5 range.
        if (rating < 1 || rating > 5) {
            System.out.println("Invalid rating. Please enter a value between 1 and 5.");
            return;
        }

        // This block opens the ratings file in append mode and writes the new rating.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RATINGS_FILE, true))) {
            // This line writes the product ID, username, and rating as a comma-separated row.
            bw.write(productId + "," + username + "," + rating);
            bw.newLine();
            System.out.println("Rating submitted: " + rating + "/5 for product #" + productId);
        } catch (IOException e) {
            System.out.println("Error saving rating: " + e.getMessage());
        }
    }

    // This method computes the average rating for a product by reading all saved ratings.
    public static double getAverageRating(int productId) {
        // This variable tracks the total sum of all ratings for the given product.
        double sum = 0;
        // This variable counts how many ratings were found for the given product.
        int count = 0;

        // This block opens the ratings file and reads each line to find matching entries.
        try (BufferedReader br = new BufferedReader(new FileReader(RATINGS_FILE))) {
            String line;
            // This loop reads every line in the ratings file.
            while ((line = br.readLine()) != null) {
                // This line splits the stored row into its three parts.
                String[] parts = line.split(",");
                // This condition processes only rows that have exactly three values.
                if (parts.length == 3) {
                    int storedId = Integer.parseInt(parts[0].trim());
                    // This condition checks whether the current row belongs to the target product.
                    if (storedId == productId) {
                        sum += Integer.parseInt(parts[2].trim());
                        count++;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // This line silently returns 0 when the ratings file does not yet exist.
            return 0;
        } catch (IOException e) {
            System.out.println("Error reading ratings: " + e.getMessage());
        }

        // This line returns the average rating, or 0 if no ratings were found.
        return count == 0 ? 0 : sum / count;
    }

    // This method prints every rating stored in the file grouped by product.
    public static void viewAllRatings() {
        // This file object points to the ratings storage file.
        File file = new File(RATINGS_FILE);

        // This condition handles the case where no ratings have been submitted yet.
        if (!file.exists()) {
            System.out.println("No ratings found.");
            return;
        }

        // This map collects all rating rows for each product ID.
        HashMap<Integer, ArrayList<String>> ratingsMap = new HashMap<>();

        // This block reads every line and organises it into the map by product ID.
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int productId = Integer.parseInt(parts[0].trim());
                    // This line creates a new list for a product ID that is seen for the first time.
                    ratingsMap.putIfAbsent(productId, new ArrayList<>());
                    // This line adds the formatted rating entry to the list.
                    ratingsMap.get(productId).add("  " + parts[1].trim() + " rated " + parts[2].trim() + "/5");
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading ratings: " + e.getMessage());
            return;
        }

        System.out.println("\n--- All Product Ratings ---");
        // This loop prints ratings grouped under their product ID headers.
        for (int productId : ratingsMap.keySet()) {
            double avg = getAverageRating(productId);
            System.out.printf("Product #%d | Avg Rating: %.1f/5 ★%n", productId, avg);
            // This loop prints each individual rating entry for the current product.
            for (String entry : ratingsMap.get(productId)) {
                System.out.println(entry);
            }
        }
    }
}
