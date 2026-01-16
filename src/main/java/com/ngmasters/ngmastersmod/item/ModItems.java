package com.ngmasters.ngmastersmod.item;

import com.ngmasters.ngmastersmod.NgMastersMod;
import com.ngmasters.ngmastersmod.element.ElementData;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

public class ModItems {
    // Mapa para armazenar todos os itens de elementos
    private static final Map<String, ElementItemSet> ELEMENT_ITEMS = new HashMap<>();

    public static class ElementItemSet {
        public final Item rawOre;
        public final Item ingot;
        public final Item nugget;
        public final Item dust;
        public final Item sword;
        public final Item pickaxe;
        public final Item axe;
        public final Item shovel;
        public final Item hoe;

        public ElementItemSet(Item rawOre, Item ingot, Item nugget, Item dust, 
                              Item sword, Item pickaxe, Item axe, Item shovel, Item hoe) {
            this.rawOre = rawOre;
            this.ingot = ingot;
            this.nugget = nugget;
            this.dust = dust;
            this.sword = sword;
            this.pickaxe = pickaxe;
            this.axe = axe;
            this.shovel = shovel;
            this.hoe = hoe;
        }
    }

    public static void registerModItems() {
        // Registrar itens para todos os metais da tabela periódica
        for (Map.Entry<String, ElementData> entry : PeriodicTable.getAllMetals().entrySet()) {
            String symbol = entry.getKey();
            ElementData element = entry.getValue();
            
            registerElementItems(symbol, element);
        }

        NgMastersMod.LOGGER.info("Registrados itens para " + ELEMENT_ITEMS.size() + " elementos");
    }

    private static void registerElementItems(String symbol, ElementData element) {
        String nameLower = symbol.toLowerCase();
        
        // Raw Ore (minério bruto)
        Item rawOre = Registry.register(Registries.ITEM,
            new Identifier(NgMastersMod.MOD_ID, "raw_" + nameLower),
            new Item(new FabricItemSettings()));

        // Ingot (lingote)
        Item ingot = Registry.register(Registries.ITEM,
            new Identifier(NgMastersMod.MOD_ID, nameLower + "_ingot"),
            new Item(new FabricItemSettings()));

        // Nugget (pepita)
        Item nugget = Registry.register(Registries.ITEM,
            new Identifier(NgMastersMod.MOD_ID, nameLower + "_nugget"),
            new Item(new FabricItemSettings()));

        // Dust (pó - para alguns elementos)
        Item dust = Registry.register(Registries.ITEM,
            new Identifier(NgMastersMod.MOD_ID, nameLower + "_dust"),
            new Item(new FabricItemSettings()));

        // Tools
        ToolMaterial material = new ModToolMaterial(element);
        
        Item sword = Registry.register(Registries.ITEM, new Identifier(NgMastersMod.MOD_ID, nameLower + "_sword"),
                new SwordItem(material, 3, -2.4f, new FabricItemSettings()));
        Item pickaxe = Registry.register(Registries.ITEM, new Identifier(NgMastersMod.MOD_ID, nameLower + "_pickaxe"),
                new PickaxeItem(material, 1, -2.8f, new FabricItemSettings()));
        Item axe = Registry.register(Registries.ITEM, new Identifier(NgMastersMod.MOD_ID, nameLower + "_axe"),
                new AxeItem(material, 6, -3.0f, new FabricItemSettings()));
        Item shovel = Registry.register(Registries.ITEM, new Identifier(NgMastersMod.MOD_ID, nameLower + "_shovel"),
                new ShovelItem(material, 1.5f, -3.0f, new FabricItemSettings()));
        Item hoe = Registry.register(Registries.ITEM, new Identifier(NgMastersMod.MOD_ID, nameLower + "_hoe"),
                new HoeItem(material, -2, -1.0f, new FabricItemSettings()));

        ELEMENT_ITEMS.put(symbol, new ElementItemSet(rawOre, ingot, nugget, dust, sword, pickaxe, axe, shovel, hoe));
    }

    public static ElementItemSet getElementItems(String symbol) {
        return ELEMENT_ITEMS.get(symbol);
    }

    public static Map<String, ElementItemSet> getAllElementItems() {
        return new HashMap<>(ELEMENT_ITEMS);
    }
}
