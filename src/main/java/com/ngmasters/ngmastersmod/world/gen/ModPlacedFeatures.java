package com.ngmasters.ngmastersmod.world.gen;

import com.ngmasters.ngmastersmod.NgMastersMod;
import com.ngmasters.ngmastersmod.element.ElementData;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModPlacedFeatures {

    // Helper method to create RegistryKey for PlacedFeatures
    public static RegistryKey<PlacedFeature> of(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, new Identifier(NgMastersMod.MOD_ID, name));
    }

    public static void bootstrap(Registerable<PlacedFeature> context) {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            String nameLower = symbol.toLowerCase();

            ElementData.OreRarity rarity = element.getRarity();

            // Comuns: N veios por chunk. Raros: 1 veio a cada N chunks.
            PlacementModifier frequency = rarity.getVeinsPerChunk() > 0
                    ? CountPlacementModifier.of(rarity.getVeinsPerChunk())
                    : RarityFilterPlacementModifier.of(rarity.getChunksPerVein());

            // Comuns espalhados por igual; os demais concentrados no meio da faixa (trapézio, como o vanilla)
            PlacementModifier height = rarity == ElementData.OreRarity.COMMON
                    ? HeightRangePlacementModifier.uniform(YOffset.fixed(rarity.getMinY()), YOffset.fixed(rarity.getMaxY()))
                    : HeightRangePlacementModifier.trapezoid(YOffset.fixed(rarity.getMinY()), YOffset.fixed(rarity.getMaxY()));

            registerPlacedFeature(context, of(nameLower + "_ore_placed"),
                    ModConfiguredFeatures.of(nameLower + "_ore"),
                    frequency,
                    SquarePlacementModifier.of(),
                    height,
                    BiomePlacementModifier.of());
        });
    }

    // Helper method for registering
    public static void registerPlacedFeature(
            Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key,
            RegistryKey<ConfiguredFeature<?, ?>> configuredFeatureKey, PlacementModifier... modifiers) {
        context.register(key, new PlacedFeature(context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE).getOrThrow(configuredFeatureKey), List.of(modifiers)));
    }
}