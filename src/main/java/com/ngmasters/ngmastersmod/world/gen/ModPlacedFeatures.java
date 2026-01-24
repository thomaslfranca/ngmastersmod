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
import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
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

            int veinsPerChunk;
            YOffset minHeight;
            YOffset maxHeight;

            switch (element.getRarity()) {
                case COMMON:
                    veinsPerChunk = 40;
                    minHeight = YOffset.fixed(-64);
                    maxHeight = YOffset.fixed(128);
                    break;
                case UNCOMMON:
                    veinsPerChunk = 30;
                    minHeight = YOffset.fixed(-64);
                    maxHeight = YOffset.fixed(100);
                    break;
                case RARE:
                    veinsPerChunk = 20;
                    minHeight = YOffset.fixed(-64);
                    maxHeight = YOffset.fixed(80);
                    break;
                case VERY_RARE:
                    veinsPerChunk = 15;
                    minHeight = YOffset.fixed(-64);
                    maxHeight = YOffset.fixed(60);
                    break;
                case EPIC:
                    veinsPerChunk = 10;
                    minHeight = YOffset.fixed(-64);
                    maxHeight = YOffset.fixed(40);
                    break;
                case LEGENDARY:
                default:
                    veinsPerChunk = 8;
                    minHeight = YOffset.fixed(-64);
                    maxHeight = YOffset.fixed(20);
                    break;
            }

            // Ensure at least one vein for very rare elements, if spawn chance allows
            if (veinsPerChunk == 0 && element.getRarity().getSpawnChance() > 0) {
                veinsPerChunk = 1;
            }

            // Placed Feature for normal ore
            registerPlacedFeature(context, of(nameLower + "_ore_placed"),
                    ModConfiguredFeatures.of(nameLower + "_ore"),
                    CountPlacementModifier.of(veinsPerChunk),
                    SquarePlacementModifier.of(),
                    HeightRangePlacementModifier.uniform(minHeight, maxHeight));

            // Placed Feature for deepslate ore
            registerPlacedFeature(context, of("deepslate_" + nameLower + "_ore_placed"),
                    ModConfiguredFeatures.of("deepslate_" + nameLower + "_ore"),
                    CountPlacementModifier.of(veinsPerChunk),
                    SquarePlacementModifier.of(),
                    HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(-1))); // Deepslate ores always spawn low
        });
    }

    // Helper method for registering
    public static void registerPlacedFeature(
            Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key,
            RegistryKey<ConfiguredFeature<?, ?>> configuredFeatureKey, PlacementModifier... modifiers) {
        context.register(key, new PlacedFeature(context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE).getOrThrow(configuredFeatureKey), List.of(modifiers)));
    }
}