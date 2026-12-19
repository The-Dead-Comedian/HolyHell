package com.dead_comedian.holyhell.client.renderer.non_living;


import com.dead_comedian.holyhell.HolyHell;
import com.dead_comedian.holyhell.client.model.entity.non_living.FireballModel;
import com.dead_comedian.holyhell.client.model.entity.non_living.TelegraphModel;
import com.dead_comedian.holyhell.server.entity.non_living.Fireball;
import com.dead_comedian.holyhell.server.entity.non_living.Telegraph;
import com.dead_comedian.holyhell.server.registries.HolyHellAttachments;
import com.dead_comedian.holyhell.server.registries.HolyHellModelLayers;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Minecart;


public class TelegraphRenderer extends EntityRenderer<Telegraph> {


    private static final ResourceLocation TEXTURE1 = ResourceLocation.fromNamespaceAndPath(HolyHell.MOD_ID, "textures/entity/telegraph/telegraph.png");

    private final TelegraphModel<Telegraph> model;

    public TelegraphRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new TelegraphModel<>(context.bakeLayer(HolyHellModelLayers.TELEGRAPH));
    }


    @Override
    public void render(Telegraph entity, float pEntityYaw, float pPartialTicks, PoseStack poseStack, MultiBufferSource pBuffer, int pPackedLight) {

        if (!entity.getFlag()) {
            poseStack.translate(0.0F, 2.01f, 0.0F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(180));
            VertexConsumer vertexConsumer = pBuffer.getBuffer(RenderType.entityTranslucent(TEXTURE1, true));
            this.model.renderToBuffer(poseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY);
        } else {
                poseStack.translate(0.0F, 2.01f, 0.0F);
                poseStack.scale(1 + entity.tickCount / 2f, 3, 1 + entity.tickCount / 2f);
                poseStack.mulPose(Axis.ZP.rotationDegrees(180));
                VertexConsumer vertexConsumer = pBuffer.getBuffer(RenderType.entityTranslucent(TEXTURE1));
                this.model.renderToBuffer(poseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY);


        }
        super.render(entity, pEntityYaw, pPartialTicks, poseStack, pBuffer, 15728640);
    }

    @Override
    protected int getBlockLightLevel(Telegraph entity, BlockPos pos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(Telegraph entity) {
        return TEXTURE1;
    }

}