
package net.legacy.progression_reborn.registry;

import net.legacy.progression_reborn.ProgressionReborn;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public final class PRItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ProgressionReborn.MOD_ID);

    // ========================== Basic Items ==========================

    public static final RegistryObject<Item> RAW_COPPER_NUGGET =
            ITEMS.register("raw_copper_nugget", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_IRON_NUGGET =
            ITEMS.register("raw_iron_nugget", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_GOLD_NUGGET =
            ITEMS.register("raw_gold_nugget", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_ROSE_NUGGET =
            ITEMS.register("raw_rose_nugget", () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> COPPER_NUGGET =
            ITEMS.register("copper_nugget", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ROSE_NUGGET =
            ITEMS.register("rose_nugget", () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> DIAMOND_NUGGET =
            ITEMS.register("diamond_nugget", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_ROSE =
            ITEMS.register("raw_rose", () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> ROSE_INGOT =
            ITEMS.register("rose_ingot", () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> IRON_ALLOY =
            ITEMS.register("iron_alloy", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ROSE_ALLOY =
            ITEMS.register("rose_alloy", () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> IRON_UPGRADE_SMITHING_TEMPLATE =
            ITEMS.register("iron_upgrade_smithing_template",
                    PRItems::createIronUpgradeTemplate);

    public static final RegistryObject<Item> ROSE_UPGRADE_SMITHING_TEMPLATE =
            ITEMS.register("rose_upgrade_smithing_template",
                    PRItems::createRoseUpgradeTemplate);

    public static final RegistryObject<Item> ENCHANTED_GOLDEN_CARROT =
            ITEMS.register("enchanted_golden_carrot",
                    () -> new Item(new Item.Properties()
                            .rarity(Rarity.EPIC)
                            .food(PRFoods.ENCHANTED_GOLDEN_CARROT)));

    // ========================== Tools ==========================

    public static final RegistryObject<Item> COPPER_SWORD =
            ITEMS.register("copper_sword",
                    () -> new SwordItem(PRTiers.COPPER, 3, -2.4F,
                            new Item.Properties().durability(190)));

    public static final RegistryObject<Item> COPPER_PICKAXE =
            ITEMS.register("copper_pickaxe",
                    () -> new PickaxeItem(PRTiers.COPPER, 1, -2.8F,
                            new Item.Properties().durability(190)));

    public static final RegistryObject<Item> COPPER_AXE =
            ITEMS.register("copper_axe",
                    () -> new AxeItem(PRTiers.COPPER, 6, -3.1F,
                            new Item.Properties().durability(190)));

    public static final RegistryObject<Item> COPPER_SHOVEL =
            ITEMS.register("copper_shovel",
                    () -> new ShovelItem(PRTiers.COPPER, 1.5F, -3.0F,
                            new Item.Properties().durability(190)));

    public static final RegistryObject<Item> COPPER_HOE =
            ITEMS.register("copper_hoe",
                    () -> new HoeItem(PRTiers.COPPER, -2, -1.0F,
                            new Item.Properties().durability(190)));

    public static final RegistryObject<Item> ROSE_SWORD =
            ITEMS.register("rose_sword",
                    () -> new SwordItem(PRTiers.ROSE, 3, -2.4F,
                            new Item.Properties().durability(281).fireResistant()));

    public static final RegistryObject<Item> ROSE_PICKAXE =
            ITEMS.register("rose_pickaxe",
                    () -> new PickaxeItem(PRTiers.ROSE, 1, -2.8F,
                            new Item.Properties().durability(281).fireResistant()));

    public static final RegistryObject<Item> ROSE_AXE =
            ITEMS.register("rose_axe",
                    () -> new AxeItem(PRTiers.ROSE, 6, -3.1F,
                            new Item.Properties().durability(281).fireResistant()));

    public static final RegistryObject<Item> ROSE_SHOVEL =
            ITEMS.register("rose_shovel",
                    () -> new ShovelItem(PRTiers.ROSE, 1.5F, -3.0F,
                            new Item.Properties().durability(281).fireResistant()));

    public static final RegistryObject<Item> ROSE_HOE =
            ITEMS.register("rose_hoe",
                    () -> new HoeItem(PRTiers.ROSE, -2, -1.0F,
                            new Item.Properties().durability(281).fireResistant()));

    // ========================== Armor ==========================

    public static final RegistryObject<Item> COPPER_HELMET =
            ITEMS.register("copper_helmet",
                    () -> new ArmorItem(PRArmorMaterials.COPPER, ArmorItem.Type.HELMET,
                            new Item.Properties().durability(165)));

    public static final RegistryObject<Item> COPPER_CHESTPLATE =
            ITEMS.register("copper_chestplate",
                    () -> new ArmorItem(PRArmorMaterials.COPPER, ArmorItem.Type.CHESTPLATE,
                            new Item.Properties().durability(240)));

    public static final RegistryObject<Item> COPPER_LEGGINGS =
            ITEMS.register("copper_leggings",
                    () -> new ArmorItem(PRArmorMaterials.COPPER, ArmorItem.Type.LEGGINGS,
                            new Item.Properties().durability(225)));

    public static final RegistryObject<Item> COPPER_BOOTS =
            ITEMS.register("copper_boots",
                    () -> new ArmorItem(PRArmorMaterials.COPPER, ArmorItem.Type.BOOTS,
                            new Item.Properties().durability(195)));

    public static final RegistryObject<Item> ROSE_HELMET =
            ITEMS.register("rose_helmet",
                    () -> new ArmorItem(PRArmorMaterials.ROSE, ArmorItem.Type.HELMET,
                            new Item.Properties().durability(231).fireResistant()));

    public static final RegistryObject<Item> ROSE_CHESTPLATE =
            ITEMS.register("rose_chestplate",
                    () -> new ArmorItem(PRArmorMaterials.ROSE, ArmorItem.Type.CHESTPLATE,
                            new Item.Properties().durability(336).fireResistant()));

    public static final RegistryObject<Item> ROSE_LEGGINGS =
            ITEMS.register("rose_leggings",
                    () -> new ArmorItem(PRArmorMaterials.ROSE, ArmorItem.Type.LEGGINGS,
                            new Item.Properties().durability(315).fireResistant()));

    public static final RegistryObject<Item> ROSE_BOOTS =
            ITEMS.register("rose_boots",
                    () -> new ArmorItem(PRArmorMaterials.ROSE, ArmorItem.Type.BOOTS,
                            new Item.Properties().durability(273).fireResistant()));

    // ========================== Horse Armor ==========================

    public static final RegistryObject<Item> COPPER_HORSE_ARMOR =
            ITEMS.register("copper_horse_armor",
                    () -> new HorseArmorItem(5, "copper",
                            new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> ROSE_HORSE_ARMOR =
            ITEMS.register("rose_horse_armor",
                    () -> new HorseArmorItem(9, "rose",
                            new Item.Properties().stacksTo(1).fireResistant()));

    public static final RegistryObject<Item> NETHERITE_HORSE_ARMOR =
            ITEMS.register("netherite_horse_armor",
                    () -> new HorseArmorItem(11, "netherite",
                            new Item.Properties().stacksTo(1).fireResistant()));

    // ========================== Registration ==========================

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        modEventBus.addListener(PRItems::addCreative);
    }

    // ========================== Creative Tabs ==========================

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {

        // Combat - Armor
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(COPPER_HELMET);
            event.accept(COPPER_CHESTPLATE);
            event.accept(COPPER_LEGGINGS);
            event.accept(COPPER_BOOTS);

            event.accept(ROSE_HELMET);
            event.accept(ROSE_CHESTPLATE);
            event.accept(ROSE_LEGGINGS);
            event.accept(ROSE_BOOTS);

            event.accept(COPPER_HORSE_ARMOR);
            event.accept(ROSE_HORSE_ARMOR);
            event.accept(NETHERITE_HORSE_ARMOR);

            event.accept(COPPER_SWORD);
            event.accept(COPPER_AXE);
            event.accept(ROSE_SWORD);
            event.accept(ROSE_AXE);
        }

        // Tools and Utilities
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(COPPER_SHOVEL);
            event.accept(COPPER_PICKAXE);
            event.accept(COPPER_AXE);
            event.accept(COPPER_HOE);

            event.accept(ROSE_SHOVEL);
            event.accept(ROSE_PICKAXE);
            event.accept(ROSE_AXE);
            event.accept(ROSE_HOE);
        }

        // Food
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ENCHANTED_GOLDEN_CARROT);
        }

        // Ingredients
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(RAW_IRON_NUGGET);
            event.accept(RAW_COPPER_NUGGET);
            event.accept(RAW_GOLD_NUGGET);
            event.accept(RAW_ROSE_NUGGET);
            event.accept(RAW_ROSE);

            event.accept(COPPER_NUGGET);
            event.accept(ROSE_NUGGET);
            event.accept(DIAMOND_NUGGET);

            event.accept(IRON_ALLOY);
            event.accept(ROSE_INGOT);
            event.accept(ROSE_ALLOY);

            event.accept(IRON_UPGRADE_SMITHING_TEMPLATE);
            event.accept(ROSE_UPGRADE_SMITHING_TEMPLATE);
        }
    }

    // ====================== Smithing Templates ======================

    private static SmithingTemplateItem createIronUpgradeTemplate() {
        return new SmithingTemplateItem(
                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.iron_upgrade.applies_to")))
                        .withStyle(ChatFormatting.BLUE),

                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.iron_upgrade.ingredients")))
                        .withStyle(ChatFormatting.BLUE),

                Component.translatable(Util.makeDescriptionId("upgrade",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.iron_upgrade")))
                        .withStyle(ChatFormatting.GRAY),

                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.iron_upgrade.base_slot_description"))),

                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.iron_upgrade.additions_slot_description"))),

                createBaseSlotIcons(),
                createMaterialSlotIcons()
        );
    }

    private static SmithingTemplateItem createRoseUpgradeTemplate() {
        return new SmithingTemplateItem(
                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.rose_upgrade.applies_to")))
                        .withStyle(ChatFormatting.BLUE),

                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.rose_upgrade.ingredients")))
                        .withStyle(ChatFormatting.BLUE),

                Component.translatable(Util.makeDescriptionId("upgrade",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.rose_upgrade")))
                        .withStyle(ChatFormatting.GRAY),

                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.rose_upgrade.base_slot_description"))),

                Component.translatable(Util.makeDescriptionId("item",
                        new ResourceLocation(ProgressionReborn.MOD_ID,
                                "smithing_template.rose_upgrade.additions_slot_description"))),

                createBaseSlotIcons(),
                createMaterialSlotIcons()
        );
    }

    private static List<ResourceLocation> createBaseSlotIcons() {
        return List.of(
                new ResourceLocation("item/empty_armor_slot_helmet"),
                new ResourceLocation("item/empty_armor_slot_chestplate"),
                new ResourceLocation("item/empty_armor_slot_leggings"),
                new ResourceLocation("item/empty_armor_slot_boots"),
                new ResourceLocation("item/empty_slot_sword"),
                new ResourceLocation("item/empty_slot_pickaxe"),
                new ResourceLocation("item/empty_slot_axe"),
                new ResourceLocation("item/empty_slot_hoe"),
                new ResourceLocation("item/empty_slot_shovel")
        );
    }

    private static List<ResourceLocation> createMaterialSlotIcons() {
        return List.of(
                new ResourceLocation("item/empty_slot_ingot"),
                new ResourceLocation("item/empty_slot_redstone_dust"),
                new ResourceLocation("item/empty_slot_lapis_lazuli"),
                new ResourceLocation("item/empty_slot_quartz"),
                new ResourceLocation("item/empty_slot_emerald"),
                new ResourceLocation("item/empty_slot_diamond"),
                new ResourceLocation("item/empty_slot_amethyst_shard")
        );
    }
}
