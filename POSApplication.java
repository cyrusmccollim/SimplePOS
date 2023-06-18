import javax.swing.*;
import java.awt.*;

public class POSApplication {
    private final JFrame window = new JFrame();

    private final JPanel saleMetrics = new JPanel();
    private final JPanel products = new JPanel();
    private final JPanel numberPad = new JPanel();

    private final Color veryLightBlue = new Color(191, 218, 255);
    private final Color lightBlue = new Color(162, 196, 242);
    private final Color normalBlue = new Color(116, 170, 242);

    public static void main(String[] args) {
        new POSApplication();
    }

    public POSApplication(){
        window.setSize(new Dimension(1280, 720));
        window.setMinimumSize(window.getSize());

        configureWindowSettings();
        configurePanelSettings();

        addPanelsToWindow();

        window.setVisible(true);
    }

    private void addPanelsToWindow(){
        window.add(saleMetrics);
        window.add(products);
        window.add(numberPad);
    }

    private void configurePanelSettings(){
        // Setting Positions & Dimensions.
        saleMetrics.setBounds(0, 0, window.getWidth(), (int) (window.getHeight() * 0.250));
        products.setBounds(0, saleMetrics.getHeight(), (int) (window.getWidth() * 0.666), window.getHeight() - saleMetrics.getHeight());
        numberPad.setBounds(products.getWidth(), saleMetrics.getHeight(), (int) (window.getWidth() * 0.333), window.getHeight() - saleMetrics.getHeight());

        // Setting Backgrounds.
        saleMetrics.setBackground(veryLightBlue);
        products.setBackground(normalBlue);
        numberPad.setBackground(lightBlue);

    }

    private void configureWindowSettings(){
        window.setTitle("POS System");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setLayout(null);
        window.setResizable(true);
    }

}
