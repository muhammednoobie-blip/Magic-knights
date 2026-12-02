package net.mhodboss.magicknights.item.armor.pyroknight;

import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.config.Config;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

/**
 * Cuirass passive: survive one fatal hit per minute and ignite nearby foes.
 * Independent of the set bonus.
 */
@EventBusSubscriber(modid = MagicKnights.MODID)
public final class PyroknightPassives {

    private static final String LAST_EMBER_KEY = "PyroknightLastEmber";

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
        if (event.getAmount() < player.getHealth()) {
            return;
        }
        if (event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)
                || event.getSource().is(DamageTypeTags.BYPASSES_EFFECTS)) {
            return;
        }

        long now = player.level().getGameTime();
        int cooldownTicks = Config.COMMON.pyroknight.lastEmberCooldownTicks.get();
        if (now < player.getPersistentData().getLong(LAST_EMBER_KEY)) {
            return;
        }

        event.setAmount(0.0f);
        float hpFloor = Config.COMMON.pyroknight.lastEmberHpFloor.get().floatValue();
        player.setHealth(hpFloor);
        player.getPersistentData().putLong(LAST_EMBER_KEY, now + cooldownTicks);

        player.displayClientMessage(
                Component.translatable("item.magic_knights.pyroknight.last_ember")
                        .withStyle(ChatFormatting.GOLD), true);

        double radius = Config.COMMON.pyroknight.lastEmberRadius.get();
        int burnTicks = Config.COMMON.pyroknight.lastEmberBurnDurationTicks.get();
        player.level().getEntitiesOfClass(LivingEntity.class,
                        player.getBoundingBox().inflate(radius),
                        foe -> foe != player && foe.isAlive())
                .forEach(foe -> foe.setRemainingFireTicks(burnTicks));
    }
}