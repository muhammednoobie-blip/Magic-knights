package net.mhodboss.magicknights.item.armor.pyroknight;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.core.registries.BuiltInRegistries;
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

    private PyroknightSetBonus() {
    }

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

    private static void tick(Player player) {
        // Passive set bonus (Fire Spell Power + Max Mana) is handled via attribute modifiers
        // on the items themselves; no tick-based effect application is needed.
        // The True invisibility active ability is triggered by the keybind via ArmorAbilityManager.
    }

    public static boolean wears(net.minecraft.world.entity.LivingEntity entity,
                                EquipmentSlot slot,
                                String itemPath) {
        ItemStack stack = entity.getItemBySlot(slot);
        if (stack.isEmpty()) {
            return false;
        }
        return BuiltInRegistries.ITEM.getKey(stack.getItem())
                .equals(ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, itemPath));
    }
}