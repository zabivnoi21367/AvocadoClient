package dev.avocado.client;

import dev.avocado.client.render.AvocadoCapeLayer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import org.lwjgl.glfw.GLFW;

public final class AvocadoClient implements ClientModInitializer {
    private boolean rightAltWasDown;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;

            boolean down = GLFW.glfwGetKey(client.getWindow().handle(), GLFW.GLFW_KEY_RIGHT_ALT)
                    == GLFW.GLFW_PRESS;

            if (down && !rightAltWasDown && client.screen == null) {
                client.setScreen(new ClickGuiScreen());
            } else if (down && !rightAltWasDown && client.screen instanceof ClickGuiScreen) {
                client.setScreen(null);
            }
            rightAltWasDown = down;
        });

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, registrationHelper, context) -> {
                    if (entityRenderer instanceof AvatarRenderer<?> avatarRenderer) {
                        registrationHelper.register(
                                new AvocadoCapeLayer(avatarRenderer, context.getModelSet())
                        );
                    }
                }
        );

        // Hide the vanilla account cape only while our own custom cape is enabled.
        LivingEntityFeatureRenderEvents.ALLOW_CAPE_RENDER.register(state -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (ClientSettings.capeEnabled
                    && minecraft.player != null
                    && state.id == minecraft.player.getId()) {
                return false;
            }
            return true;
        });
    }
}
