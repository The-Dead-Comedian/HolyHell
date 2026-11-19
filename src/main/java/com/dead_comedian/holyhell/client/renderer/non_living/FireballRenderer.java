package com.dead_comedian.holyhell.client.renderer.non_living;


import com.dead_comedian.holyhell.HolyHell;
import com.dead_comedian.holyhell.client.model.entity.non_living.FireballModel;
import com.dead_comedian.holyhell.client.model.entity.non_living.LightArrowModel;
import com.dead_comedian.holyhell.server.entity.non_living.Fireball;
import com.dead_comedian.holyhell.server.entity.non_living.LightArrowEntity;
import com.dead_comedian.holyhell.server.registries.HolyHellModelLayers;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;


public class FireballRenderer extends EntityRenderer<Fireball> {

    private static final ResourceLocation TEXTURE1 = ResourceLocation.fromNamespaceAndPath(HolyHell.MOD_ID, "textures/entity/fireball/fireball_0.png");
    private final FireballModel<Fireball> model;

    public FireballRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new FireballModel<>(context.bakeLayer(HolyHellModelLayers.FIREBALL));
    }


    @Override
    public void render(Fireball pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {



        pPoseStack.pushPose();
        VertexConsumer vertexConsumer = pBuffer.getBuffer(this.model.renderType(TEXTURE1));
        this.model.renderToBuffer(pPoseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY);
        pPoseStack.popPose();
        pPoseStack.pushPose();
        VertexConsumer vertexConsumer1 = pBuffer.getBuffer(RenderType.eyes(TEXTURE1));
        this.model.renderToBuffer(pPoseStack, vertexConsumer1, pPackedLight, OverlayTexture.NO_OVERLAY);
        pPoseStack.popPose();

        // Call the parent render method
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, 15728640);
    }

    @Override
    protected int getBlockLightLevel(Fireball entity, BlockPos pos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(Fireball entity) {
        return TEXTURE1;
    }

}