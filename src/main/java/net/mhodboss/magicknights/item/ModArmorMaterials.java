package net.mhodboss.magicknights.item;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Armor materials for Magic Knights.
 *
 * <p>Both the Pyroknight and Winter Solstice sets are upgrades over Iron's Spells'
 * school armor: identical defense profile (3/8/6/3) but higher enchantability,
 * better toughness and real knockback resistance.
 */
public final class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, MagicKnights.MODID);

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> PYROKNIGHT =
            ARMOR_MATERIALS.register("pyroknight", ModArmorMaterials::createPyroknight);

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WINTERSOLSTICE =
            ARMOR_MATERIALS.register("wintersolstice", ModArmorMaterials::createWinterSolstice);

    private static ArmorMaterial createPyroknight() {
        Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.HELMET, 3);
        defense.put(ArmorItem.Type.CHESTPLATE, 8);
        defense.put(ArmorItem.Type.LEGGINGS, 6);
        defense.put(ArmorItem.Type.BOOTS, 3);

        return new ArmorMaterial(
                defense,
                25,
                SoundEvents.ARMOR_EQUIP_NETHERITE,
                () -> Ingredient.of(repairItem()),
                List.of(new ArmorMaterial.Layer(
                        ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, "pyroknight"))),
                3.0f,
                0.1f
        );
    }

    private static ArmorMaterial createWinterSolstice() {
        Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.HELMET, 3);
        defense.put(ArmorItem.Type.CHESTPLATE, 8);
        defense.put(ArmorItem.Type.LEGGINGS, 6);
        defense.put(ArmorItem.Type.BOOTS, 3);

        return new ArmorMaterial(
                defense,
                25,
                SoundEvents.ARMOR_EQUIP_NETHERITE,
                () -> Ingredient.of(repairItem()),
                List.of(new ArmorMaterial.Layer(
                        ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, "wintersolstice"))),
                3.0f,
                0.1f
        );
    }

    private static Item repairItem() {
        Holder<Item> cloth = io.redspace.ironsspellbooks.registries.ItemRegistry.MAGIC_CLOTH;
        return cloth.value();
    }

    private ModArmorMaterials() {
    }
}