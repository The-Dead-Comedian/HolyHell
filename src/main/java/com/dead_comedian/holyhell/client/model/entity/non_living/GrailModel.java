package com.dead_comedian.holyhell.client.model.entity.non_living;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.dead_comedian.holyhell.server.entity.non_living.Grail;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class GrailModel<T extends Grail> extends HierarchicalModel<T> {
	private final ModelPart holy_grail_3d_0;

	public GrailModel(ModelPart root) {
		this.holy_grail_3d_0 = root.getChild("holy_grail_3d_0");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition holy_grail_3d_0 = partdefinition.addOrReplaceChild("holy_grail_3d_0", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition holy_grail_3d_0_r1 = holy_grail_3d_0.addOrReplaceChild("holy_grail_3d_0_r1", CubeListBuilder.create().texOffs(12, 38).addBox(-16.0F, 13.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(4, 38).addBox(-15.0F, 12.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 17).addBox(-2.0F, 12.0F, 0.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 37).addBox(-14.0F, 11.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 20).addBox(-7.0F, 11.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 22).addBox(-3.0F, 11.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 3).addBox(-4.0F, 10.0F, 0.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 33).addBox(-5.0F, 9.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 9).addBox(-17.0F, 8.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 37).addBox(-16.0F, 7.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 7).addBox(-4.0F, 7.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 0).addBox(-4.0F, 5.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(8, 26).addBox(-6.0F, 3.0F, 0.0F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 32).addBox(-5.0F, 2.0F, 0.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 38).addBox(-3.0F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(4, 11).addBox(-11.0F, 1.0F, 0.0F, 2.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(8, 37).addBox(-4.0F, 1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 0).addBox(-12.0F, 0.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 17).addBox(-9.0F, 0.0F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 33).addBox(-3.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 13).addBox(-13.0F, -1.0F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 0).addBox(-8.0F, -1.0F, 0.0F, 2.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 18).addBox(-29.0F, -2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 16).addBox(-22.0F, -2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(22, 19).addBox(-14.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 36).addBox(-32.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 5).addBox(-23.0F, -3.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(18, 19).addBox(-15.0F, -3.0F, 0.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 28).addBox(-31.0F, -4.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 27).addBox(-16.0F, -4.0F, 0.0F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(22, 32).addBox(-30.0F, -5.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 28).addBox(-17.0F, -5.0F, 0.0F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 0).addBox(-18.0F, -6.0F, 0.0F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 27).addBox(-19.0F, -7.0F, 0.0F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 19).addBox(-29.0F, -9.0F, 0.0F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 14).addBox(-31.0F, -11.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 14).addBox(-30.0F, -11.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 12).addBox(-19.0F, -12.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(4, 0).addBox(-25.0F, -13.0F, 0.0F, 4.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 3).addBox(-19.0F, -13.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(4, 26).addBox(-26.0F, -14.0F, 0.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 11).addBox(-21.0F, -14.0F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 0).addBox(-27.0F, -15.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-20.0F, -15.0F, 0.0F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(18, 13).addBox(-32.0F, -16.0F, 0.0F, 5.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 10).addBox(-19.0F, -16.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -24.0F, 0.0F, 0.0F, 0.0F, -2.0071F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}


    @Override
    public ModelPart root() {
        return holy_grail_3d_0;
    }

    @Override
    public void setupAnim(T t, float v, float v1, float v2, float v3, float v4) {

    }
}