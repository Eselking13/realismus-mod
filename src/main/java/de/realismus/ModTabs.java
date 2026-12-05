package de.realismus;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Realismus.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.realismus"))
                    .icon(() -> new ItemStack(ModBlocks.TAB_ITEMS.get(0).get()))
                    .displayItems((parameters, output) -> {
                        for (var item : ModBlocks.TAB_ITEMS) {
                            output.accept(item.get());
                        }
                    })
                    .build());
}
