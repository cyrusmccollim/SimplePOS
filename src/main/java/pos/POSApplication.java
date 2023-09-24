package pos;

import pos.app.ApplicationState;
import pos.app.ThemeManager;
import pos.ui.components.MetricPanel;
import pos.ui.components.NumberPad;
import pos.ui.panels.ProductsPanel;

import javax.swing.*;
import java.awt.*;

public class POSApplication {

    // Window
    private static JFrame window;
    private static Dimension windowSize;

    // Panels
    private static JPanel saleMetricsPanel;
    private static JPanel productsPanel;
    private static JPanel numberPadPanel;

    // Constructor
    public  POSApplication(String productDataPath){
        // Initializes the frame.
        window = new JFrame();

        // Sets the window size.
        Dimension displayResolution = Toolkit.getDefaultToolkit().getScreenSize();
        windowSize = new Dimension((int) (displayResolution.height * 0.75 * 16.0 / 9.0),
                                   (int) (displayResolution.height * 0.75)); // 75% of the display's resolution at the 16:9 ratio.


        saleMetricsPanel = new JPanel(new GridLayout(1, 4, 20, 20));
        String[] metrics = {"Total", "Items", "Weight", "Selected"};
        for (String metric : metrics) {
            saleMetricsPanel.add(new MetricPanel(metric));
        }
        ApplicationState.getInstance().initialize();
        productsPanel = new ProductsPanel();

        numberPadPanel = new NumberPad();

        // Settings for the window and main panels.
        configureWindowSettings();
        configurePanelSettings();
        updateWindow();
    }

    private static void updateWindow(){
        // Adds sale metrics panel to window.
        window.getContentPane().add(saleMetricsPanel, BorderLayout.NORTH);

        // Adds number pad panel to window.
        window.getContentPane().add(numberPadPanel, BorderLayout.EAST);

        // Adds product panel to window.
        JScrollPane productsPane = new JScrollPane(productsPanel);
        productsPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        productsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        window.getContentPane().add(productsPane, BorderLayout.CENTER);

        // Launches the window.
        window.setVisible(true);
    }

    private static void configurePanelSettings(){
        saleMetricsPanel.setBounds(0, 0, windowSize.width, (int) (windowSize.height * 0.250));
        productsPanel.setBounds(0, saleMetricsPanel.getHeight(), (int) (windowSize.width * 0.6666), windowSize.height - saleMetricsPanel.getHeight());
        numberPadPanel.setBounds(productsPanel.getWidth(), saleMetricsPanel.getHeight(), (int) (windowSize.width * 0.3333), windowSize.height - saleMetricsPanel.getHeight());

        saleMetricsPanel.setBackground(ThemeManager.getInstance().getOrangeColor());
        productsPanel.setBackground(ThemeManager.getInstance().getSecondaryColor());
        numberPadPanel.setBackground(ThemeManager.getInstance().getSecondaryColor());

        saleMetricsPanel.setBorder(BorderFactory.createBevelBorder(0));
        productsPanel.setBorder(BorderFactory.createBevelBorder(0));
        numberPadPanel.setBorder(BorderFactory.createBevelBorder(0));
    }

    private static void configureWindowSettings(){
        window.setTitle("POS System");
        window.setIconImage(new ImageIcon("elements\\window_icon.png").getImage());
        window.setMinimumSize(windowSize);
        window.setResizable(false);
        window.setLayout(new BorderLayout());
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
