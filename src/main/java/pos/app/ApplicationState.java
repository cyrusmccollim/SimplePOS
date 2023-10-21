package pos.app;

import pos.db.ProductDAO;
import pos.model.Product;

import java.util.List;

/**
 * Holds the current cart, products list, and UI state.
 */
public class ApplicationState {
    private static final ApplicationState INSTANCE = new ApplicationState();

    private List<Product> products;
    private Product selectedProduct;

    private ApplicationState() {
    }

    public static ApplicationState getInstance() {
        return INSTANCE;
    }

    /**
     * Initializes the application state with products.
     */
    public void initialize() {
        loadProducts();
    }

    /**
     * Loads products from the CSV file.
     */
    private void loadProducts() {
        String csvPath = getProductsCsvPath();
        products = csvPath != null
                ? ProductDAO.getInstance().loadFromCsv(csvPath)
                : new java.util.ArrayList<>();
    }

    private String getProductsCsvPath() {
        // Check common locations for the CSV file
        String[] paths = {
                "data/mock_database.csv",
                "../data/mock_database.csv",
                "src/main/resources/data/mock_database.csv"
        };

        for (String path : paths) {
            java.io.File file = new java.io.File(path);
            if (file.exists()) {
                return path;
            }
        }
        return null;
    }

    // Products management
    public List<Product> getProducts() {
        return products;
    }

    public Product findProductByCpu(String cpu) {
        for (Product product : products) {
            if (product.getCpu().equals(cpu)) {
                return product;
            }
        }
        return null;
    }

    public List<Product> searchProducts(String query) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(query.toLowerCase()) ||
                        p.getCpu().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }

    // Selection management
    public Product getSelectedProduct() {
        return selectedProduct;
    }

    public void setSelectedProduct(Product product) {
        this.selectedProduct = product;
    }

}