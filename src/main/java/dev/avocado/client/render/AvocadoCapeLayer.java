package ru.avocado.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.ResourceLocation;

public class AvocadoCapeLayer extends RenderLayer<AvatarRenderState, ?> {

    private static final ResourceLocation CAPE =
            ResourceLocation.fromNamespaceAndPath(
                    "avocadoclient",
                    "textures/entity/avocado_cape.png"
            );

    public AvocadoCapeLayer(RenderLayerParent<AvatarRenderState, ?> parent) {
        super(parent);
    }

    @Override
    public void render(
            net.minecraft.client.renderer.SubmitNodeCollector collector,
            net.minecraft.client.renderer.state.CameraRenderState cameraState,
            int packedLight,
            AvatarRenderState state,
            float yRot,
            float xRot
    ) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null || minecraft.player.isInvisible()) {
            return;
        }

        // Отображение плаща пока оставлено без реализации рендера.
        // Этот класс нужно будет адаптировать под точный API твоей версии.
    }
}
