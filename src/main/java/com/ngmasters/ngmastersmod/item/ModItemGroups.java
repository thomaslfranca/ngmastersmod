package com.ngmasters.ngmastersmod.item;

import com.ngmasters.ngmastersmod.NgMastersMod;
import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.Comparator;

public class ModItemGroups {
    public static final ItemGroup PERIODIC_TABLE = Registry.register(
            Registries.ITEM_GROUP,
            new Identifier(NgMastersMod.MOD_ID, "periodic_table"),
            FabricItemGroup.builder()
                    .displayName(Text.translatable("itemGroup.ngmastersmod"))
                    .icon(() -> new ItemStack(ModItems.getElementItems("Pt").ingot))
                    .entries((displayContext, entries) ->
                            PeriodicTable.getAllMetals().entrySet().stream()
                                    .sorted(Comparator.comparingInt(entry -> entry.getValue().getAtomicNumber()))
                                    .forEach(entry -> addElementEntries(entries, entry.getKey())))
                    .build()
    );

    private static void addElementEntries(ItemGroup.Entries entries, String symbol) {
        entries.add(ModBlocks.getOreBlock(symbol));
        if (PeriodicTable.hasDeepslateOre(symbol)) {
            entries.add(ModBlocks.getDeepslateOreBlock(symbol));
        }
        entries.add(ModBlocks.getRawOreBlock(symbol));
        entries.add(ModBlocks.getMetalBlock(symbol));

        ModItems.ElementItemSet items = ModItems.getElementItems(symbol);
        entries.add(items.rawOre);
        entries.add(items.ingot);
        entries.add(items.nugget);
        entries.add(items.dust);
        entries.add(items.sword);
        entries.add(items.pickaxe);
        entries.add(items.axe);
        entries.add(items.shovel);
        entries.add(items.hoe);
    }

    public static void registerItemGroups() {
        NgMastersMod.LOGGER.info("Aba criativa registrada: {}", PERIODIC_TABLE.getDisplayName().getString());
    }
}
