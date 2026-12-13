
package net.legacy.progression_reborn.registry;

import com.google.common.base.Suppliers;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

public enum PRTiers implements Tier {

    COPPER(
            BlockTags.NEEDS_STONE_TOOL,
            190,
            5.0F,
            1.0F,
            14,
            1,
            () -> Ingredient.of(Items.COPPER_INGOT)
    ),

    ROSE(
            BlockTags.NEEDS_IRON_TOOL,
            281,
            10.0F,
            2.0F,
            22,
            2,
            () -> Ingredient.of(PRItems.ROSE_INGOT.get())
    );

    private final int uses;
    private final float speed;
    private final float damage;
    private final int enchantmentValue;
    private final int level;
    private final Supplier<Ingredient> repairIngredient;

    PRTiers(
            net.minecraft.tags.TagKey<net.minecraft.world.level.block.Block> incorrectBlocksForDrops,
            int uses,
            float speed,
            float damage,
            int enchantmentValue,
            int level,
            Supplier<Ingredient> repairIngredient
    ) {
        this.uses = uses;
        this.speed = speed;
        this.damage = damage;
        this.enchantmentValue = enchantmentValue;
        this.level = level;
        this.repairIngredient = Suppliers.memoize(repairIngredient::get);
    }

    @Override
    public int getUses() {
        return uses;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return damage;
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    @Override
    public int getLevel() {
        return level;
    }
}
