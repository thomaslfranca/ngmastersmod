package com.ngmasters.ngmastersmod.element;

/**
 * Classe que armazena dados sobre elementos da tabela periódica
 * Inclui informações sobre raridade na crosta terrestre (ppm - partes por milhão)
 */
public class ElementData {
    private final String name;
    private final String symbol;
    private final int atomicNumber;
    private final double abundance; // Abundância na crosta terrestre em ppm
    private final OreRarity rarity;
    private final boolean isMetal;
    private final int color;

    public ElementData(String name, String symbol, int atomicNumber, double abundance, boolean isMetal, int color) {
        this.name = name;
        this.symbol = symbol;
        this.atomicNumber = atomicNumber;
        this.abundance = abundance;
        this.isMetal = isMetal;
        this.color = color;
        this.rarity = calculateRarity(abundance);
    }

    private OreRarity calculateRarity(double abundance) {
        if (abundance >= 1000) return OreRarity.COMMON;      // Muito comum (ex: Ferro, Alumínio)
        if (abundance >= 100) return OreRarity.UNCOMMON;     // Comum (ex: Titânio, Manganês)
        if (abundance >= 10) return OreRarity.RARE;          // Raro (ex: Cobre, Zinco)
        if (abundance >= 1) return OreRarity.VERY_RARE;      // Muito raro (ex: Prata, Ouro)
        if (abundance >= 0.1) return OreRarity.EPIC;         // Épico (ex: Platina, Paládio)
        return OreRarity.LEGENDARY;                          // Lendário (ex: Ródio, Ítrio)
    }

    public String getName() { return name; }
    public String getSymbol() { return symbol; }
    public int getAtomicNumber() { return atomicNumber; }
    public double getAbundance() { return abundance; }
    public OreRarity getRarity() { return rarity; }
    public boolean isMetal() { return isMetal; }
    public int getColor() { return color; }

    public enum OreRarity {
        COMMON(0.8f, 0.15f),      // 80% chance de spawn, 15% de drop extra
        UNCOMMON(0.5f, 0.10f),    // 50% chance de spawn, 10% de drop extra
        RARE(0.3f, 0.05f),        // 30% chance de spawn, 5% de drop extra
        VERY_RARE(0.15f, 0.02f),  // 15% chance de spawn, 2% de drop extra
        EPIC(0.05f, 0.01f),       // 5% chance de spawn, 1% de drop extra
        LEGENDARY(0.01f, 0.005f); // 1% chance de spawn, 0.5% de drop extra

        private final float spawnChance;
        private final float extraDropChance;

        OreRarity(float spawnChance, float extraDropChance) {
            this.spawnChance = spawnChance;
            this.extraDropChance = extraDropChance;
        }

        public float getSpawnChance() { return spawnChance; }
        public float getExtraDropChance() { return extraDropChance; }
    }
}

