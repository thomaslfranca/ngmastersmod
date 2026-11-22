package com.ngmasters.ngmastersmod.block;

import com.ngmasters.ngmastersmod.NgMastersMod;
import com.ngmasters.ngmastersmod.element.ElementData;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

public class ModBlocks {
    // Mapa para armazenar todos os blocos de minério
    private static final Map<String, Block> ORE_BLOCKS = new HashMap<>();
    private static final Map<String, Block> DEEPSLATE_ORE_BLOCKS = new HashMap<>();
    private static final Map<String, Block> RAW_ORE_BLOCKS = new HashMap<>();
    private static final Map<String, Block> METAL_BLOCKS = new HashMap<>();

    public static void registerModBlocks() {
        // Registrar blocos para todos os metais
        for (Map.Entry<String, ElementData> entry : PeriodicTable.getAllMetals().entrySet()) {
            String symbol = entry.getKey();
            ElementData element = entry.getValue();
            
            registerElementBlocks(symbol, element);
        }

        NgMastersMod.LOGGER.info("Registrados blocos para " + ORE_BLOCKS.size() + " elementos");
    }

    private static void registerElementBlocks(String symbol, ElementData element) {
        String nameLower = symbol.toLowerCase();
        
        // Bloco de minério normal
        Block oreBlock = Registry.register(Registries.BLOCK,
            new Identifier(NgMastersMod.MOD_ID, nameLower + "_ore"),
            new Block(FabricBlockSettings.copyOf(Blocks.STONE)
                .strength(1.5f, 3.0f)
                .luminance(state -> element.getLuminance())));

        // Bloco de minério em deepslate (opcional por elemento)
        Block deepslateOreBlock = null;
        if (PeriodicTable.hasDeepslateOre(symbol)) {
            deepslateOreBlock = Registry.register(Registries.BLOCK,
                new Identifier(NgMastersMod.MOD_ID, "deepslate_" + nameLower + "_ore"),
                new Block(FabricBlockSettings.copyOf(Blocks.DEEPSLATE)
                    .strength(3.0f, 3.0f)
                    .luminance(state -> element.getLuminance())));
        }

        // Bloco de minério bruto
        Block rawOreBlock = Registry.register(Registries.BLOCK,
            new Identifier(NgMastersMod.MOD_ID, "raw_" + nameLower + "_block"),
            new Block(FabricBlockSettings.copyOf(Blocks.RAW_IRON_BLOCK)
                .strength(5.0f, 6.0f)));

        // Bloco de metal (lingotes)
        Block metalBlock = Registry.register(Registries.BLOCK,
            new Identifier(NgMastersMod.MOD_ID, nameLower + "_block"),
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK)
                .strength(5.0f, 6.0f)));

        registerBlockItem(oreBlock, nameLower + "_ore");
        if (PeriodicTable.hasDeepslateOre(symbol)) {
            registerBlockItem(deepslateOreBlock, "deepslate_" + nameLower + "_ore");
            DEEPSLATE_ORE_BLOCKS.put(symbol, deepslateOreBlock);
        }
        registerBlockItem(rawOreBlock, "raw_" + nameLower + "_block");
        registerBlockItem(metalBlock, nameLower + "_block");

        ORE_BLOCKS.put(symbol, oreBlock);
        RAW_ORE_BLOCKS.put(symbol, rawOreBlock);
        METAL_BLOCKS.put(symbol, metalBlock);
    }

    private static void registerBlockItem(Block block, String name) {
        Registry.register(Registries.ITEM,
                new Identifier(NgMastersMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static Block getOreBlock(String symbol) {
        return ORE_BLOCKS.get(symbol);
    }

    public static Block getDeepslateOreBlock(String symbol) {
        return DEEPSLATE_ORE_BLOCKS.get(symbol);
    }

    public static Block getRawOreBlock(String symbol) {
        return RAW_ORE_BLOCKS.get(symbol);
    }

    public static Block getMetalBlock(String symbol) {
        return METAL_BLOCKS.get(symbol);
    }
}

