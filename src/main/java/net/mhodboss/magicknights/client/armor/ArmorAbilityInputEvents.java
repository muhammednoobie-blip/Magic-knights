package net.mhodboss.magicknights.client.armor;

import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.client.keybind.KeyMappings;
import net.mhodboss.magicknights.network.armorabilities.ArmorAbilityActivationPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = MagicKnights.MODID, value = Dist.CLIENT)
public final class ArmorAbilityInputEvents {

    private ArmorAbilityInputEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (KeyMappings.ARMOR_ABILITY_KEYMAP.consume()) {
            String abilityId = getActiveAbilityId();

            if (!abilityId.isEmpty()) {
                PacketDistributor.sendToServer(
                        new ArmorAbilityActivationPayload(abilityId)
                );
            }
        }
    }

    private static String getActiveAbilityId() {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;

        if (player == null) {
            return "";
        }

        if (isFullSet(player, "wintersolstice")) {
            return "wintersolstice_ice_spikes";
        }

        if (isFullSet(player, "pyroknight")) {
            return "pyroknight_true_invisibility";
        }

        return "";
    }

    private static boolean isFullSet(Player player, String setPrefix) {
        String[] slots = {
                "helmet",
                "chestplate",
                "leggings",
                "boots"
        };

        for (String slot : slots) {
            ItemStack stack = getSlotStack(player, slot);

            if (stack.isEmpty()) {
                return false;
            }

            ResourceLocation itemId =
                    BuiltInRegistries.ITEM.getKey(stack.getItem());

            ResourceLocation expected =
                    ResourceLocation.fromNamespaceAndPath(
                            MagicKnights.MODID,
                            setPrefix + "_" + slot
                    );

            if (!expected.equals(itemId)) {
                return false;
            }
        }

        return true;
    }

    private static ItemStack getSlotStack(Player player, String slot) {
        return switch (slot) {
            case "helmet" ->
                    player.getItemBySlot(EquipmentSlot.HEAD);

            case "chestplate" ->
                    player.getItemBySlot(EquipmentSlot.CHEST);

            case "leggings" ->
                    player.getItemBySlot(EquipmentSlot.LEGS);

            case "boots" ->
                    player.getItemBySlot(EquipmentSlot.FEET);

            default ->
                    ItemStack.EMPTY;
        };
    }
}