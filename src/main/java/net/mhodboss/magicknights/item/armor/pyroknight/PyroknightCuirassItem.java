package net.mhodboss.magicknights.item.armor.pyroknight;

import io.redspace.ironsspellbooks.item.armor.ImbuableChestplateArmorItem;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import net.mhodboss.magicknights.config.Config;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

/**
 * Pyroknight cuirass — an imbuable chestplate with bulwark bonuses.
 */
public class PyroknightCuirassItem extends ImbuableChestplateArmorItem {

    // Hardcoded defaults for cuirass attributes (applied at registration time)
    private static final double BONUS_ARMOR = 2.0;
    private static final double BONUS_MAX_HEALTH = 4.0;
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

    @OnlyIn(Dist.CLIENT)
    @Override
    public GeoArmorRenderer<?> supplyRenderer() {
        return PyroknightRenderers.create(PyroknightCuirassItem.class);
    }
}