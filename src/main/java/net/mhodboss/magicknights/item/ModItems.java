package net.mhodboss.magicknights.item;

import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

/**
 * Item registry for Magic Knights.
 *
 * <p>Registration happens here, not in the main mod class: the four armor pieces need the same
 * {@link DeferredRegister} instance so their {@link DeferredItem} ids match the model files under
 * {@code assets/magic_knights/}.
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MagicKnights.MODID);

    public static final DeferredItem<Item> ARCANE_SHARD = ITEMS.registerSimpleItem("arcane_shard");

    // ------------------------------------------------------------------
    // Pyroknight armor — the upgraded pyromancer set
    // ------------------------------------------------------------------

    private static Supplier<ArmorItem> armorPiece(ArmorItem.Type type, Item.Properties properties) {
        return () -> new PyroknightArmorItem(ModArmorMaterials.PYROKNIGHT, type, properties);
    }

    public static final DeferredItem<ArmorItem> PYROKNIGHT_HELMET = ITEMS.registerItem(
            "pyroknight_helmet",
            properties -> new PyroknightArmorItem(ModArmorMaterials.PYROKNIGHT, ArmorItem.Type.HELMET, properties),
            new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(37)));

    public static final DeferredItem<ArmorItem> PYROKNIGHT_CHESTPLATE = ITEMS.registerItem(
            "pyroknight_chestplate",
            // The cuirass is the one imbuable piece: it extends ISB's ImbuableChestplateArmorItem so a
            // spell can be bound into the chestplate itself.
            properties -> new PyroknightCuirassItem(ModArmorMaterials.PYROKNIGHT, properties),
            new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(37)));

    public static final DeferredItem<ArmorItem> PYROKNIGHT_LEGGINGS = ITEMS.registerItem(
            "pyroknight_leggings",
            properties -> new PyroknightArmorItem(ModArmorMaterials.PYROKNIGHT, ArmorItem.Type.LEGGINGS, properties),
            new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(37)));

    public static final DeferredItem<ArmorItem> PYROKNIGHT_BOOTS = ITEMS.registerItem(
            "pyroknight_boots",
            properties -> new PyroknightArmorItem(ModArmorMaterials.PYROKNIGHT, ArmorItem.Type.BOOTS, properties),
            new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(37)));

    // ------------------------------------------------------------------
    // Creative tab
    // ------------------------------------------------------------------

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAGIC_KNIGHTS_TAB =
            MagicKnights.CREATIVE_MODE_TABS.register("magic_knights_tab", ModItems::buildCreativeTab);

    private static CreativeModeTab buildCreativeTab() {
        return CreativeModeTab.builder()
                .title(net.minecraft.network.chat.Component.translatable("itemGroup.magic_knights"))
                .icon(() -> new ItemStack(ARCANE_SHARD.get()))
                .displayItems((parameters, output) -> {
                    output.accept(ARCANE_SHARD.get());
                    output.accept(PYROKNIGHT_HELMET.get());
                    output.accept(PYROKNIGHT_CHESTPLATE.get());
                    output.accept(PYROKNIGHT_LEGGINGS.get());
                    output.accept(PYROKNIGHT_BOOTS.get());
                })
                .build();
    }

    private ModItems() {
    }
}