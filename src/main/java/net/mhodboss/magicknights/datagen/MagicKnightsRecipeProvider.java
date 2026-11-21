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

public class MagicKnightsRecipeProvider extends RecipeProvider {

    public MagicKnightsRecipeProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        Ingredient fireRune = Ingredient.of(ItemRegistry.FIRE_RUNE.get());
        Ingredient iceRune = Ingredient.of(ItemRegistry.ICE_RUNE.get());

        // =========================
        // PYROKNIGHT
        // =========================

        upgrade(
                recipeOutput,
                ItemRegistry.PYROMANCER_HELMET,
                ModItems.PYROKNIGHT_HELMET,
                fireRune
        );

        upgrade(
                recipeOutput,
                ItemRegistry.PYROMANCER_CHESTPLATE,
                ModItems.PYROKNIGHT_CHESTPLATE,
                fireRune
        );

        upgrade(
                recipeOutput,
                ItemRegistry.PYROMANCER_LEGGINGS,
                ModItems.PYROKNIGHT_LEGGINGS,
                fireRune
        );

        upgrade(
                recipeOutput,
                ItemRegistry.PYROMANCER_BOOTS,
                ModItems.PYROKNIGHT_BOOTS,
                fireRune
        );

        // =========================
        // WINTER SOLSTICE
        // =========================

        upgrade(
                recipeOutput,
                ItemRegistry.CRYOMANCER_HELMET,
                ModItems.WINTERSOLSTICE_HELMET,
                iceRune
        );

        upgrade(
                recipeOutput,
                ItemRegistry.CRYOMANCER_CHESTPLATE,
                ModItems.WINTERSOLSTICE_CHESTPLATE,
                iceRune
        );

        upgrade(
                recipeOutput,
                ItemRegistry.CRYOMANCER_LEGGINGS,
                ModItems.WINTERSOLSTICE_LEGGINGS,
                iceRune
        );

        upgrade(
                recipeOutput,
                ItemRegistry.CRYOMANCER_BOOTS,
                ModItems.WINTERSOLSTICE_BOOTS,
                iceRune
        );
    }

    private static void upgrade(
            RecipeOutput output,
            DeferredHolder<Item, Item> baseArmor,
            DeferredItem<ArmorItem> resultItem,
            Ingredient rune
    ) {

        ResourceLocation resultId =
                ResourceLocation.fromNamespaceAndPath(
                        MagicKnights.MODID,
                        resultItem.getId().getPath()
                );

        Item result = resultItem.get();

        Ingredient base = Ingredient.of(baseArmor.get());
        Ingredient essence = Ingredient.of(ItemRegistry.ARCANE_ESSENCE.get());

        ItemStack resultStack = result.getDefaultInstance();

        output.accept(
                resultId.withSuffix("_smithing"),
                new SmithingTransformRecipe(
                        rune,
                        base,
                        essence,
                        resultStack
                ),
                null
        );

        ShapelessRecipeBuilder.shapeless(
                        RecipeCategory.MISC,
                        resultStack
                )
                .requires(base)
                .requires(rune)
                .requires(essence)
                .unlockedBy(
                        "has_base_armor",
                        has(baseArmor.get())
                )
                .save(
                        output,
                        resultId.withSuffix("_crafting")
                );
    }
}