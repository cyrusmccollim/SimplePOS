package pos;

import pos.app.ThemeManager;

public class Main {
    public static void main(String[] args){
        ThemeManager.getInstance().applyTheme();
        POSApplication userInstance = new POSApplication("src/main/resources/data/mock_database.csv");
    }
}
