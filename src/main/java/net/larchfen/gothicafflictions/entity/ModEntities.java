package net.larchfen.gothicafflictions.entity;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.entity.custom.WerewolfEntity;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, GothicAfflictions.MOD_ID);

    public static final Supplier<EntityType<WerewolfEntity>> WEREWOLF =
            ENTITY_TYPES.register("werewolf", () -> EntityType.Builder.of(WerewolfEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 1.9f).build("werewolf"));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
        ModLogger.REGISTRY.debug("Attached entity types registry ({} entries)", ENTITY_TYPES.getEntries().size());
    }
}
