package com.ngmasters.ngmastersmod;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.item.ModItemGroups;
import com.ngmasters.ngmastersmod.item.ModItems;
import com.ngmasters.ngmastersmod.world.gen.ModWorldGen;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NgMastersMod implements ModInitializer {
    public static final String MOD_ID = "ngmastersmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Inicializando Tabela Periódica Mod - Minérios da Tabela Periódica");

        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModItemGroups.registerItemGroups();
        ModWorldGen.generateModWorldGen();

        LOGGER.info("Tabela Periódica Mod carregado com sucesso!");
    }
}
