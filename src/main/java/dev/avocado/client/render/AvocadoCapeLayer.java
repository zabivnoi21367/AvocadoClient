package dev.avocado.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.avocado.client.ClientSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

/**
 * Renders AvocadoClient's custom cape on the local player only.
 *
 * PlayerCapeModel.setupAnim uses Minecraft's own cape motion values, so the
 * cape naturally sways while walking, running, sneaking and falling.
 */
public final class AvocadoCapeLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final Identifier BLACK_CAPE =
            Identifier.fromNamespaceAndPath("avocado", "textures/cape/avocado_black.png");
    private static final Identifier WHITE_CAPE =
            Identifier.fromNamespaceAndPath("avocado", "textures/cape/avocado_white.png");

    private final PlayerCapeModel capeModel;

    public AvocadoCapeLayer(
            RenderLayerParent<AvatarRenderState, PlayerModel> parent,
            EntityModelSet modelSet
    ) {
        super(parent);
        this.capeModel = new PlayerCapeModel(modelSet.bakeLayer(ModelLayers.PLAYER_CAPE));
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

        // Deliberately do not render this cosmetic on other players.
        if (!ClientSettings.capeEnabled
                || minecraft.player == null
                || state.id != minecraft.player.getId()
                || state.invisible) {
            return;
        }

        capeModel.setupAnim(state);

        Identifier texture = ClientSettings.capeStyle == ClientSettings.CapeStyle.WHITE
                ? WHITE_CAPE
                : BLACK_CAPE;

        renderColoredCutoutModel(
                capeModel,
                texture,
                poseStack,
                collector,
                packedLight,
                state,
                0xFFFFFFFF,
                state.outlineColor
        );
    }
}
