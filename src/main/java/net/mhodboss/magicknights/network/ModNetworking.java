package net.mhodboss.magicknights.network;

import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.network.armorabilities.ArmorAbilityActivationPayload;
import net.mhodboss.magicknights.network.armorabilities.ArmorAbilityPacketHandler;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(
        modid = MagicKnights.MODID

)
public final class ModNetworking {

    private ModNetworking() {
    }

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {

        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                ArmorAbilityActivationPayload.TYPE,
                ArmorAbilityActivationPayload.STREAM_CODEC,
                ArmorAbilityPacketHandler::handle
        );
    }
}