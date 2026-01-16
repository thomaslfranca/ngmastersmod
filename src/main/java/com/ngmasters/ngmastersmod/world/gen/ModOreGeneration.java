package com.ngmasters.ngmastersmod.world.gen;

import com.ngmasters.ngmastersmod.NgMastersMod;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

import java.util.HashMap;
import java.util.Map;

public class ModOreGeneration {
    // This map is no longer strictly needed as we directly add features to biomes,
    // but keeping it for potential future direct access if required.
    private static final Map<String, RegistryKey<PlacedFeature>> PLACED_ORE_FEATURES = new HashMap<>();

    public static void registerBiomeModifications() {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            String nameLower = symbol.toLowerCase();

            // Register normal ore
            RegistryKey<PlacedFeature> normalOrePlacedFeatureKey = ModPlacedFeatures.of(nameLower + "_ore_placed");
            BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                    GenerationStep.Feature.UNDERGROUND_ORES, normalOrePlacedFeatureKey);
            PLACED_ORE_FEATURES.put(nameLower + "_ore", normalOrePlacedFeatureKey);


            // Register deepslate ore
            RegistryKey<PlacedFeature> deepslateOrePlacedFeatureKey = ModPlacedFeatures.of("deepslate_" + nameLower + "_ore_placed");
            BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                    GenerationStep.Feature.UNDERGROUND_ORES, deepslateOrePlacedFeatureKey);
            PLACED_ORE_FEATURES.put("deepslate_" + nameLower + "_ore", deepslateOrePlacedFeatureKey);
        });

        NgMastersMod.LOGGER.info("Geração de minérios para " + PLACED_ORE_FEATURES.size() / 2 + " elementos configurada.");
    }
}