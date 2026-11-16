package net.mhodboss.magicknights.item;

import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.Map;

@EventBusSubscriber(modid = MagicKnights.MODID)
public final class PyroknightSetBonus {

    private static final int EFFECT_DURATION = 120;
    private static final int OAKSKIN_AMPLIFIER = 0;

    private static final Map<EquipmentSlot, ResourceLocation> PIECES = Map.of(
            EquipmentSlot.HEAD,
            ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, "pyroknight_helmet"),

            EquipmentSlot.CHEST,
            ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, "pyroknight_chestplate"),

            EquipmentSlot.LEGS,
            ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, "pyroknight_leggings"),

            EquipmentSlot.FEET,
            ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, "pyroknight_boots")
    );

    private PyroknightSetBonus() {}

    // Full set check
    public static boolean hasFullSet(Player player) {
        for (Map.Entry<EquipmentSlot, ResourceLocation> entry : PIECES.entrySet()) {
            ItemStack stack = player.getItemBySlot(entry.getKey());

            if (stack.isEmpty()) {
                return false;
            }

            if (!BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(entry.getValue())) {
                return false;
            }
        }

        return true;
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        for (Player player : event.getServer().getPlayerList().getPlayers()) {
            tick(player);
        }
    }

    // Apply Fortify while full set is worn
    private static void tick(Player player) {
        if (hasFullSet(player)) {
            player.addEffect(new MobEffectInstance(
                    MobEffectRegistry.OAKSKIN,
                    EFFECT_DURATION,
                    OAKSKIN_AMPLIFIER,
                    false,
                    false,
                    true
            ));
            return;
        }

        MobEffectInstance fortify = player.getEffect(MobEffectRegistry.FORTIFY);

        if (fortify != null && fortify.getAmplifier() == OAKSKIN_AMPLIFIER) {
            player.removeEffect(MobEffectRegistry.FORTIFY);
        }
    }

    // Used by individual armor pieces
    public static boolean wears(net.minecraft.world.entity.LivingEntity entity,
                                EquipmentSlot slot,
                                String itemPath) {

        ItemStack stack = entity.getItemBySlot(slot);

        if (stack.isEmpty()) {
            return false;
        }

        return BuiltInRegistries.ITEM.getKey(stack.getItem())
                .equals(ResourceLocation.fromNamespaceAndPath(
                        MagicKnights.MODID,
                        itemPath
                ));
    }

    public static ChatFormatting accent() {
        return ChatFormatting.GOLD;
    }

    public static Component setBonusLine(Player player) {
        boolean complete = hasFullSet(player);

        return Component.translatable(
                        complete
                                ? "item.magic_knights.pyroknight.set_bonus.active"
                                : "item.magic_knights.pyroknight.set_bonus.inactive")
                .withStyle(
                        complete
                                ? ChatFormatting.GOLD
                                : ChatFormatting.DARK_GRAY
                );
    }
}