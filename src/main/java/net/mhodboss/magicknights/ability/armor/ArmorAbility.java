package net.mhodboss.magicknights.ability.armor;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * Contract for an armor-set active ability triggered by the shared Armor Ability keybind.
 *
 * <p>Implementations are stateless; the manager passes the live {@link Player} and the
 * configured ability instance so the implementation can read attributes, consume mana,
 * spawn particles, and schedule cooldowns through Iron's Spells APIs.
 */
public interface ArmorAbility {

    /**
     * Called server-side when the player presses the Armor Ability keybind while
     * wearing a full set that registers this ability.
     *
     * @param player the casting player
     * @param level  the server level
     */
    void activate(Player player, Level level);

    /**
     * @return base cooldown in ticks before the ability can be used again.
     */
    int getCooldownTicks();

    /**
     * @return display name for tooltip / action bar feedback.
     */
    String getDisplayName();

    /**
     * @return true when the ability is currently on cooldown for the given player.
     */
    boolean isOnCooldown(Player player);

    /**
     * Called when the ability cooldown expires (server-side).
     */
    void onCooldownExpired(Player player);

    /**
     * @return the resource location identifier of this ability, used for NBT tracking.
     */
    String getId();

}