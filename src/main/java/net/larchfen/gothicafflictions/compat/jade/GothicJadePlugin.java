package net.larchfen.gothicafflictions.compat.jade;

import net.larchfen.gothicafflictions.block.custom.GarlicCropBlock;
import net.larchfen.gothicafflictions.compat.jade.provider.block.ColumnComponentProvider;
import net.larchfen.gothicafflictions.compat.jade.provider.block.GarlicCropComponentProvider;
import net.minecraft.world.level.block.Block;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public final class GothicJadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(
                ColumnComponentProvider.INSTANCE,
                Block.class
        );

        registration.registerBlockComponent(
                GarlicCropComponentProvider.INSTANCE,
                GarlicCropBlock.class
        );

        registration.markAsClientFeature(
                ColumnComponentProvider.INSTANCE.getUid()
        );

        registration.markAsClientFeature(
                GarlicCropComponentProvider.INSTANCE.getUid()
        );
    }
}