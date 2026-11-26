package com.dead_comedian.holyhell.client.renderer.non_living;


import com.dead_comedian.holyhell.HolyHell;
import com.dead_comedian.holyhell.client.model.entity.non_living.GlobularDomeModel;
import com.dead_comedian.holyhell.client.model.entity.non_living.MagicShieldModel;
import com.dead_comedian.holyhell.server.entity.non_living.Fireball;
import com.dead_comedian.holyhell.server.entity.non_living.GlobularDomeEntity;
import com.dead_comedian.holyhell.server.entity.non_living.MagicShield;
import com.dead_comedian.holyhell.server.registries.HolyHellModelLayers;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;


public class MagicShieldRenderer extends EntityRenderer<MagicShield> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HolyHell.MOD_ID, "textures/entity/magic_shield.png");
    private final MagicShieldModel<MagicShield> model;

    public MagicShieldRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new MagicShieldModel<>(context.bakeLayer(HolyHellModelLayers.MAGIC_SHIELD));
    }


    @Override
    public void render(MagicShield pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {

        pPoseStack.pushPose();
        pPoseStack.mulPose(Axis.YP.rotationDegrees(-pEntity.getYRot() - 180));
        VertexConsumer vertexConsumer1 = pBuffer.getBuffer(RenderType.eyes(TEXTURE));
        this.model.renderToBuffer(pPoseStack, vertexConsumer1, pPackedLight, OverlayTexture.NO_OVERLAY);
        pPoseStack.popPose();
        pPoseStack.pushPose();
        pPoseStack.mulPose(Axis.YP.rotationDegrees(-pEntity.getYRot() - 180));
        VertexConsumer vertexConsumer = pBuffer.getBuffer(RenderType.entityTranslucentCull(TEXTURE));
        this.model.renderToBuffer(pPoseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY);
        pPoseStack.popPose();


        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, 240);
    }


    @Override
    public ResourceLocation getTextureLocation(MagicShield entity) {
        return TEXTURE;
    }

}