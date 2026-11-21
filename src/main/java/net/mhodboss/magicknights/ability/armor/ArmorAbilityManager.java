package net.mhodboss.magicknights.ability.armor;

import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import java.util.HashMap;
import java.util.Map;



public final class ArmorAbilityManager {

    private static final Map<String, ArmorAbility> ABILITIES = new HashMap<>();
    private static final Map<String, Map<String, Long>> COOLDOWNS = new HashMap<>();

    private ArmorAbilityManager() {
    }

    public static void register(ArmorAbility ability) {
        ABILITIES.put(ability.getId(), ability);
        COOLDOWNS.putIfAbsent(ability.getId(), new HashMap<>());
    }


    public static ArmorAbility getAbility(String id) {
        return ABILITIES.get(id);
    }


    public static void onAbilityActivated(Player player, Level level, String abilityId) {
        if (player.level().isClientSide()) {
            return;
        }
        ArmorAbility ability = getAbility(abilityId);
        if (ability == null) {
            MagicKnights.LOGGER.warn("Attempted to activate unknown armor ability: {}", abilityId);
            return;
        }
        if (isOnCooldown(player, abilityId)) {
            return;
        }
        ability.activate(player, level);
        long cooldownUntil = level.getGameTime() + ability.getCooldownTicks();
        COOLDOWNS.get(abilityId).put(player.getStringUUID(), cooldownUntil);
    }


    public static boolean isOnCooldown(Player player, String abilityId) {
        Map<String, Long> playerCooldowns = COOLDOWNS.get(abilityId);
        if (playerCooldowns == null) {
            return false;
        }
        Long cooldownUntil = playerCooldowns.get(player.getStringUUID());
        if (cooldownUntil == null) {
            return false;
        }
        if (player.level().getGameTime() >= cooldownUntil) {
            playerCooldowns.remove(player.getStringUUID());
            return false;
        }
        return true;
    }





    public static long getRemainingCooldown(Player player, String abilityId) {
        Map<String, Long> playerCooldowns = COOLDOWNS.get(abilityId);
        if (playerCooldowns == null) {
            return 0;
        }
        Long cooldownUntil = playerCooldowns.get(player.getStringUUID());
        if (cooldownUntil == null) {
            return 0;
        }
        long remaining = cooldownUntil - player.level().getGameTime();
        return Math.max(0, remaining);
    }
}