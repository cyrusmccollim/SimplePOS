package pos;

import com.formdev.flatlaf.FlatLightLaf;

public class Main {
    public static void main(String[] args){
        FlatLightLaf.setup();
        POSApplication userInstance = new POSApplication("src/main/resources/data/mock_database.csv");
    }
}
