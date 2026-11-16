package net.mhodboss.magicknights.datagen;

import net.mhodboss.magicknights.MagicKnights;
import net.minecraft.DetectedVersion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * Wires NeoForge's data-generation pass to {@link MagicKnightsRecipeProvider}.
 *
 * <p>Registered as an {@link EventBusSubscriber} on the mod's event bus so the recipe provider
 * runs during {@code gradle runData} (and during IDE data-gen), producing the
 * {@code data/magic_knights/recipes/...} JSON files that describe the pyromancer -> pyroknight
 * upgrade.
 */
@EventBusSubscriber(modid = MagicKnights.MODID)
public class MagicKnightsDataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new MagicKnightsRecipeProvider(output, lookupProvider));

        //pack.mcmeta
        generator.addProvider(true, new PackMetadataGenerator(output).add(PackMetadataSection.TYPE,
                new PackMetadataSection(Component.literal("Resources for Magic Knights"),
                        DetectedVersion.BUILT_IN.getPackVersion(PackType.CLIENT_RESOURCES),
                        Optional.empty())));
    }
}