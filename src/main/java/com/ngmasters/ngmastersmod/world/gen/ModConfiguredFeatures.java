package com.ngmasters.ngmastersmod.world.gen;

import com.ngmasters.ngmastersmod.NgMastersMod;
import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.feature.OreFeatureConfig;

import java.util.ArrayList;
import java.util.List;

public class ModConfiguredFeatures {

    // Helper method to create RegistryKey for ConfiguredFeatures
    public static RegistryKey<ConfiguredFeature<?, ?>> of(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, new Identifier(NgMastersMod.MOD_ID, name));
    }

    // Rule Tests for ore replacement
    public static final RuleTest STONE_REPLACEABLES = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
    public static final RuleTest DEEPSLATE_REPLACEABLES = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            String nameLower = symbol.toLowerCase();
            int veinSize = element.getRarity().getVeinSize();

            // Um único veio que vira minério de pedra ou de deepslate conforme o bloco substituído
            // (igual ao vanilla). Sem variante deepslate, o veio só aparece em pedra.
            List<OreFeatureConfig.Target> targets = new ArrayList<>();
            targets.add(OreFeatureConfig.createTarget(STONE_REPLACEABLES, ModBlocks.getOreBlock(symbol).getDefaultState()));
            if (PeriodicTable.hasDeepslateOre(symbol)) {
                targets.add(OreFeatureConfig.createTarget(DEEPSLATE_REPLACEABLES, ModBlocks.getDeepslateOreBlock(symbol).getDefaultState()));
            }
            registerConfiguredFeature(context, of(nameLower + "_ore"), Feature.ORE, new OreFeatureConfig(targets, veinSize));
        });
    }

    // Helper method for registering
    public static <FC extends FeatureConfig, F extends Feature<FC>> void registerConfiguredFeature(
            Registerable<ConfiguredFeature<?, ?>> context, RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}
