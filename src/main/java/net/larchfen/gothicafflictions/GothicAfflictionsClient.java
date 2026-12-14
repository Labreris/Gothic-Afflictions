package net.larchfen.gothicafflictions;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/** Client-only entry point; registers the in-game configuration screen under Mods > Gothic Afflictions > Config. */
@Mod(value = GothicAfflictions.MOD_ID, dist = Dist.CLIENT)
public final class GothicAfflictionsClient {
    public GothicAfflictionsClient(ModContainer modContainer) {
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
