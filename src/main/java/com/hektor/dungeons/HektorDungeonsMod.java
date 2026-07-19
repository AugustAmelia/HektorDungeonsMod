package com.hektor.dungeons;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(HektorDungeonsMod.MODID)
public class HektorDungeonsMod {
    public static final String MODID = "hektordungeons";

    public HektorDungeonsMod(IEventBus modEventBus) {
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Initialization if needed
    }
}
