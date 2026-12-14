package ru.avocado.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class ClickGuiScreen extends Screen {

    public ClickGuiScreen() {
        super(Component.literal("AvocadoClient"));
    }

    @Override
    public void render(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);

        int width = 260;
        int height = 180;
        int left = (this.width - width) / 2;
        int top = (this.height - height) / 2;

        guiGraphics.fill(
                left, top,
                left + width, top + height,
                0xCC202020
        );

        guiGraphics.drawCenteredString(
                this.font,
                "AvocadoClient",
                this.width / 2,
                top + 12,
                0xFF8BC34A
        );
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();

        if (button != 0) {
            return super.mouseClicked(click, doubled);
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
