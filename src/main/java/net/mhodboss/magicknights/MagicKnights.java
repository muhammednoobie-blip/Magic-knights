package net.mhodboss.magicknights;

import com.mojang.logging.LogUtils;
import net.mhodboss.magicknights.ability.armor.ArmorAbilityManager;
import net.mhodboss.magicknights.config.Config;
import net.mhodboss.magicknights.item.ModArmorMaterials;
import net.mhodboss.magicknights.item.ModItems;
import net.mhodboss.magicknights.item.armor.pyroknight.PyroknightAbility;
import net.mhodboss.magicknights.item.armor.wintersolstice.WinterSolsticeAbility;
import net.mhodboss.magicknights.network.armorabilities.ArmorAbilityActivationPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import org.slf4j.Logger;

@Mod(MagicKnights.MODID)
public class MagicKnights {
    public static final String MODID = "magic_knights";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public MagicKnights(IEventBus modEventBus, ModContainer modContainer) {
        ModArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        ArmorAbilityManager.register(new PyroknightAbility());
        ArmorAbilityManager.register(new WinterSolsticeAbility());


        modEventBus.addListener(this::commonSetup);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.COMMON_SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.CLIENT_SPEC);
    }

    private void commonSetup(net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent event) {
        LOGGER.info("Magic Knights common setup complete");
    }
}