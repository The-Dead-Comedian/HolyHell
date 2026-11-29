package com.dead_comedian.holyhell.mixin;

import com.dead_comedian.holyhell.server.registries.HolyHellAttachments;
import com.dead_comedian.holyhell.server.registries.HolyHellEffects;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity, M extends EntityModel<T>>
        extends EntityRenderer<T> {

    @Shadow
    public abstract void render(T entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight);

    @Shadow
    protected M model;

    public LivingEntityRendererMixin(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Inject(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At("HEAD"), cancellable = true)
    private void hideEntity(T entity, float entityYaw, float partialTicks,
                            PoseStack poseStack, MultiBufferSource buffer,
                            int packedLight, CallbackInfo ci) {
        Player player = Minecraft.getInstance().player;
        if (entity != player && (player.getData(HolyHellAttachments.VISION_SHADER)
                || player.hasEffect(HolyHellEffects.CONFUSION))) {
            ci.cancel();
        }
    }

    @Inject(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"))
    private void renderKnightedOverlay(T entity, float entityYaw, float partialTicks,
                                       PoseStack poseStack, MultiBufferSource buffer,
                                       int packedLight, CallbackInfo ci) {
        if (entity.getData(HolyHellAttachments.KNIGHTED_TIMER) <= 0) return;

        float f = entity.tickCount + partialTicks;
        VertexConsumer consumer = buffer.getBuffer(RenderType.energySwirl(
                this.getTextureLocation(entity), this.xOffset(f) % 1.0F, f * 0.01F % 1.0F));

        float pivotY = 1.501F - entity.getBbHeight() / entity.getScale() / 2.0F;

        poseStack.pushPose();
        poseStack.translate(0.0F, pivotY, 0.0F);
        poseStack.scale(1.2F * entity.getScale(), 1.2F * entity.getScale(), 1.2F * entity.getScale());
        poseStack.translate(0.0F, -pivotY, 0.0F);
        this.model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, -8355712);
        poseStack.popPose();
    }

    protected float xOffset(float tickCount) {
        return tickCount * 0.02F;
    }
}