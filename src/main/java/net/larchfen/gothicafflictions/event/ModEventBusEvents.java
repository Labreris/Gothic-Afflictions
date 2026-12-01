package net.larchfen.gothicafflictions.event;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.entity.ModEntities;
import net.larchfen.gothicafflictions.entity.client.WerewolfModel;
import net.larchfen.gothicafflictions.entity.custom.WerewolfEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = GothicAfflictions.MOD_ID)

class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(WerewolfModel.LAYER_LOCATION, WerewolfModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.WEREWOLF.get(), WerewolfEntity.createAttributes().build());
    }
}
