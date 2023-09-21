package pos.db;

import pos.model.Product;
import pos.util.Logger;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Product entities.
 */
public class ProductDAO {
    private static final ProductDAO INSTANCE = new ProductDAO();
    private ProductDAO() {
    }

    public static ProductDAO getInstance() {
        return INSTANCE;
    }

    /**
     * Loads products from CSV file (fallback method when database is unavailable).
     *
     * @param csvPath Path to the CSV file
     * @return List of products
     */
    public List<Product> loadFromCsv(String csvPath) {
        List<Product> products = new ArrayList<>();
        int id = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(csvPath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.strip().split(",");

                if (parts.length >= 3) {
                    try {
                        String name = parts[0].strip();
                        double price = Double.parseDouble(parts[1].strip());
                        String cpu = parts[2].strip();

                        products.add(new Product(id++, name, price, cpu));
                    } catch (NumberFormatException e) {
                        Logger.warning("Skipping invalid product line: " + line);
                    }
                }
            }

            Logger.info("Loaded " + products.size() + " products from CSV: " + csvPath);

        } catch (Exception e) {
            Logger.error("Failed to load products from CSV: " + csvPath, e);
        }

        return products;
    }
}