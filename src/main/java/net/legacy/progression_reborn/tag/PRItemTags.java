package net.legacy.progression_reborn.tag;

import net.legacy.progression_reborn.ProgressionReborn;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class PRItemTags {

    public static final TagKey<Item> STONE_PICKAXES =
            TagKey.create(Registries.ITEM, ProgressionReborn.id("stone_pickaxes"));
}