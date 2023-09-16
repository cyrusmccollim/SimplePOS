package pos;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class SaleMetrics {
    public JPanel panel;

    ArrayList<SaleMetric> saleMetrics;

    public SaleMetrics(){
        saleMetrics = DatabaseReader.retrieveSaleMetrics();
        panel = createSaleMetricsPanel();
    }

    private JPanel createSaleMetricsPanel(){
        JPanel saleMetricsPanel = new JPanel(new GridLayout(1, 4, 20, 20)){
            @Override public Insets getInsets(){
                return new Insets(20, 20, 20, 20);
            }
        };

        for (SaleMetric s : saleMetrics) {
            saleMetricsPanel.add(s.panel);
        }

        return saleMetricsPanel;
    }
}
