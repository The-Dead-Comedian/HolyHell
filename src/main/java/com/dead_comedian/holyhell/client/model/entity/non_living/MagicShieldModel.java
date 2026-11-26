package com.dead_comedian.holyhell.client.model.entity.non_living;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.dead_comedian.holyhell.server.entity.non_living.MagicShield;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class MagicShieldModel<T extends MagicShield> extends HierarchicalModel<T> {
    private final ModelPart magic_shield;

    public MagicShieldModel(ModelPart root) {
        this.magic_shield = root.getChild("magic_shield");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition magic_shield = partdefinition.addOrReplaceChild("magic_shield", CubeListBuilder.create().texOffs(16, 0).addBox(3.0F, 2.0F, 0.0F, 6.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 16).addBox(-9.0F, 2.0F, 0.0F, 6.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -14.0F, 0.0F, 6.0F, 29.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 31).addBox(3.0F, -6.0F, 0.0F, 5.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(-8.0F, -6.0F, 0.0F, 5.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 10).addBox(3.0F, -9.0F, 0.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(14, 32).addBox(-7.0F, -9.0F, 0.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 18).addBox(3.0F, -11.0F, 0.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 22).addBox(-6.0F, -11.0F, 0.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(26, 32).addBox(3.0F, -13.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 26).addBox(-5.0F, -13.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(34, 33).addBox(3.0F, -14.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(26, 36).addBox(-4.0F, -14.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 15).addBox(-2.0F, -15.0F, 0.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(34, 30).addBox(-1.0F, -16.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        magic_shield.xScale= 0.8F;
        magic_shield.yScale= 0.8F;
        magic_shield.zScale= 0.8F;
    }

    @Override
    public ModelPart root() {
        return magic_shield;
    }
}