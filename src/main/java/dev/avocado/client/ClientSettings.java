package dev.avocado.client;

public final class ClientSettings {
    private ClientSettings() {}

    public static boolean capeEnabled = true;
    public static CapeStyle capeStyle = CapeStyle.BLACK;

    public enum CapeStyle {
        BLACK, WHITE
    }
}
