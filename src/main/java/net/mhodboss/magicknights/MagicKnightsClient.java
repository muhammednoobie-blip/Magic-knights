package net.mhodboss.magicknights;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Client entry point. This class is not loaded on a dedicated server, so client-only references
 * here are safe.
 *
 * <p>The GeckoLib armor renderers are supplied by each armor item's {@code createGeoRenderer}
 * implementation and picked up by GeckoLib's armor layer; no extra renderer registration is
 * required.
 */
@Mod(value = MagicKnights.MODID, dist = Dist.CLIENT)
public class MagicKnightsClient {
    public MagicKnightsClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @EventBusSubscriber(modid = MagicKnights.MODID, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        static void onClientSetup(FMLClientSetupEvent event) {
            MagicKnights.LOGGER.info("Magic Knights client setup complete");
        }
    }
}