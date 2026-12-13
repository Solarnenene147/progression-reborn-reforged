
package net.legacy.progression_reborn;

import net.legacy.progression_reborn.config.PRConfig;
import net.legacy.progression_reborn.registry.PRBlocks;
import net.legacy.progression_reborn.registry.PRItems;
import net.legacy.progression_reborn.sound.PRSounds;
import net.legacy.progression_reborn.enchantment.ModEnchantments;

import net.minecraft.resources.ResourceLocation;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ProgressionReborn.MOD_ID)
public class ProgressionReborn {

    public static final String MOD_ID = "progression_reborn";

    public ProgressionReborn() {
        IEventBus modEventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        ModLoadingContext.get().registerConfig(
                ModConfig.Type.COMMON,
                PRConfig.SPEC
        );

        PRItems.register(modEventBus);
        PRSounds.register(modEventBus);
        PRBlocks.register(modEventBus);
        ModEnchantments.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }

    
}
