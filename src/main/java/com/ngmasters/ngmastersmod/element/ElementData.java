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
    private final double hardness;  // Dureza Mohs
    private final double toughness; // Resistência/Tenacidade (0.0 a 10.0)

    public ElementData(String name, String symbol, int atomicNumber, double abundance, boolean isMetal, int color, double hardness, double toughness) {
        this.name = name;
        this.symbol = symbol;
        this.atomicNumber = atomicNumber;
        this.abundance = abundance;
        this.isMetal = isMetal;
        this.color = color;
        this.hardness = hardness;
        this.toughness = toughness;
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
    public double getHardness() { return hardness; }
    public double getToughness() { return toughness; }

    public enum OreRarity {
        COMMON(0.8f, 0.05f),      // 80% spawn, 5% extra drop
        UNCOMMON(0.5f, 0.10f),    // 50% spawn, 10% extra drop
        RARE(0.3f, 0.15f),        // 30% spawn, 15% extra drop
        VERY_RARE(0.15f, 0.25f),  // 15% spawn, 25% extra drop
        EPIC(0.05f, 0.50f),       // 5% spawn, 50% extra drop
        LEGENDARY(0.01f, 1.0f);   // 1% spawn, 100% extra drop (sempre dropa bônus)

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

