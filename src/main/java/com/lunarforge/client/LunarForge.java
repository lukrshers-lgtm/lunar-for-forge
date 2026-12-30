package com.lunarforge.client;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
@Mod(modid = LunarForge.MODID, name = "LunarForge", version = "0.2.0", acceptedMinecraftVersions = "[1.8.9]", clientSideOnly = true)
public final class LunarForge {
    public static final String MODID = "lunarforge";
    @Mod.EventHandler public void init(FMLInitializationEvent event) { MinecraftForge.EVENT_BUS.register(new GuiHooks()); }
}
