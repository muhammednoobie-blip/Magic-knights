
package net.mhodboss.magicknights.client.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.mhodboss.magicknights.MagicKnights;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;

@EventBusSubscriber(modid = MagicKnights.MODID, value = Dist.CLIENT)
public final class KeyMappings {

    public static final String KEY_BIND_CATEGORY =
            "key.categories.magic_knights";

    public static final ExtendedKeyMapping ARMOR_ABILITY_KEYMAP =
            new ExtendedKeyMapping(
                    "key.magic_knights.armor_ability",
                    KeyConflictContext.IN_GAME,
                    InputConstants.Type.KEYSYM,
                    InputConstants.KEY_K,
                    KEY_BIND_CATEGORY
            );

    @SubscribeEvent
    public static void onRegisterKeybinds(RegisterKeyMappingsEvent event) {
        event.register(ARMOR_ABILITY_KEYMAP);
    }

    private KeyMappings() {
    }
}
