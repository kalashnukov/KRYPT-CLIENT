
package dev.krypt.client.config;

public class KryptSettings {

    public static String activeTab = "Visuals";

    public static boolean enabled = true;
    public static boolean showFPS = true;
    public static boolean showCoordinates = false;
    public static boolean fullBright = false;
    public static boolean animations = true;
    public static boolean notifications = true;

    public static void toggle(String setting) {
        switch (setting) {
            case "enabled" -> enabled = !enabled;
            case "fps" -> showFPS = !showFPS;
            case "coordinates" -> showCoordinates = !showCoordinates;
            case "fullbright" -> fullBright = !fullBright;
            case "animations" -> animations = !animations;
            case "notifications" -> notifications = !notifications;
        }
    }
}
