package net.mhodboss.magicknights.item.armor.common;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

/**
 * Base class for all Magic Knights armor pieces.
 *
 * <p>Provides a consistent constructor signature and shared default behavior.
 * Concrete armor sets extend this class and add their own attribute modifiers,
 * passive effects, and set-bonus logic.
 */
public class BaseArmorItem extends ArmorItem {

    public BaseArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties);
    }
}