package net.mhodboss.magicknights.item.armor.wintersolstice;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.spells.NoneSpell;
import net.mhodboss.magicknights.ability.armor.ArmorAbility;
import net.mhodboss.magicknights.config.Config;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class WinterSolsticeAbility implements ArmorAbility {

    public static final String ID = "wintersolstice_ice_spikes";

    @Override
    public void activate(Player player, Level level) {

        if (level.isClientSide()) {
            return;
        }

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        int spellLevel = Config.COMMON.winterSolstice.iceSpikesSpellLevel.get();

        MagicData magicData = MagicData.getPlayerMagicData(serverPlayer);

        var spell = SpellRegistry.getSpell(
                IronsSpellbooks.id("ice_spikes")
        );

        if (spell != null && !(spell instanceof NoneSpell)) {

            spell.attemptInitiateCast(
                    ItemStack.EMPTY,
                    spellLevel,
                    level,
                    serverPlayer,
                    CastSource.NONE,
                    true,
                    "mainhand"
            );
        }

        ServerLevel serverLevel = (ServerLevel) level;

        serverLevel.sendParticles(
                ParticleTypes.SNOWFLAKE,
                player.getX(),
                player.getY() + 1.0D,
                player.getZ(),
                30,
                0.5D,
                0.5D,
                0.5D,
                0.05D
        );

        serverPlayer.displayClientMessage(
                Component.translatable(
                                "ability.magic_knights.wintersolstice.ice_spikes")
                        .withStyle(ChatFormatting.AQUA),
                true
        );
    }

    @Override
    public int getCooldownTicks() {
        return Config.COMMON.winterSolstice.iceSpikesCooldownTicks.get();
    }

    @Override
    public String getDisplayName() {
        return Component.translatable(
                "ability.magic_knights.wintersolstice.ice_spikes"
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