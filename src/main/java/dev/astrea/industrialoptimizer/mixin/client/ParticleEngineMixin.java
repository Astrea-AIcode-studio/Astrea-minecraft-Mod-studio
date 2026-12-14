package dev.astrea.industrialoptimizer.mixin.client;

import dev.astrea.industrialoptimizer.config.ClientConfig;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Client-only visual optimization. Cancelling here keeps cosmetic particles
 * out of the engine's retained/ticked/rendered queues and never touches the
 * logical server or a block entity's processing path.
 */
@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    @Inject(
            method = "add(Lnet/minecraft/client/particle/Particle;)V",
            at = @At("HEAD"),
            cancellable = true,
            require = 1
    )
    private void industryoptimizer$suppressCosmeticParticle(Particle particle, CallbackInfo callbackInfo) {
        if (ClientConfig.SUPPRESS_PARTICLES.get()) {
            callbackInfo.cancel();
        }
    }
}
