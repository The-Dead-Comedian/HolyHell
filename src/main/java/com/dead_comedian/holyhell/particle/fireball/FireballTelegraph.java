package com.dead_comedian.holyhell.particle.fireball;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.function.Consumer;

public class FireballTelegraph extends TextureSheetParticle {
    private final SpriteSet spriteProvider;

    private static final Vector3f field_38334 = (new Vector3f(0.5F, 0.5F, 0.5F)).normalize();
    private static final Vector3f field_38335 = new Vector3f(-1.0F, -1.0F, 0.0F);

    FireballTelegraph(ClientLevel world, double x, double y, double z, SpriteSet spriteProvider) {
        super(world, x, y, z);
        this.spriteProvider = spriteProvider;
        this.lifetime = 1;
        quadSize = 1f;
        this.alpha = 1.0f;

        this.setSpriteFromAge(spriteProvider);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(spriteProvider);
    }

    @Override
    protected int getLightColor(float f) {

        return 240;
    }




    @Override
    public void render(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        this.buildGeometry(vertexConsumer, camera, tickDelta, (quaternion) -> {
            quaternion.mul((new Quaternionf()).rotationX((float) Math.toRadians(90)));
        });
        this.buildGeometry(vertexConsumer, camera, tickDelta, (quaternion) -> {
            quaternion.mul((new Quaternionf()).rotationX((float) Math.toRadians(-90)));
        });




    }


    private void vertex(VertexConsumer vertexConsumer, Vector3f pos, float u, float v, int light) {
        vertexConsumer.addVertex((float) pos.x(), (float) pos.y(), (float) pos.z()).setUv(u, v).setColor(this.rCol, this.gCol, this.bCol, this.alpha).setUv2(light, light);
    }

    public void buildGeometry(VertexConsumer vertexConsumer, Camera camera, float tickDelta, Consumer<Quaternionf> rotator) {
        Vec3 vec3d = camera.getPosition();
        float f = (float) (Mth.lerp((double) tickDelta, this.xo, this.x) - vec3d.x());
        float g = (float) (Mth.lerp((double) tickDelta, this.yo, this.y) - vec3d.y());
        float h = (float) (Mth.lerp((double) tickDelta, this.zo, this.z) - vec3d.z());
        Quaternionf quaternionf = (new Quaternionf()).setAngleAxis(0.0F, field_38334.x(), field_38334.y(), field_38334.z());
        rotator.accept(quaternionf);
        quaternionf.transform(field_38335);
        Vector3f[] vector3fs = new Vector3f[]{new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, 1.0F, 0.0F), new Vector3f(1.0F, 1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F)};
        float i = this.getQuadSize(tickDelta);

        int j;
        for (j = 0; j < 4; ++j) {
            Vector3f vector3f = vector3fs[j];
            vector3f.rotate(quaternionf);
            vector3f.mul(i);
            vector3f.add(f, g, h);
        }

        j = this.getLightColor(tickDelta);
        this.vertex(vertexConsumer, vector3fs[0], this.getU1(), this.getV1(), j);
        this.vertex(vertexConsumer, vector3fs[1], this.getU1(), this.getV0(), j);
        this.vertex(vertexConsumer, vector3fs[2], this.getU0(), this.getV0(), j);
        this.vertex(vertexConsumer, vector3fs[3], this.getU0(), this.getV1(), j);
    }

    public record Provider(SpriteSet spriteProvider) implements ParticleProvider<SimpleParticleType> {

        @Override
        public Particle createParticle(SimpleParticleType defaultParticleType, ClientLevel clientWorld, double d, double e, double f, double g, double h, double i) {

            return new FireballTelegraph(clientWorld, d, e, f, this.spriteProvider);
        }
    }
}
