
package net.legacy.progression_reborn.enchantment;

import net.legacy.progression_reborn.ProgressionReborn;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEnchantments {

    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(
                    ForgeRegistries.ENCHANTMENTS,
                    ProgressionReborn.MOD_ID
            );

    public static final RegistryObject<Enchantment> REFORGE =
            ENCHANTMENTS.register("reforge", ReforgeEnchantment::new);

    public static void register(net.minecraftforge.eventbus.api.IEventBus eventBus) {
        ENCHANTMENTS.register(eventBus);
    }
}
