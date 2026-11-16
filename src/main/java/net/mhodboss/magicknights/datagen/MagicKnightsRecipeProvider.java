package net.mhodboss.magicknights.datagen;

import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.mhodboss.magicknights.MagicKnights;
import net.mhodboss.magicknights.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.concurrent.CompletableFuture;

/**
 * Generates the recipes that upgrade Iron's Spells pyromancer armor into Pyroknight armor.
 *
 * <p>Each piece gets two recipes:
 * <ul>
 *   <li>A <em>smithing</em> recipe — fire rune + pyromancer piece + arcane essence in a
 *       smithing table. This is the intended upgrade path.</li>
 *   <li>A <em>shapeless crafting</em> recipe — the same three ingredients in any 3x3 grid,
 *       for players who never touch a smithing table.</li>
 * </ul>
 *
 * <p>The base armor, fire rune and arcane essence all come from Iron's Spells, so this provider
 * depends only on that mod's registry — not on its datagen — and can be read in isolation.
 */
public class MagicKnightsRecipeProvider extends RecipeProvider {

    public MagicKnightsRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        upgrade(recipeOutput, ArmorItem.Type.HELMET,
                ItemRegistry.PYROMANCER_HELMET, ModItems.PYROKNIGHT_HELMET);
        upgrade(recipeOutput, ArmorItem.Type.CHESTPLATE,
                ItemRegistry.PYROMANCER_CHESTPLATE, ModItems.PYROKNIGHT_CHESTPLATE);
        upgrade(recipeOutput, ArmorItem.Type.LEGGINGS,
                ItemRegistry.PYROMANCER_LEGGINGS, ModItems.PYROKNIGHT_LEGGINGS);
        upgrade(recipeOutput, ArmorItem.Type.BOOTS,
                ItemRegistry.PYROMANCER_BOOTS, ModItems.PYROKNIGHT_BOOTS);
    }

    /**
     * Emits the smithing + crafting recipes for one armor slot.
     *
     * <p>The result id is {@code magic_knights:pyroknight_<slot>}; the two recipes are suffixed
     * {@code _smithing} and {@code _crafting}, matching the convention Iron's Spells uses for its
     * own school armor, so the two upgrade paths read as one family.
     */
    private static void upgrade(RecipeOutput output, ArmorItem.Type type,
                                DeferredHolder<Item, Item> baseArmor,
                                DeferredItem<ArmorItem> resultItem) {
        ResourceLocation resultId = ResourceLocation.fromNamespaceAndPath(
                MagicKnights.MODID, "pyroknight_" + type.getName());

        Item result = resultItem.get();
        Ingredient base = Ingredient.of(baseArmor.get());
        Ingredient rune = Ingredient.of(ItemRegistry.FIRE_RUNE.get());
        Ingredient essence = Ingredient.of(ItemRegistry.ARCANE_ESSENCE.get());
        ItemStack resultStack = result.getDefaultInstance();

        output.accept(resultId.withSuffix("_smithing"),
                new SmithingTransformRecipe(rune, base, essence, resultStack),
                null);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, resultStack)
                .requires(base)
                .requires(rune)
                .requires(essence)
                .unlockedBy("has_pyromancer_armor", has(baseArmor.get()))
                .save(output, resultId.withSuffix("_crafting"));
    }
}