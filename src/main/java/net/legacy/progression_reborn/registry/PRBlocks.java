
package net.legacy.progression_reborn.registry;

import net.legacy.progression_reborn.ProgressionReborn;
import net.legacy.progression_reborn.sound.PRBlockSounds;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class PRBlocks {

    // =========================================================
    // REGISTERS
    // =========================================================

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ProgressionReborn.MOD_ID);

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ProgressionReborn.MOD_ID);

    // =========================================================
    // BLOCK REGISTRATION HELPER
    // =========================================================

    private static <T extends Block> RegistryObject<T> registerBlock(
            String name,
            Supplier<T> blockSupplier
    ) {
        RegistryObject<T> block = BLOCKS.register(name, blockSupplier);

        ITEMS.register(name, () ->
                new BlockItem(block.get(), new Item.Properties())
        );

        return block;
    }

    // =========================================================
    // BUILDING BLOCKS
    // =========================================================

    public static final RegistryObject<Block> COPPER_BLOCK =
            registerBlock("copper_block", () ->
                    new Block(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_ORANGE)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(3.0F, 6.0F)
                                    .sound(SoundType.COPPER)
                    )
            );

    public static final RegistryObject<Block> ROSE_BLOCK =
            registerBlock("rose_block", () ->
                    new Block(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_MAGENTA)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(5.0F, 6.0F)
                                    .sound(PRBlockSounds.ROSE_BLOCK)
                    )
            );

    public static final RegistryObject<Block> POLISHED_ROSE =
            registerBlock("polished_rose", () ->
                    new Block(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_MAGENTA)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(5.0F, 6.0F)
                                    .sound(PRBlockSounds.ROSE_BLOCK)
                    )
            );

    public static final RegistryObject<Block> POLISHED_CUT_ROSE =
            registerBlock("polished_cut_rose", () ->
                    new Block(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_MAGENTA)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(5.0F, 6.0F)
                                    .sound(PRBlockSounds.ROSE_BLOCK)
                    )
            );

    public static final RegistryObject<StairBlock> POLISHED_CUT_ROSE_STAIRS =
            registerBlock("polished_cut_rose_stairs", () ->
                    new StairBlock(
                            POLISHED_CUT_ROSE.get().defaultBlockState(),
                            BlockBehaviour.Properties.copy(POLISHED_CUT_ROSE.get())
                    )
            );

    public static final RegistryObject<SlabBlock> POLISHED_CUT_ROSE_SLAB =
            registerBlock("polished_cut_rose_slab", () ->
                    new SlabBlock(
                            BlockBehaviour.Properties.copy(POLISHED_CUT_ROSE.get())
                    )
            );

    public static final RegistryObject<DoorBlock> ROSE_DOOR =
            registerBlock("rose_door", () ->
                    new DoorBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_MAGENTA)
                                    .strength(5.0F)
                                    .noOcclusion()
                                    .pushReaction(PushReaction.DESTROY)
                                    .requiresCorrectToolForDrops(),
                            PRBlockSetType.ROSE
                    )
            );

    public static final RegistryObject<TrapDoorBlock> ROSE_TRAPDOOR =
            registerBlock("rose_trapdoor", () ->
                    new TrapDoorBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_MAGENTA)
                                    .strength(5.0F)
                                    .noOcclusion()
                                    .isValidSpawn((state, level, pos, entityType) -> false)
                                    .requiresCorrectToolForDrops(),
                            PRBlockSetType.ROSE
                    )
            );

    public static final RegistryObject<Block> ROSE_LAMP =
            registerBlock("rose_lamp", () ->
                    new Block(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_CYAN)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel(blockState -> 15)
                                    .sound(PRBlockSounds.ROSE_LAMP)
                    )
            );

    // =========================================================
    // NATURAL BLOCKS
    // =========================================================

    public static final RegistryObject<Block> BLACKSTONE_QUARTZ_ORE =
            registerBlock("blackstone_quartz_ore", () ->
                    new Block(
                            BlockBehaviour.Properties.copy(Blocks.GILDED_BLACKSTONE)
                    )
            );

    public static final RegistryObject<Block> BLACKSTONE_GOLD_ORE =
            registerBlock("blackstone_gold_ore", () ->
                    new Block(
                            BlockBehaviour.Properties.copy(Blocks.GILDED_BLACKSTONE)
                    )
            );

    public static final RegistryObject<Block> NETHER_ROSE_ORE =
            registerBlock("nether_rose_ore", () ->
                    new Block(
                            BlockBehaviour.Properties.copy(Blocks.NETHER_GOLD_ORE)
                    )
            );

    public static final RegistryObject<Block> BLACKSTONE_ROSE_ORE =
            registerBlock("blackstone_rose_ore", () ->
                    new Block(
                            BlockBehaviour.Properties.copy(Blocks.GILDED_BLACKSTONE)
                    )
            );

    public static final RegistryObject<Block> RAW_ROSE_BLOCK =
            registerBlock("raw_rose_block", () ->
                    new Block(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.COLOR_PURPLE)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(5.0F, 6.0F)
                    )
            );

    // =========================================================
    // CREATIVE TABS
    // =========================================================

    private static void addAfter(
        BuildCreativeModeTabContentsEvent event,
        ItemLike comparedItem,
        ItemLike newItem
    ) {
        event.getEntries().putAfter(
                new ItemStack(comparedItem),
                new ItemStack(newItem),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {

        // Building Blocks

        if (event.getTabKey().equals(CreativeModeTabs.BUILDING_BLOCKS)) {

            addAfter(event, Blocks.AMETHYST_BLOCK, COPPER_BLOCK.get());

            addAfter(event, Blocks.WAXED_OXIDIZED_COPPER, ROSE_BLOCK.get());
            addAfter(event, ROSE_BLOCK.get(), POLISHED_ROSE.get());
            addAfter(event, POLISHED_ROSE.get(), POLISHED_CUT_ROSE.get());
            addAfter(event, POLISHED_CUT_ROSE.get(), POLISHED_CUT_ROSE_STAIRS.get());
            addAfter(event, POLISHED_CUT_ROSE_STAIRS.get(), POLISHED_CUT_ROSE_SLAB.get());
            addAfter(event, POLISHED_CUT_ROSE_SLAB.get(), ROSE_DOOR.get());
            addAfter(event, ROSE_DOOR.get(), ROSE_TRAPDOOR.get());
            addAfter(event, ROSE_TRAPDOOR.get(), ROSE_LAMP.get());
        }

        // Natural Blocks

        if (event.getTabKey().equals(CreativeModeTabs.NATURAL_BLOCKS)) {

            addAfter(event, Blocks.NETHER_QUARTZ_ORE, BLACKSTONE_QUARTZ_ORE.get());
            addAfter(event, Blocks.NETHER_GOLD_ORE, BLACKSTONE_GOLD_ORE.get());
            addAfter(event, BLACKSTONE_GOLD_ORE.get(), NETHER_ROSE_ORE.get());
            addAfter(event, NETHER_ROSE_ORE.get(), BLACKSTONE_ROSE_ORE.get());

            addAfter(event, Blocks.RAW_GOLD_BLOCK, RAW_ROSE_BLOCK.get());
        }

        // Functional Blocks

        if (event.getTabKey().equals(CreativeModeTabs.FUNCTIONAL_BLOCKS)) {

            addAfter(event, Blocks.WAXED_OXIDIZED_COPPER, ROSE_LAMP.get());
        }
    }

    // =========================================================
    // REGISTER
    // =========================================================

    public static void register(IEventBus modEventBus) {

        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);

        modEventBus.addListener(PRBlocks::addCreative);
    }
}
