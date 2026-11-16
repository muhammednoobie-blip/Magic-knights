package net.mhodboss.magicknights.item;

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
 * <p>The pyroknight set is a deliberate step above Iron's Spells' "school" (pyromancer) armor:
 * identical defense profile (3/8/6/3) but higher enchantability, better toughness and real
 * knockback resistance, so the crafting upgrade is felt rather than purely cosmetic.
 *
 * <p>The material is registered as a {@link DeferredHolder} rather than constructed as a bare
 * instance, because {@link ArmorItem} takes a {@code Holder<ArmorMaterial>}. An unregistered
 * {@code ArmorMaterial} object would leave the registry without the entry the items reference.
 */
public final class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, MagicKnights.MODID);

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> PYROKNIGHT =
            ARMOR_MATERIALS.register("pyroknight", ModArmorMaterials::createPyroknight);

    private static ArmorMaterial createPyroknight() {
        Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.HELMET, 3);
        defense.put(ArmorItem.Type.CHESTPLATE, 8);
        defense.put(ArmorItem.Type.LEGGINGS, 6);
        defense.put(ArmorItem.Type.BOOTS, 3);

        return new ArmorMaterial(
                defense,
                25,                                  // enchantability (school armor: 20)
                SoundEvents.ARMOR_EQUIP_NETHERITE,
                // Repaired with Arcane Cloth, the same top-tier cloth as the pyromancer robes.
                // Resolved lazily: Ingredient.of is evaluated when the repair recipe runs, by which
                // point Iron's Spells item registry is populated.
                () -> Ingredient.of(repairItem()),
                // Layer texture resolves to
                // assets/magic_knights/textures/models/armor/pyroknight.png
                List.of(new ArmorMaterial.Layer(
                        ResourceLocation.fromNamespaceAndPath(MagicKnights.MODID, "pyroknight"))),
                3.0f,                                // toughness (school armor: 2.0)
                0.1f                                 // knockback resistance (school armor: 0.0)
        );
    }

    private static Item repairItem() {
        Holder<Item> cloth = io.redspace.ironsspellbooks.registries.ItemRegistry.MAGIC_CLOTH;
        return cloth.value();
    }

    private ModArmorMaterials() {
    }
}