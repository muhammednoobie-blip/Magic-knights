
package net.mhodboss.magicknights.item.armor.pyroknight;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class PyroknightArmorItem extends io.redspace.ironsspellbooks.item.armor.ExtendedArmorItem {

    // Hardcoded defaults for armor attributes (applied at registration time)
    private static final double HELM_MANA = 100.0;
    private static final double HELM_MANA_REGEN = 0.10;
    private static final double HELM_SPELL_POWER = 0.05;
    private static final double HELM_FIRE_SPELL_POWER = 0.15;

    private static final double CHEST_MANA = 150.0;
    private static final double CHEST_FIRE_SPELL_POWER = 0.20;
    private static final double CHEST_SPELL_POWER = 0.10;
    private static final double CHEST_FIRE_RESIST = 0.15;

    private static final double LEGS_MANA = 100.0;
    private static final double LEGS_MOVEMENT_SPEED = 0.03;
    private static final double LEGS_CASTING_MOVESPEED = 0.15;
    private static final double LEGS_ATTACK_SPEED = 0.10;

    private static final double BOOTS_MANA = 100.0;
    private static final double BOOTS_FIRE_SPELL_POWER = 0.10;
    private static final double BOOTS_FIRE_RESIST = 0.25;
    private static final double BOOTS_ARMOR_TOUGHNESS = 2.0;

    public PyroknightArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties, buildPieceBonuses(type));
    }

    private static io.redspace.ironsspellbooks.item.weapons.AttributeContainer[] buildPieceBonuses(ArmorItem.Type type) {
        return switch (type) {

            case HELMET -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            HELM_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MANA_REGEN,
                            HELM_MANA_REGEN,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.SPELL_POWER,
                            HELM_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.FIRE_SPELL_POWER,
                            HELM_FIRE_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            };

            case CHESTPLATE -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            CHEST_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.FIRE_SPELL_POWER,
                            CHEST_FIRE_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.SPELL_POWER,
                            CHEST_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.FIRE_MAGIC_RESIST,
                            CHEST_FIRE_RESIST,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            };

            case LEGGINGS -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            LEGS_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            LEGS_MOVEMENT_SPEED,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.CASTING_MOVESPEED,
                            LEGS_CASTING_MOVESPEED,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                            LEGS_ATTACK_SPEED,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
            };

            case BOOTS -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{
                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.MAX_MANA,
                            BOOTS_MANA,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.FIRE_SPELL_POWER,
                            BOOTS_FIRE_SPELL_POWER,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            AttributeRegistry.FIRE_MAGIC_RESIST,
                            BOOTS_FIRE_RESIST,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE),

                    new io.redspace.ironsspellbooks.item.weapons.AttributeContainer(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                            BOOTS_ARMOR_TOUGHNESS,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE)
            };

            default -> new io.redspace.ironsspellbooks.item.weapons.AttributeContainer[]{};
        };
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public GeoArmorRenderer<?> supplyRenderer() {
        return PyroknightRenderers.create(PyroknightArmorItem.class);
    }
}
