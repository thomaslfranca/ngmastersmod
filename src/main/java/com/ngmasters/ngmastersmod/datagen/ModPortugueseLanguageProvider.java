package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import com.ngmasters.ngmastersmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public class ModPortugueseLanguageProvider extends FabricLanguageProvider {
    public ModPortugueseLanguageProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "pt_br");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {
        translationBuilder.add("itemGroup.ngmastersmod", "Tabela Periódica");

        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            String nameWithSymbol = element.getName() + " (" + symbol + ")";
            
            // Itens
            translationBuilder.add(ModItems.getElementItems(symbol).rawOre, "Minério Bruto de " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).ingot, "Lingote de " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).nugget, "Pepita de " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).dust, "Pó de " + nameWithSymbol);
            
            translationBuilder.add(ModItems.getElementItems(symbol).sword, "Espada de " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).pickaxe, "Picareta de " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).axe, "Machado de " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).shovel, "Pá de " + nameWithSymbol);
            translationBuilder.add(ModItems.getElementItems(symbol).hoe, "Enxada de " + nameWithSymbol);

            // Blocos
            translationBuilder.add(ModBlocks.getOreBlock(symbol), "Minério de " + nameWithSymbol);
            if (ModBlocks.getDeepslateOreBlock(symbol) != null) translationBuilder.add(ModBlocks.getDeepslateOreBlock(symbol), "Minério de " + nameWithSymbol + " Profundo");
            translationBuilder.add(ModBlocks.getRawOreBlock(symbol), "Bloco de Minério Bruto de " + nameWithSymbol);
            translationBuilder.add(ModBlocks.getMetalBlock(symbol), "Bloco de " + nameWithSymbol);
        });
    }
}
