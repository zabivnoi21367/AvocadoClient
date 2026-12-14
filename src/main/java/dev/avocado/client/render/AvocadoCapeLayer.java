package dev.avocado.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.avocado.client.ClientSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.PlayerSkin;

public class AvocadoCapeLayer extends CapeLayer {

    private static ResourceLocation getCapeTexture() {
    return ResourceLocation.fromNamespaceAndPath(
            "avocado",
            ClientSettings.capeStyle == ClientSettings.CapeStyle.WHITE
                    ? "textures/cape/avocado_white.png"
                    : "textures/cape/avocado_black.png"
    );
}

    public AvocadoCapeLayer(
            RenderLayerParent<AvatarRenderState, PlayerModel> parent,
            EntityModelSet modelSet,
            EquipmentAssetManager equipmentAssets
    ) {
        super(parent, modelSet, equipmentAssets);
    }

    @Override
    public void submit(
            PoseStack poseStack,
            SubmitNodeCollector collector,
            int packedLight,
            AvatarRenderState state,
            float yRot,
            float xRot
    ) {
        Minecraft minecraft = Minecraft.getInstance();

        if (!ClientSettings.capeEnabled
                || minecraft.player == null
                || state.id != minecraft.player.getId()
                || minecraft.player.isInvisible()
                || state.skin == null) {
            return;
        }

        PlayerSkin originalSkin = state.skin;

        PlayerSkin customSkin = new PlayerSkin(
                originalSkin.body(),
                new ClientAsset.ResourceTexture(getCapeTexture()),
                originalSkin.elytra(),
                originalSkin.model(),
                originalSkin.secure()
        );

        state.skin = customSkin;

        try {
            super.submit(
                    poseStack,
                    collector,
                    packedLight,
                    state,
                    yRot,
                    xRot
            );
        } finally {
            state.skin = originalSkin;
        }
    }
}
