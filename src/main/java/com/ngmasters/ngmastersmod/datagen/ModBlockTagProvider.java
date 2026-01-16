package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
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
            getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                    .add(ModBlocks.getOreBlock(symbol))
                    .add(ModBlocks.getDeepslateOreBlock(symbol))
                    .add(ModBlocks.getRawOreBlock(symbol))
                    .add(ModBlocks.getMetalBlock(symbol));

            // Define o nível de picareta necessário baseado na raridade (exemplo simplificado)
            getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                    .add(ModBlocks.getOreBlock(symbol))
                    .add(ModBlocks.getDeepslateOreBlock(symbol));
        });
    }
}
