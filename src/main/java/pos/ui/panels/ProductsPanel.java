package pos.ui.panels;

import pos.app.ApplicationState;
import pos.app.ThemeManager;
import pos.model.Product;
import pos.ui.components.ProductCard;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * Panel that displays the product catalog in a scrollable grid.
 */
public class ProductsPanel extends JPanel {
    private final JPanel productsGrid;
    private List<ProductCard> productCards;

    public ProductsPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setBackground(ThemeManager.getInstance().getBackgroundColor());

        // Products grid
        productsGrid = new JPanel(new GridLayout(0, 4, 15, 15));
        productsGrid.setBackground(ThemeManager.getInstance().getBackgroundColor());
        productsGrid.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(productsGrid);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);

        // Load products
        loadProducts();
    }

    private void loadProducts() {
        productsGrid.removeAll();
        productCards = new java.util.ArrayList<>();

        List<Product> products = ApplicationState.getInstance().getProducts();

        for (Product product : products) {
            ProductCard card = new ProductCard(product);
            productsGrid.add(card);
            productCards.add(card);
        }

        productsGrid.revalidate();
        productsGrid.repaint();
    }

    /**
     * Refreshes the products from the database.
     */
    public void refreshProducts() {
        ApplicationState.getInstance().initialize();
        loadProducts();
    }

    /**
     * Updates the panel's theme colors.
     */
    public void updateTheme() {
        setBackground(ThemeManager.getInstance().getBackgroundColor());
        productsGrid.setBackground(ThemeManager.getInstance().getBackgroundColor());

        for (ProductCard card : productCards) {
            card.updateTheme();
        }

        revalidate();
        repaint();
    }
}