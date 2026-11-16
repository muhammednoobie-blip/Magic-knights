package net.mhodboss.magicknights.item;

import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * The cuirass' individual passive: <b>Last Ember</b>.
 *
 * <p>The other three pieces are differentiated by their attribute profile alone; the cuirass additionally
 * survives one otherwise-fatal hit per minute at a single heart and ignites everything nearby. That is
 * what makes the bulwark slot worth its lost spell power.
 *
 * <p>This is independent of the set bonus in {@link PyroknightSetBonus}: the cuirass works alone.
 */
@EventBusSubscriber(modid = MagicKnights.MODID)
public final class PyroknightPassives {
    /** Cooldown for Last Ember, in ticks (1 minute). */
    private static final int LAST_EMBER_COOLDOWN = 1200;

    /** Radius in which Last Ember ignites nearby foes. */
    private static final double LAST_EMBER_RADIUS = 4.0;

    /** Seconds those foes burn. */
    private static final int LAST_EMBER_BURN_SECONDS = 6;

    /** Persistent-data key holding the tick at which Last Ember is next available. */
    private static final String LAST_EMBER_KEY = "PyroknightLastEmber";

    /** HP the knight is left on after Last Ember triggers. */
    private static final float LAST_EMBER_HP = 1.0f;

    private PyroknightPassives() {
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }
        if (!PyroknightSetBonus.wears(player, net.minecraft.world.entity.EquipmentSlot.CHEST,
                "pyroknight_chestplate")) {
            return;
        }

        // Only react to hits that would actually kill.
        if (event.getAmount() < player.getHealth()) {
            return;
        }

        // Ignore damage that bypasses health entirely, otherwise the "survival" is a lie.
        if (event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)
                || event.getSource().is(DamageTypeTags.BYPASSES_EFFECTS)) {
            return;
        }

        long now = player.level().getGameTime();
        if (now < player.getPersistentData().getLong(LAST_EMBER_KEY)) {
            return;
        }

        // Cancel the hit and survive on one heart.
        event.setAmount(0.0f);
        player.setHealth(LAST_EMBER_HP);
        player.getPersistentData().putLong(LAST_EMBER_KEY, now + LAST_EMBER_COOLDOWN);

        player.displayClientMessage(
                Component.translatable("item.magic_knights.pyroknight.last_ember")
                        .withStyle(ChatFormatting.GOLD), true);

        // Ignite nearby foes.
        player.level().getEntitiesOfClass(LivingEntity.class,
                        player.getBoundingBox().inflate(LAST_EMBER_RADIUS),
                        foe -> foe != player && foe.isAlive())
                .forEach(foe -> foe.setRemainingFireTicks(LAST_EMBER_BURN_SECONDS * 20));
    }

    /** Ticks until Last Ember is available again; 0 when ready. */
    public static int lastEmberCooldownRemaining(Player player) {
        long now = player.level().getGameTime();
        return (int) Math.max(0, player.getPersistentData().getLong(LAST_EMBER_KEY) - now);
    }
}