package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import com.ngmasters.ngmastersmod.element.ElementData.OreRarity;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup arg) {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            Block ore = ModBlocks.getOreBlock(symbol);
            Block deepslate = ModBlocks.getDeepslateOreBlock(symbol);
            Block raw = ModBlocks.getRawOreBlock(symbol);
            Block metal = ModBlocks.getMetalBlock(symbol);

            var pickaxeMineable = getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                    .add(ore).add(raw).add(metal);
            if (deepslate != null) {
                pickaxeMineable.add(deepslate);
            }

            int rarityIndex = element.getRarity().ordinal();

            if (rarityIndex >= 2) {
                var ironTool = getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL).add(ore);
                if (deepslate != null) {
                    ironTool.add(deepslate);
                }
            } else {
                var stoneTool = getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL).add(ore);
                if (deepslate != null) {
                    stoneTool.add(deepslate);
                }
            }
        });
    }
}
