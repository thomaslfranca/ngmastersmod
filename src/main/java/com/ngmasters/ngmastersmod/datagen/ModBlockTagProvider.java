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

            getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                    .add(ore).add(deepslate).add(raw).add(metal);

            // Requisitos baseados na raridade
            int rarityIndex = element.getRarity().ordinal();
            
            if (rarityIndex >= 4) { // EPIC e LEGENDARY
                getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL).add(ore).add(deepslate);
            } else if (rarityIndex >= 2) { // RARE e VERY_RARE
                getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL).add(ore).add(deepslate);
            } else { // COMMON e UNCOMMON
                getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL).add(ore).add(deepslate);
            }
        });
    }
}
