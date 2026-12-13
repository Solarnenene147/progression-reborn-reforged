
package net.legacy.progression_reborn.sound;

import net.legacy.progression_reborn.ProgressionReborn;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class PRSounds {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(
                    ForgeRegistries.SOUND_EVENTS,
                    ProgressionReborn.MOD_ID
            );

    public static final RegistryObject<SoundEvent> ROSE_BLOCK_BREAK =
            register("block.rose_block.break");

    public static final RegistryObject<SoundEvent> ROSE_BLOCK_STEP =
            register("block.rose_block.step");

    public static final RegistryObject<SoundEvent> ROSE_BLOCK_PLACE =
            register("block.rose_block.place");

    public static final RegistryObject<SoundEvent> ROSE_BLOCK_HIT =
            register("block.rose_block.hit");

    public static final RegistryObject<SoundEvent> ROSE_BLOCK_FALL =
            register("block.rose_block.fall");

    public static final RegistryObject<SoundEvent> ROSE_LAMP_BREAK =
            register("block.rose_lamp.break");

    public static final RegistryObject<SoundEvent> ROSE_LAMP_STEP =
            register("block.rose_lamp.step");

    public static final RegistryObject<SoundEvent> ROSE_LAMP_PLACE =
            register("block.rose_lamp.place");

    public static final RegistryObject<SoundEvent> ROSE_LAMP_HIT =
            register("block.rose_lamp.hit");

    public static final RegistryObject<SoundEvent> ROSE_LAMP_FALL =
            register("block.rose_lamp.fall");

    public static final RegistryObject<SoundEvent> ROSE_DOOR_TOGGLE =
            register("block.rose_door.toggle");

    public static final RegistryObject<SoundEvent> ROSE_TRAPDOOR_TOGGLE =
            register("block.rose_trapdoor.toggle");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(
                name,
                () -> SoundEvent.createVariableRangeEvent(
                        ProgressionReborn.id(name)
                )
        );
    }

    public static void register(IEventBus modEventBus) {
        SOUND_EVENTS.register(modEventBus);
    }
}
