package pos.app;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import pos.util.Logger;

import javax.swing.*;
import java.awt.*;

/**
 * Manages application themes .
 */
public class ThemeManager {
    private static final ThemeManager INSTANCE = new ThemeManager();

    public static final Color LIGHT_BG = new Color(250, 250, 250);
    public static final Color LIGHT_PANEL_BG = new Color(255, 255, 255);
    public static final Color LIGHT_ACCENT = new Color(52, 106, 179);
    public static final Color LIGHT_SECONDARY = new Color(116, 170, 242);
    public static final Color LIGHT_ORANGE = new Color(235, 144, 75);
    public static final Color LIGHT_TEXT = new Color(30, 30, 30);
    public static final Color LIGHT_TEXT_SECONDARY = new Color(100, 100, 100);


    private ThemeManager() {
    }

    public static ThemeManager getInstance() {
        return INSTANCE;
    }

    /**
     * Applies the current theme to the application.
     */
    public void applyTheme() {
        try {
            FlatLaf laf = new FlatLightLaf();
            UIManager.setLookAndFeel(laf);

            // Apply custom colors
            applyCustomColors();

            // Update all existing windows
            for (Window window : Window.getWindows()) {
                SwingUtilities.updateComponentTreeUI(window);
            }

            Logger.info("Applied theme");
        } catch (Exception e) {
            Logger.error("Failed to apply theme", e);
        }
    }

    private void applyCustomColors() {
        UIManager.put("Panel.background", LIGHT_PANEL_BG);
        UIManager.put("Button.background", LIGHT_SECONDARY);
        UIManager.put("Button.foreground", LIGHT_TEXT);
        UIManager.put("Label.foreground", LIGHT_TEXT);
        UIManager.put("TextField.background", LIGHT_PANEL_BG);
        UIManager.put("TextField.foreground", LIGHT_TEXT);
        UIManager.put("List.background", LIGHT_PANEL_BG);
        UIManager.put("List.foreground", LIGHT_TEXT);
        UIManager.put("ScrollPane.background", LIGHT_PANEL_BG);
    }

    /**
     * Gets the current accent color based on theme.
     *
     * @return The accent color
     */
    public Color getAccentColor() {
        return LIGHT_ACCENT;
    }

    /**
     * Gets the current secondary color based on theme.
     *
     * @return The secondary color
     */
    public Color getSecondaryColor() {
        return LIGHT_SECONDARY;
    }

    /**
     * Gets the current background color.
     *
     * @return The background color
     */
    public Color getBackgroundColor() {
        return LIGHT_BG;
    }

    /**
     * Gets the current panel background color.
     *
     * @return The panel background color
     */
    public Color getPanelBackgroundColor() {
        return LIGHT_PANEL_BG;
    }

    /**
     * Gets the current text color.
     *
     * @return The text color
     */
    public Color getTextColor() {
        return LIGHT_TEXT;
    }

    /**
     * Gets the current secondary text color.
     *
     * @return The secondary text color
     */
    public Color getTextSecondaryColor() {
        return LIGHT_TEXT_SECONDARY;
    }

    /**
     * Gets the orange accent color (always visible).
     *
     * @return The orange color
     */
    public Color getOrangeColor() {
        return LIGHT_ORANGE;
    }
}