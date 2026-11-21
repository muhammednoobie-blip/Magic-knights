package net.mhodboss.magicknights.item;

import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.item.armor.pyroknight.PyroknightArmorItem;
import net.mhodboss.magicknights.item.armor.wintersolstice.WinterSolsticeArmorItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Item registry for Magic Knights. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MagicKnights.MODID);

    public static final DeferredItem<Item> ARCANE_SHARD = ITEMS.registerSimpleItem("arcane_shard");

    // Pyroknight set
    public static final DeferredItem<ArmorItem> PYROKNIGHT_HELMET = ITEMS.registerItem(
            "pyroknight_helmet",
            properties -> new PyroknightArmorItem(ModArmorMaterials.PYROKNIGHT, ArmorItem.Type.HELMET, properties),
            new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(37)));
    public static final DeferredItem<ArmorItem> PYROKNIGHT_CHESTPLATE = ITEMS.registerItem(
            "pyroknight_chestplate",
            properties -> new net.mhodboss.magicknights.item.armor.pyroknight.PyroknightCuirassItem(ModArmorMaterials.PYROKNIGHT, properties),
            new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(37)));
    public static final DeferredItem<ArmorItem> PYROKNIGHT_LEGGINGS = ITEMS.registerItem(
            "pyroknight_leggings",
            properties -> new PyroknightArmorItem(ModArmorMaterials.PYROKNIGHT, ArmorItem.Type.LEGGINGS, properties),
            new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(37)));
    public static final DeferredItem<ArmorItem> PYROKNIGHT_BOOTS = ITEMS.registerItem(
            "pyroknight_boots",
            properties -> new PyroknightArmorItem(ModArmorMaterials.PYROKNIGHT, ArmorItem.Type.BOOTS, properties),
            new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(37)));

    // Winter Solstice set
    public static final DeferredItem<ArmorItem> WINTERSOLSTICE_HELMET = ITEMS.registerItem(
            "wintersolstice_helmet",
            properties -> new WinterSolsticeArmorItem(ModArmorMaterials.WINTERSOLSTICE, ArmorItem.Type.HELMET, properties),
            new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(37)));
    public static final DeferredItem<ArmorItem> WINTERSOLSTICE_CHESTPLATE = ITEMS.registerItem(
            "wintersolstice_chestplate",
            properties -> new WinterSolsticeArmorItem(ModArmorMaterials.WINTERSOLSTICE, ArmorItem.Type.CHESTPLATE, properties),
            new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(37)));
    public static final DeferredItem<ArmorItem> WINTERSOLSTICE_LEGGINGS = ITEMS.registerItem(
            "wintersolstice_leggings",
            properties -> new WinterSolsticeArmorItem(ModArmorMaterials.WINTERSOLSTICE, ArmorItem.Type.LEGGINGS, properties),
            new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(37)));
    public static final DeferredItem<ArmorItem> WINTERSOLSTICE_BOOTS = ITEMS.registerItem(
            "wintersolstice_boots",
            properties -> new WinterSolsticeArmorItem(ModArmorMaterials.WINTERSOLSTICE, ArmorItem.Type.BOOTS, properties),
            new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(37)));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAGIC_KNIGHTS_TAB =
            MagicKnights.CREATIVE_MODE_TABS.register("magic_knights_tab", ModItems::buildCreativeTab);

    private static CreativeModeTab buildCreativeTab() {
        return CreativeModeTab.builder()
                .title(net.minecraft.network.chat.Component.translatable("itemGroup.magic_knights"))
                .icon(() -> new ItemStack(ARCANE_SHARD.get()))
                .displayItems((parameters, output) -> {
                    output.accept(PYROKNIGHT_HELMET.get());
                    output.accept(PYROKNIGHT_CHESTPLATE.get());
                    output.accept(PYROKNIGHT_LEGGINGS.get());
                    output.accept(PYROKNIGHT_BOOTS.get());
                    output.accept(WINTERSOLSTICE_HELMET.get());
                    output.accept(WINTERSOLSTICE_CHESTPLATE.get());
                    output.accept(WINTERSOLSTICE_LEGGINGS.get());
                    output.accept(WINTERSOLSTICE_BOOTS.get());
                })
                .build();
    }

    private ModItems() {
    }
}