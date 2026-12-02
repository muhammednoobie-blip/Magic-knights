
package net.mhodboss.magicknights.item.armor.wintersolstice;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class WinterSolsticeArmorItem extends io.redspace.ironsspellbooks.item.armor.ExtendedArmorItem {

    // Hardcoded defaults for armor attributes (applied at registration time)
    private static final double HELM_ICE_SPELL_POWER = 0.15;
    private static final double HELM_MAX_MANA = 100.0;

    private static final double CHEST_MAX_MANA = 150.0;
    private static final double CHEST_MANA_REGEN = 0.15;
    private static final double CHEST_SPELL_POWER = 0.05;

    private static final double LEGS_MAX_MANA = 100.0;
    private static final double LEGS_ICE_COOLDOWN_REDUCTION = 0.15;
    private static final double LEGS_CASTING_MOVESPEED = 0.10;

    private static final double BOOTS_MAX_MANA = 100.0;
    private static final double BOOTS_MOVEMENT_SPEED = 0.05;
    private static final double BOOTS_ICE_SPELL_POWER = 0.10;

    public WinterSolsticeArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties, buildPieceBonuses(type));
    }

    private static io.redspace.ironsspellbooks.item.weapons.AttributeContainer[] buildPieceBonuses(ArmorItem.Type type) {
        return switch (type) {

            case HELMET -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.ICE_SPELL_POWER,
                            HELM_ICE_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            HELM_MAX_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE)
            };

            case CHESTPLATE -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            CHEST_MAX_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MANA_REGEN,
                            CHEST_MANA_REGEN,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.SPELL_POWER,
                            CHEST_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            };

            case LEGGINGS -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            LEGS_MAX_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.COOLDOWN_REDUCTION,
                            LEGS_ICE_COOLDOWN_REDUCTION,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.CASTING_MOVESPEED,
                            LEGS_CASTING_MOVESPEED,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            };

            case BOOTS -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            BOOTS_MAX_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            BOOTS_MOVEMENT_SPEED,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.ICE_SPELL_POWER,
                            BOOTS_ICE_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            };

            default -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{};
        };
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public GeoArmorRenderer<?> supplyRenderer() {
        return WinterSolsticeRenderers.create(WinterSolsticeArmorItem.class);
    }
}
