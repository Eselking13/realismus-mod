package de.realismus;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Realismus.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Realismus.MODID);

    // Alles, was im Kreativ-Reiter "Realismus" auftauchen soll
    public static final List<DeferredItem<BlockItem>> TAB_ITEMS = new ArrayList<>();

    public static final DeferredBlock<AstBlock> AST = BLOCKS.registerBlock("ast", AstBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY));

    public static final DeferredBlock<BuschBlock> BUSCH = BLOCKS.registerBlock("busch", BuschBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .strength(0.2F)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY));

    static {
        // Neue Gesteinssorten (Name, Haerte, Widerstand, Kartenfarbe)
        registerRock("granit", 3.0F, 9.0F, MapColor.COLOR_PINK);
        registerRock("basalt", 3.5F, 10.0F, MapColor.COLOR_BLACK);
        registerRock("kalkstein", 1.5F, 6.0F, MapColor.SAND);
        registerRock("schiefer", 2.0F, 7.0F, MapColor.COLOR_GRAY);
        registerRock("marmor", 2.0F, 7.0F, MapColor.SNOW);

        tabItem("ast", AST);
        tabItem("busch", BUSCH);
    }

    private static BlockBehaviour.Properties rockProps(float hardness, float resistance, MapColor color) {
        return BlockBehaviour.Properties.of()
                .mapColor(color)
                .strength(hardness, resistance)
                .requiresCorrectToolForDrops()
                .sound(SoundType.STONE);
    }

    private static void registerRock(String name, float hardness, float resistance, MapColor color) {
        DeferredBlock<Block> block = BLOCKS.registerBlock(name, Block::new,
                rockProps(hardness, resistance, color));
        DeferredBlock<StairBlock> stairs = BLOCKS.registerBlock(name + "_stairs",
                props -> new StairBlock(block.get().defaultBlockState(), props),
                rockProps(hardness, resistance, color));
        DeferredBlock<SlabBlock> slab = BLOCKS.registerBlock(name + "_slab", SlabBlock::new,
                rockProps(hardness, resistance, color));
        DeferredBlock<VerticalSlabBlock> verticalSlab = BLOCKS.registerBlock(name + "_vertical_slab",
                VerticalSlabBlock::new, rockProps(hardness, resistance, color));

        tabItem(name, block);
        tabItem(name + "_stairs", stairs);
        tabItem(name + "_slab", slab);
        tabItem(name + "_vertical_slab", verticalSlab);
    }

    private static void tabItem(String name, DeferredBlock<? extends Block> block) {
        DeferredItem<BlockItem> item = ITEMS.registerSimpleBlockItem(name, block);
        TAB_ITEMS.add(item);
    }
}
