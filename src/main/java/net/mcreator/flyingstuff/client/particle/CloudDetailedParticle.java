package net.mcreator.flyingstuff.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.api.distmarker.Dist;
public class CloudDetailedParticle extends SingleQuadParticle {
   private final SpriteSet spriteSet;

   public static CloudDetailedParticle.CloudDetailedParticleProvider provider(SpriteSet spriteSet) {
      return new CloudDetailedParticle.CloudDetailedParticleProvider(spriteSet);
   }

   protected CloudDetailedParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
      super(world, x, y, z, spriteSet.first());
      this.spriteSet = spriteSet;
      this.setSize(4.0F, 4.0F);
      this.quadSize *= 9.0F;
      this.lifetime = Math.max(1, 406 + (this.random.nextInt(360) - 180));
      this.gravity = 0.0F;
      this.hasPhysics = false;
      this.xd = vx * 0.02;
      this.yd = vy * 0.02;
      this.zd = vz * 0.02;
      this.setSprite(spriteSet.get(this.random));
   }

   public SingleQuadParticle.Layer getLayer() {
      return SingleQuadParticle.Layer.TRANSLUCENT;
   }

   public void tick() {
      super.tick();
   }

   public static class CloudDetailedParticleProvider implements ParticleProvider<SimpleParticleType> {
      private final SpriteSet spriteSet;

      public CloudDetailedParticleProvider(SpriteSet spriteSet) {
         this.spriteSet = spriteSet;
      }

      public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, net.minecraft.util.RandomSource random) {
         return new CloudDetailedParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
      }
   }
}
