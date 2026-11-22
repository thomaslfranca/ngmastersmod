package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import com.ngmasters.ngmastersmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public class ModEnglishLanguageProvider extends FabricLanguageProvider {
    public ModEnglishLanguageProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "en_us");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {
        translationBuilder.add("itemGroup.ngmastersmod", "Periodic Table");

        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            String nameWithSymbol = element.getName() + " (" + symbol + ")";
            
            // Items
            translationBuilder.add(ModItems.getElementItems(symbol).rawOre, "Raw " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).ingot, nameWithSymbol + " Ingot");
            translationBuilder.add(ModItems.getElementItems(symbol).nugget, nameWithSymbol + " Nugget");
            translationBuilder.add(ModItems.getElementItems(symbol).dust, nameWithSymbol + " Dust");
            
            translationBuilder.add(ModItems.getElementItems(symbol).sword, nameWithSymbol + " Sword");
            translationBuilder.add(ModItems.getElementItems(symbol).pickaxe, nameWithSymbol + " Pickaxe");
            translationBuilder.add(ModItems.getElementItems(symbol).axe, nameWithSymbol + " Axe");
            translationBuilder.add(ModItems.getElementItems(symbol).shovel, nameWithSymbol + " Shovel");
            translationBuilder.add(ModItems.getElementItems(symbol).hoe, nameWithSymbol + " Hoe");

            // Blocks
            translationBuilder.add(ModBlocks.getOreBlock(symbol), nameWithSymbol + " Ore");
            if (ModBlocks.getDeepslateOreBlock(symbol) != null) translationBuilder.add(ModBlocks.getDeepslateOreBlock(symbol), "Deepslate " + nameWithSymbol + " Ore");
            translationBuilder.add(ModBlocks.getRawOreBlock(symbol), "Raw " + nameWithSymbol + " Block");
            translationBuilder.add(ModBlocks.getMetalBlock(symbol), nameWithSymbol + " Block");
        });
    }
}
