package pos;


import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DatabaseReader {
    public static ArrayList<SaleMetric> retrieveSaleMetrics(){
        ArrayList<SaleMetric> saleMetrics = new ArrayList<>();

        String[] metrics = {"Total", "Cost/lb", "Weight", "Product"};

        for (String metric : metrics) {
            SaleMetric saleMetric = new SaleMetric(metric, "--");
            saleMetrics.add(saleMetric);
        }

        return saleMetrics;
    }
}
