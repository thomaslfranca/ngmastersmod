package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import com.ngmasters.ngmastersmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;

public class ModBlockLootTableGenerator extends FabricBlockLootTableProvider {
    public ModBlockLootTableGenerator(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            Item raw = ModItems.getElementItems(symbol).rawOre;
            float bonus = element.getRarity().getExtraDropChance();

            addDrop(ModBlocks.getOreBlock(symbol), oreDropsWithBonus(ModBlocks.getOreBlock(symbol), raw, bonus));
            if (PeriodicTable.hasDeepslateOre(symbol)) {
                addDrop(ModBlocks.getDeepslateOreBlock(symbol), oreDropsWithBonus(ModBlocks.getDeepslateOreBlock(symbol), raw, bonus));
            }
            addDrop(ModBlocks.getMetalBlock(symbol));
            addDrop(ModBlocks.getRawOreBlock(symbol));
        });
    }

    /**
     * Drop normal de minério (com Fortuna e Toque de Seda) mais um minério bruto extra
     * com chance definida pela raridade: quanto mais raro o elemento, maior o bônus.
     */
    private LootTable.Builder oreDropsWithBonus(Block ore, Item raw, float chance) {
        return oreDrops(ore, raw).pool(LootPool.builder()
                .rolls(ConstantLootNumberProvider.create(1))
                .conditionally(WITHOUT_SILK_TOUCH)
                .conditionally(RandomChanceLootCondition.builder(chance))
                .with(applyExplosionDecay(ore, ItemEntry.builder(raw))));
    }
}
