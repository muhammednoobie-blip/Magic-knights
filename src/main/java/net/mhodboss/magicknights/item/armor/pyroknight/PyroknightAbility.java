package net.mhodboss.magicknights.item.armor.pyroknight;

import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.ability.armor.ArmorAbility;
import net.mhodboss.magicknights.config.Config;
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

    @Override
    public void activate(Player player, Level level) {

        if (level.isClientSide()) {
            return;
        }

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        MagicKnights.LOGGER.info("PYROKNIGHT ABILITY ACTIVATED");

        int durationTicks = Config.COMMON.pyroknight.trueInvisibilityDurationTicks.get();
        int cooldownTicks = Config.COMMON.pyroknight.trueInvisibilityCooldownTicks.get();
        float manaCost = Config.COMMON.pyroknight.trueInvisibilityManaCost.get().floatValue();

        player.addEffect(new MobEffectInstance(
                MobEffectRegistry.TRUE_INVISIBILITY,
                durationTicks,
                1,
                false,
                false,
                true
        ));

        MagicData magicData = MagicData.getPlayerMagicData(serverPlayer);

        magicData.setMana(
                Math.max(
                        0f,
                        magicData.getMana() - manaCost
                )
        );

        ServerLevel serverLevel = (ServerLevel) level;

        // Particle counts could also be configurable, but keep simple for now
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
        return Config.COMMON.pyroknight.trueInvisibilityCooldownTicks.get();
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