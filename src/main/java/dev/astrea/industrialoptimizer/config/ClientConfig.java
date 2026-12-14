package dev.astrea.industrialoptimizer.config;

import net.minecraftforge.common.ForgeConfigSpec;

/** Client-only options. No value in this class is read by server simulation code. */
public final class ClientConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue SUPPRESS_PARTICLES;
    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.push("rendering");
        SUPPRESS_PARTICLES = BUILDER
                .comment(
                        "Suppresses client-side particle effects before they are retained by the particle engine.",
                        "This changes visuals only; it does not change blocks, items, machine logic, or server state.",
                        "Disabled by default. Some visual feedback will disappear while enabled."
                )
                .define("suppressParticles", false);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private ClientConfig() {
    }
}
