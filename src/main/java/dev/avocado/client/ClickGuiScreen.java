package dev.avocado.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ClickGuiScreen extends Screen {
    private static final String[] CATEGORIES = {
            "Combat", "Movement", "Player", "Render", "Misc"
    };

    private static final int PANEL_W = 112;
    private static final int PANEL_H = 178;
    private static final int GAP = 8;

    public ClickGuiScreen() {
        super(Component.literal("AvocadoClient"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        int totalW = CATEGORIES.length * PANEL_W + (CATEGORIES.length - 1) * GAP;
        int left = (this.width - totalW) / 2;
        int top = (this.height - PANEL_H) / 2;

        // Dim the world without replacing it with a full-screen menu.
        g.fill(0, 0, this.width, this.height, 0x55000000);

        // Header
        g.fill(left, top - 30, left + totalW, top - 5, 0xD91A211D);
        g.fill(left, top - 30, left + 3, top - 5, 0xFF8BC34A);
        g.drawString(this.font, "AvocadoClient", left + 11, top - 22, 0xFFE8F5E9, false);
        g.drawString(this.font, "1.21.11", left + totalW - 48, top - 22, 0xFF9EAAA0, false);

        for (int i = 0; i < CATEGORIES.length; i++) {
            int x = left + i * (PANEL_W + GAP);
            int y = top;

            // Translucent panel and subtle green top edge.
            g.fill(x, y, x + PANEL_W, y + PANEL_H, 0xD91B211E);
            g.fill(x, y, x + PANEL_W, y + 2, 0xFF719B43);
            g.drawString(this.font, CATEGORIES[i], x + 10, y + 11, 0xFFE7F0E8, false);
            g.fill(x + 8, y + 29, x + PANEL_W - 8, y + 30, 0x665B6A5D);

            if (CATEGORIES[i].equals("Render")) {
                drawCapeModule(g, x, y, mouseX, mouseY);
            } else {
                g.drawString(this.font, "Coming soon", x + 10, y + 43, 0xFF78847B, false);
            }
        }

        g.drawCenteredString(this.font, "Right Alt  |  Close", this.width / 2, top + PANEL_H + 12, 0xFFB5C1B7);
        super.render(g, mouseX, mouseY, partialTick);
    }

    private void drawCapeModule(GuiGraphics g, int x, int y, int mouseX, int mouseY) {
        int bx = x + 8;
        int by = y + 39;
        int bw = PANEL_W - 16;

        g.fill(bx, by, bx + bw, by + 25, 0xAA303A33);
        g.drawString(this.font, "Cape", bx + 7, by + 8, 0xFFFFFFFF, false);
        String state = ClientSettings.capeEnabled ? "ON" : "OFF";
        int stateColor = ClientSettings.capeEnabled ? 0xFF9CCC65 : 0xFFB0B8B1;
        g.drawString(this.font, state, bx + bw - this.font.width(state) - 7, by + 8, stateColor, false);

        g.drawString(this.font, "Background", bx + 2, by + 36, 0xFFB8C5BA, false);

        int optionY = by + 51;
        boolean black = ClientSettings.capeStyle == ClientSettings.CapeStyle.BLACK;
        drawOption(g, bx, optionY, bw, "Black", black);
        drawOption(g, bx, optionY + 27, bw, "White", !black);
    }

    private void drawOption(GuiGraphics g, int x, int y, int w, String label, boolean selected) {
        g.fill(x, y, x + w, y + 22, selected ? 0xCC526E3A : 0xAA303A33);
        g.drawString(this.font, label, x + 7, y + 7, 0xFFEAF2EB, false);
        if (selected) g.drawString(this.font, "✓", x + w - 17, y + 6, 0xFFB9E77C, false);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        int totalW = CATEGORIES.length * PANEL_W + (CATEGORIES.length - 1) * GAP;
        int left = (this.width - totalW) / 2;
        int top = (this.height - PANEL_H) / 2;
        int renderX = left + 3 * (PANEL_W + GAP);
        int bx = renderX + 8;
        int by = top + 39;
        int bw = PANEL_W - 16;

        if (mouseX >= bx && mouseX <= bx + bw && mouseY >= by && mouseY <= by + 25) {
            ClientSettings.capeEnabled = !ClientSettings.capeEnabled;
            return true;
        }

        int optionY = by + 51;
        if (mouseX >= bx && mouseX <= bx + bw && mouseY >= optionY && mouseY <= optionY + 22) {
            ClientSettings.capeStyle = ClientSettings.CapeStyle.BLACK;
            return true;
        }
        if (mouseX >= bx && mouseX <= bx + bw && mouseY >= optionY + 27 && mouseY <= optionY + 49) {
            ClientSettings.capeStyle = ClientSettings.CapeStyle.WHITE;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
