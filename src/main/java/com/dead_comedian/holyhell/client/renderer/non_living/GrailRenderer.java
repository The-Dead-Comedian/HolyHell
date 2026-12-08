package com.dead_comedian.holyhell.client.renderer.non_living;


import com.dead_comedian.holyhell.HolyHell;
import com.dead_comedian.holyhell.client.model.entity.non_living.GrailModel;
import com.dead_comedian.holyhell.client.model.entity.non_living.TelegraphModel;
import com.dead_comedian.holyhell.server.entity.non_living.Grail;
import com.dead_comedian.holyhell.server.entity.non_living.Telegraph;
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


public class GrailRenderer extends EntityRenderer<Grail> {


    private static final ResourceLocation TEXTURE1 = ResourceLocation.fromNamespaceAndPath(HolyHell.MOD_ID, "textures/entity/grail.png");

    private final GrailModel<Grail> model;

    public GrailRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new GrailModel<>(context.bakeLayer(HolyHellModelLayers.GRAIL));
    }


    @Override
    public void render(Grail entity, float pEntityYaw, float pPartialTicks, PoseStack poseStack, MultiBufferSource pBuffer, int pPackedLight) {

        poseStack.translate(0.0F, 1.75f, 0.0F);
        poseStack.mulPose(Axis.ZP.rotationDegrees(180));

        VertexConsumer vertexConsumer = pBuffer.getBuffer(RenderType.entityTranslucent(TEXTURE1, true));
        this.model.renderToBuffer(poseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY);

        super.render(entity, pEntityYaw, pPartialTicks, poseStack, pBuffer, 15728640);
    }

    @Override
    protected int getBlockLightLevel(Grail entity, BlockPos pos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(Grail entity) {
        return TEXTURE1;
    }

}