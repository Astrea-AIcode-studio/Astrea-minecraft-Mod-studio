package dev.astrea.industrialoptimizer;

import dev.astrea.industrialoptimizer.config.ClientConfig;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Common Forge entry point. No machine, block-entity, inventory, or server tick
 * behavior is registered here; optimization hooks are client-only.
 */
@Mod(IndustrialOptimizer.MOD_ID)
public final class IndustrialOptimizer {
    public static final String MOD_ID = "industryoptimizer";

    public IndustrialOptimizer(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
    }
}
