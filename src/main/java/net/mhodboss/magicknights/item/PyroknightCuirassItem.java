package net.mhodboss.magicknights.item;

import io.redspace.ironsspellbooks.item.armor.ImbuableChestplateArmorItem;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

/**
 * The pyroknight cuirass.
 *
 * <p>Unlike the other three pieces this is a full Iron's Spells {@link ImbuableChestplateArmorItem}.
 * That base class registers an imbue slot on the chestplate, so a spell can be bound into the armor
 * itself and cast from the cuirass rather than from a weapon — the same mechanic the pyromancer robe
 * uses. It also supplies the standard "school armor" attribute block, which is why the cuirass
 * contributes the bulwark bonuses through {@link AttributeContainer}s instead of a custom modifier
 * list.
 *
 * <p>The other three pieces are plain {@link PyroknightArmorItem}s and cannot be imbued.
 */
public class PyroknightCuirassItem extends ImbuableChestplateArmorItem {
    /** Extra armor over the material's own chestplate value. */
    private static final double BONUS_ARMOR = 2.0;
    /** Bonus hearts' worth of max health (4 HP == 2 hearts). */
    private static final double BONUS_MAX_HEALTH = 4.0;
    /** Knockback resistance, 0..1. */
    private static final double BONUS_KNOCKBACK_RESIST = 0.10;

    public PyroknightCuirassItem(Holder<ArmorMaterial> material, Properties properties) {
        super(material, ArmorItem.Type.CHESTPLATE, properties,
                new AttributeContainer(Attributes.ARMOR, BONUS_ARMOR,
                        AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(Attributes.MAX_HEALTH, BONUS_MAX_HEALTH,
                        AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(Attributes.KNOCKBACK_RESISTANCE, BONUS_KNOCKBACK_RESIST,
                        AttributeModifier.Operation.ADD_VALUE)
        );
    }

    /**
     * Rendering is supplied lazily so the client-only renderer classes are not loaded on a dedicated
     * server, where GeckoLib's client package is absent.
     */
    @OnlyIn(Dist.CLIENT)
    @Override
    public GeoArmorRenderer<?> supplyRenderer() {
        return PyroknightRenderers.create(PyroknightCuirassItem.class);
    }
}
