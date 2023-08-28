import javax.swing.*;
import java.awt.*;

public class POSApplication {
    // Window
    private final JFrame window;
    private final Dimension windowSize;

    // Panels
    private final JPanel saleMetrics;
    private final JPanel products;
    private final JPanel numberPad;

    // Main
    public static void main(String[] args) {
        new POSApplication();
    }

    // Constructor
    public POSApplication(){
        // Initializes the frame.
        window = new JFrame();

        // Sets the window size.
        Dimension displayResolution = Toolkit.getDefaultToolkit().getScreenSize();
        windowSize = new Dimension((int) (displayResolution.height * 0.75 * 16.0 / 9.0),
                                   (int) (displayResolution.height * 0.75)); // 75% of the display's resolution at the 16:9 ratio.

        // Initializes the main panels.
        saleMetrics = new SaleMetrics().panel;

        products = new Products("data\\mock_database.csv").panel;

        numberPad = new JPanel(new GridLayout(5, 3,15, 15)){
            @Override public Insets getInsets(){
                return new Insets(15, 15, 15, 15);
            }
        };

        // Settings for the window and main panels.
        configureWindowSettings();
        configurePanelSettings();

        // Populates the elements within panels.
        addElementsToNumberPad();

        // Adds sale metrics panel to window.
        window.getContentPane().add(saleMetrics, BorderLayout.NORTH);

        // Adds product panel to window.
        JScrollPane productsPane = new JScrollPane(products);
            productsPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            productsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        window.getContentPane().add(productsPane, BorderLayout.CENTER);

        // Adds number pad panel to window.
        window.getContentPane().add(numberPad, BorderLayout.EAST);

        // Launches the window.
        window.setVisible(true);
    }

    private void configurePanelSettings(){
        // Bounds
        saleMetrics.setBounds(0, 0, windowSize.width, (int) (windowSize.height * 0.250));
        products.setBounds(0, saleMetrics.getHeight(), (int) (windowSize.width * 0.6666), windowSize.height - saleMetrics.getHeight());
        numberPad.setBounds(products.getWidth(), saleMetrics.getHeight(), (int) (windowSize.width * 0.3333), windowSize.height - saleMetrics.getHeight());

        // Backgrounds
        saleMetrics.setBackground(AppColors.ORANGE);
        products.setBackground(AppColors.BLUE);
        numberPad.setBackground(AppColors.BLUE);

        // Border Styles
        saleMetrics.setBorder(BorderFactory.createBevelBorder(0));
        products.setBorder(BorderFactory.createBevelBorder(0));
        numberPad.setBorder(BorderFactory.createBevelBorder(0));
    }

    private void configureWindowSettings(){
        // Identity
        window.setTitle("POS System");
        window.setIconImage(new ImageIcon("elements\\window_icon.png").getImage());

        // Sizing
        window.setMinimumSize(windowSize);
        window.setResizable(false);

        // Layout
        window.setLayout(new BorderLayout());

        // Behavior
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void addElementsToNumberPad(){
        // Holds text/image for number pad buttons.
        String[] buttonData = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "elements\\delete_icon.png", "0", "elements\\enter_icon.png", "elements\\settings_icon.png", "elements\\search_icon.png", "elements\\printer_icon.png"};

        // Adds buttons to number pad panel.
        for (String element : buttonData) {
            JButton button = new JButton();
                button.setFocusable(false);
                button.setPreferredSize(new Dimension(100, 150));
                button.setBorder(BorderFactory.createBevelBorder(0));

            if (Utility.isInteger(element)){
                button.setText(element);
                button.setFont(new Font("Calibri", Font.PLAIN, 50));
            } else {
                Image imageScaled = new ImageIcon(element).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                button.setIcon(new ImageIcon(imageScaled));
            }

            numberPad.add(button);
        }
    }
}
