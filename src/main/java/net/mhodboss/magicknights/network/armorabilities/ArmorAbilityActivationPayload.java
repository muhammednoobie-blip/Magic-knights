package net.mhodboss.magicknights.network.armorabilities;

import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record ArmorAbilityActivationPayload(String abilityId)
        implements CustomPacketPayload {

    public static final Type<ArmorAbilityActivationPayload> TYPE =
            new Type<>(
                    ResourceLocation.fromNamespaceAndPath(
                            MagicKnights.MODID,
                            "armor_ability_activation"
                    )
            );

    public static final StreamCodec<FriendlyByteBuf, ArmorAbilityActivationPayload>
            STREAM_CODEC = StreamCodec.of(
            (buf, payload) -> buf.writeUtf(payload.abilityId(), 32767),
            buf -> new ArmorAbilityActivationPayload(buf.readUtf(32767))
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}