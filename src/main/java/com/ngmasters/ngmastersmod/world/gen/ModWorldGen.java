package com.ngmasters.ngmastersmod.world.gen;

import com.ngmasters.ngmastersmod.NgMastersMod;

public class ModWorldGen {
    public static void generateModWorldGen() {
        // A geração de minérios é feita via ModOreGeneration
        ModOreGeneration.registerBiomeModifications();
        NgMastersMod.LOGGER.info("Geração de mundo configurada");
    }
}

