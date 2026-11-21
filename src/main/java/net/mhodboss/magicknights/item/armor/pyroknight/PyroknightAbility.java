package net.mhodboss.magicknights.item.armor.pyroknight;

import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.ability.armor.ArmorAbility;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class PyroknightAbility implements ArmorAbility {

    public static final String ID = "pyroknight_true_invisibility";

    private static final int DURATION_TICKS = 20 * 15;
    private static final int COOLDOWN_TICKS = 20 * 60;
    private static final float MANA_COST = 20.0f;

    @Override
    public void activate(Player player, Level level) {

        if (level.isClientSide()) {
            return;
        }

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        MagicKnights.LOGGER.info("PYROKNIGHT ABILITY ACTIVATED");

        player.addEffect(new MobEffectInstance(
                MobEffectRegistry.TRUE_INVISIBILITY,
                DURATION_TICKS,
                1,
                false,
                false,
                true
        ));

        MagicData magicData = MagicData.getPlayerMagicData(serverPlayer);

        magicData.setMana(
                Math.max(
                        0f,
                        magicData.getMana() - MANA_COST
                )
        );

        ServerLevel serverLevel = (ServerLevel) level;

        serverLevel.sendParticles(
                ParticleTypes.FLAME,
                player.getX(),
                player.getY() + 1.0D,
                player.getZ(),
                30,
                0.5D,
                0.5D,
                0.5D,
                0.05D
        );

        serverLevel.sendParticles(
                ParticleTypes.SOUL_FIRE_FLAME,
                player.getX(),
                player.getY() + 1.0D,
                player.getZ(),
                15,
                0.4D,
                0.4D,
                0.4D,
                0.02D
        );

        serverPlayer.displayClientMessage(
                Component.translatable(
                        "ability.magic_knights.pyroknight.true_invisibility"
                ).withStyle(ChatFormatting.GOLD),
                true
        );
    }

    @Override
    public int getCooldownTicks() {
        return COOLDOWN_TICKS;
    }

    @Override
    public String getDisplayName() {
        return Component.translatable(
                "ability.magic_knights.pyroknight.true_invisibility"
        ).getString();
    }

    @Override
    public boolean isOnCooldown(Player player) {
        return net.mhodboss.magicknights.ability.armor.ArmorAbilityManager
                .isOnCooldown(player, ID);
    }

    @Override
    public void onCooldownExpired(Player player) {
    }

    @Override
    public String getId() {
        return ID;
    }
}