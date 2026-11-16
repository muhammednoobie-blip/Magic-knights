package net.mhodboss.magicknights.item;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Pyroknight armor — the upgraded form of Iron's Spells pyromancer set.
 *
 * <p>The four pieces are deliberately different rather than four copies of one stat block. Each owns a
 * distinct role, and wearing a full set unlocks {@link PyroknightSetBonus} on top.
 *
 * <table>
 *   <caption>Per-piece identity</caption>
 *   <tr><th>Piece</th><th>Role</th><th>Signature bonuses</th></tr>
 *   <tr><td>Helm</td>    <td>Caster's focus</td> <td>Mana, mana regen, spell power, fire spell power</td></tr>
 *   <tr><td>Cuirass</td>  <td>Bulwark</td>        <td>Extra armor, max health, knockback resistance</td></tr>
 *   <tr><td>Greaves</td>  <td>Skirmisher</td>     <td>Move speed, casting movespeed, attack speed</td></tr>
 *   <tr><td>Sabatons</td> <td>Firewalker</td>     <td>Fire spell power, fire resist, armor toughness</td></tr>
 * </table>
 *
 * <p><b>Stat conventions in Iron's Spells.</b> Magic attributes use ISB's own scale, not vanilla's:
 * {@code max_mana} has a base of 100 and a school chestplate grants a flat +125, while {@code mana_regen},
 * {@code fire_spell_power} and {@code spell_power} are
 * {@link net.neoforged.neoforge.common.PercentageAttribute percentage attributes} whose base value is
 * {@code 1.0}. {@code MagicManager#regenPlayerMana} divides the mana-regen attribute by 100, and spell
 * power is applied as a multiplier. Percent bonuses are therefore fractions ({@code 0.15} == +15%);
 * a literal {@code 15.0} would be +1500%.
 */
public class PyroknightArmorItem extends ArmorItem implements GeoItem {
    // ------------------------------------------------------------------
    // Helm — the caster's focus. Deepest mana pool, best regen.
    // ------------------------------------------------------------------
    private static final double HELM_MANA = 100.0;
    private static final double HELM_MANA_REGEN = 0.10;
    private static final double HELM_SPELL_POWER = 0.05;
    private static final double HELM_FIRE_SPELL_POWER = 0.15;

    // ------------------------------------------------------------------
    // Greaves — skirmisher. Speed, and the only source of attack speed.
    // ------------------------------------------------------------------
    private static final double LEGS_MOVEMENT_SPEED = 0.03;
    private static final double LEGS_CASTING_MOVESPEED = 0.15;
    private static final double LEGS_ATTACK_SPEED = 0.10;

    // ------------------------------------------------------------------
    // Sabatons — firewalker. Fire power plus fire resistance, so the
    // firewalker role is actually survivable in lava-adjacent play.
    // ------------------------------------------------------------------
    private static final double BOOTS_FIRE_SPELL_POWER = 0.10;
    private static final double BOOTS_FIRE_RESIST = 0.25;
    private static final double BOOTS_ARMOR_TOUGHNESS = 2.0;

    private final Supplier<ItemAttributeModifiers> defaultModifiers;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public PyroknightArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties);
        this.defaultModifiers = buildDefaultModifiers(material, type);
    }

    // ------------------------------------------------------------------
    // Attribute construction
    // ------------------------------------------------------------------

    /**
     * Rebuilds the vanilla armor / toughness / knockback modifiers and appends the piece's own bonuses.
     *
     * <p>{@code ArmorItem}'s supplier is private and unreachable from a subclass, so those entries are
     * reproduced here with the same modifier ids ({@code armor.<slot>}) vanilla uses, keeping the
     * vanilla tooltip lines identical.
     */
    private static Supplier<ItemAttributeModifiers> buildDefaultModifiers(Holder<ArmorMaterial> material, Type type) {
        return () -> {
            int defense = material.value().getDefense(type);
            float toughness = material.value().toughness();
            float knockbackResistance = material.value().knockbackResistance();

            ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
            EquipmentSlotGroup group = EquipmentSlotGroup.bySlot(type.getSlot());
            ResourceLocation vanillaId = ResourceLocation.withDefaultNamespace("armor." + type.getName());

            builder.add(Attributes.ARMOR,
                    new AttributeModifier(vanillaId, (double) defense, AttributeModifier.Operation.ADD_VALUE),
                    group);

            if (toughness > 0.0F) {
                builder.add(Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(vanillaId, (double) toughness, AttributeModifier.Operation.ADD_VALUE),
                        group);
            }

            if (knockbackResistance > 0.0F) {
                builder.add(Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(vanillaId, (double) knockbackResistance,
                                AttributeModifier.Operation.ADD_VALUE),
                        group);
            }

            applyPieceBonuses(builder, type, group);

            return builder.build();
        };
    }

    /**
     * Each piece gets its own bundle; nothing here is shared. The cuirass is deliberately absent —
     * its bonuses come from {@link PyroknightCuirassItem}, which is a different base class.
     */
    private static void applyPieceBonuses(ItemAttributeModifiers.Builder builder, Type type,
                                          EquipmentSlotGroup group) {
        switch (type) {
            case HELMET -> {
                flat(builder, AttributeRegistry.MAX_MANA, HELM_MANA, type, group);
                percent(builder, AttributeRegistry.MANA_REGEN, HELM_MANA_REGEN, type, group);
                percent(builder, AttributeRegistry.SPELL_POWER, HELM_SPELL_POWER, type, group);
                percent(builder, AttributeRegistry.FIRE_SPELL_POWER, HELM_FIRE_SPELL_POWER, type, group);
            }
            case LEGGINGS -> {
                percent(builder, Attributes.MOVEMENT_SPEED, LEGS_MOVEMENT_SPEED, type, group);
                percent(builder, AttributeRegistry.CASTING_MOVESPEED, LEGS_CASTING_MOVESPEED, type, group);
                percent(builder, Attributes.ATTACK_SPEED, LEGS_ATTACK_SPEED, type, group);
            }
            case BOOTS -> {
                percent(builder, AttributeRegistry.FIRE_SPELL_POWER, BOOTS_FIRE_SPELL_POWER, type, group);
                percent(builder, AttributeRegistry.FIRE_MAGIC_RESIST, BOOTS_FIRE_RESIST, type, group);
                flat(builder, Attributes.ARMOR_TOUGHNESS, BOOTS_ARMOR_TOUGHNESS, type, group);
            }
            // CHESTPLATE is handled by PyroknightCuirassItem.
            case CHESTPLATE -> {
            }
        }
    }

    private static void flat(ItemAttributeModifiers.Builder builder, Holder<Attribute> attribute,
                             double value, Type type, EquipmentSlotGroup group) {
        builder.add(attribute, new AttributeModifier(id(attribute, type), value,
                AttributeModifier.Operation.ADD_VALUE), group);
    }

    private static void percent(ItemAttributeModifiers.Builder builder, Holder<Attribute> attribute,
                                double value, Type type, EquipmentSlotGroup group) {
        builder.add(attribute, new AttributeModifier(id(attribute, type), value,
                AttributeModifier.Operation.ADD_MULTIPLIED_BASE), group);
    }

    /**
     * Attribute modifier ids are global — resolved per attribute, not per slot — so the piece type and
     * the attribute are both part of the id. Without the type, all four pieces would claim the same id
     * and the last one applied would silently replace the others.
     */
    private static ResourceLocation id(Holder<Attribute> attribute, Type type) {
        String name = attribute.getRegisteredName().replace(':', '/');
        return ResourceLocation.fromNamespaceAndPath("magic_knights",
                "pyroknight_armor/" + type.getName() + "/" + name);
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        return this.defaultModifiers.get();
    }

    // ---------------------------------------------------------------------
    // GeckoLib
    // ---------------------------------------------------------------------

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 20, this::idlePredicate));
    }

    private PlayState idlePredicate(AnimationState<PyroknightArmorItem> state) {
        state.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            @Nullable
            private GeoArmorRenderer<PyroknightArmorItem> renderer;

            @Override
            public <T extends net.minecraft.world.entity.LivingEntity> net.minecraft.client.model.HumanoidModel<?>
            getGeoArmorRenderer(@Nullable T livingEntity,
                                net.minecraft.world.item.ItemStack itemStack,
                                @Nullable net.minecraft.world.entity.EquipmentSlot equipmentSlot,
                                @Nullable net.minecraft.client.model.HumanoidModel<T> original) {
                if (this.renderer == null) {
                    this.renderer = PyroknightRenderers.create(PyroknightArmorItem.class);
                }
                return this.renderer;
            }
        });
    }
}
