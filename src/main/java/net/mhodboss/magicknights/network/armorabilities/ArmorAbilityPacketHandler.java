package net.mhodboss.magicknights.network.armorabilities;

import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.ability.armor.ArmorAbilityManager;
import net.neoforged.neoforge.network.handling.IPayloadContext;


public final class ArmorAbilityPacketHandler {

    private ArmorAbilityPacketHandler() {
    }

    public static void handle(ArmorAbilityActivationPayload payload, IPayloadContext context) {
        var player = context.player();
        if (player == null) {
            return;
        }
        if (player.level().isClientSide()) {
            return;
        }
        String abilityId = payload.abilityId();
        if (abilityId == null || abilityId.isEmpty()) {
            MagicKnights.LOGGER.warn("Received armor ability packet with empty ability id");
            return;
        }
        ArmorAbilityManager.onAbilityActivated(player, player.level(), abilityId);
    }
}