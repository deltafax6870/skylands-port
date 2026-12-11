package net.mcreator.flyingstuff.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.api.distmarker.Dist;
public class CloudBarrier4Particle extends SingleQuadParticle {
   private final SpriteSet spriteSet;

   public static CloudBarrier4Particle.CloudBarrier4ParticleProvider provider(SpriteSet spriteSet) {
      return new CloudBarrier4Particle.CloudBarrier4ParticleProvider(spriteSet);
   }

   protected CloudBarrier4Particle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
      super(world, x, y, z, spriteSet.first());
      this.spriteSet = spriteSet;
      this.setSize(64.0F, 64.0F);
      this.quadSize *= 192.0F;
      this.lifetime = Math.max(1, 220 + (this.random.nextInt(40) - 20));
      this.gravity = 0.0F;
      this.hasPhysics = false;
      this.xd = vx * 1.0;
      this.yd = vy * 1.0;
      this.zd = vz * 1.0;
      this.setSprite(spriteSet.get(this.random));
   }

   public SingleQuadParticle.Layer getLayer() {
      return SingleQuadParticle.Layer.TRANSLUCENT;
   }

   public void tick() {
      super.tick();
   }

   public static class CloudBarrier4ParticleProvider implements ParticleProvider<SimpleParticleType> {
      private final SpriteSet spriteSet;

      public CloudBarrier4ParticleProvider(SpriteSet spriteSet) {
         this.spriteSet = spriteSet;
      }

      public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, net.minecraft.util.RandomSource random) {
         return new CloudBarrier4Particle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
      }
   }
}
