package net.mhodboss.magicknights;

import com.mojang.logging.LogUtils;
import net.mhodboss.magicknights.config.Config;
import net.mhodboss.magicknights.item.ModArmorMaterials;
import net.mhodboss.magicknights.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

/**
 * Main entry point for Magic Knights.
 *
 * <p>Registration is delegated to the content classes ({@link ModItems}, {@link ModArmorMaterials})
 * so each one owns exactly one {@link DeferredRegister} and can be read on its own.
 */
@Mod(MagicKnights.MODID)
public class MagicKnights {
    public static final String MODID = "magic_knights";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public MagicKnights(IEventBus modEventBus, ModContainer modContainer) {
        // Deferred registers owned by the content classes. ModItems must be registered after
        // CREATIVE_MODE_TABS exists, since its creative tab binds to that register.
        ModArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCKS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Magic Knights common setup complete");
    }
}