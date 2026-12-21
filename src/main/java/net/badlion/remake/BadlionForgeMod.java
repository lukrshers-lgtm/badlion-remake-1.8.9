package net.badlion.remake;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

/**
 * Forge 1.8.9 entry point for the Badlion-style client remake.
 *
 * The original client classes are kept separate until their dependencies
 * and compatibility with Forge have been verified.
 */
@Mod(
    modid = BadlionForgeMod.MODID,
    name = BadlionForgeMod.NAME,
    version = BadlionForgeMod.VERSION,
    clientSideOnly = true,
    acceptedMinecraftVersions = "[1.8.9]"
)
public class BadlionForgeMod {
    public static final String MODID = "badlionremake";
    public static final String NAME = "Badlion Forge Remake";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        // Client features and screens will be registered here as they are ported.
    }
}
