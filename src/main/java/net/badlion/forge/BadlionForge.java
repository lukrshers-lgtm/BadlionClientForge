package net.badlion.forge;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

/**
 * Entry point for the independent Badlion-style Forge 1.8.9 project.
 *
 * This is a clean Forge mod foundation. Recovered client code and assets
 * are not copied into this project automatically.
 */
@Mod(
    modid = BadlionForge.MODID,
    name = BadlionForge.NAME,
    version = BadlionForge.VERSION,
    acceptedMinecraftVersions = "[1.8.9]"
)
public final class BadlionForge {
    public static final String MODID = "badlionforge";
    public static final String NAME = "Badlion Client Forge";
    public static final String VERSION = "0.1.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // Register configuration and resource setup here.
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }
}
