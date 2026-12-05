package de.realismus;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Realismus.MODID)
public class Realismus {
    public static final String MODID = "realismus";

    public Realismus(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlocks.ITEMS.register(modEventBus);
        ModTabs.TABS.register(modEventBus);
    }
}
