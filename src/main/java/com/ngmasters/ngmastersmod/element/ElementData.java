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
    private final int luminance;

    public ElementData(String name, String symbol, int atomicNumber, double abundance, boolean isMetal, int color, double hardness, double toughness, int luminance) {
        this.name = name;
        this.symbol = symbol;
        this.atomicNumber = atomicNumber;
        this.abundance = abundance;
        this.isMetal = isMetal;
        this.color = color;
        this.hardness = hardness;
        this.toughness = toughness;
        this.luminance = luminance;
        this.rarity = calculateRarity(abundance);
    }

    private OreRarity calculateRarity(double abundance) {
        if (abundance >= 1000) return OreRarity.COMMON;      // Muito comum (ex: Alumínio, Titânio)
        if (abundance >= 100) return OreRarity.UNCOMMON;     // Comum (ex: Manganês, Bário)
        if (abundance >= 10) return OreRarity.RARE;          // Raro (ex: Níquel, Zinco)
        if (abundance >= 1) return OreRarity.VERY_RARE;      // Muito raro (ex: Estanho, Tungstênio)
        if (abundance >= 0.1) return OreRarity.EPIC;         // Épico (ex: Índio, Cádmio)
        return OreRarity.LEGENDARY;                          // Lendário (ex: Platina, Ródio)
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
    public int getLuminance() { return luminance; }

    /**
     * Parâmetros de geração e drop por raridade.
     * veinsPerChunk >= 1: quantos veios por chunk.
     * veinsPerChunk == 0: 1 veio a cada {@code chunksPerVein} chunks (usa spawnChance = 1/chunksPerVein).
     */
    public enum OreRarity {
        //            veios, 1 a cada N chunks, tamanho, minY, maxY, drop extra
        COMMON(       3, 1,  8, -64, 128, 0.05f),
        UNCOMMON(     2, 1,  6, -64,  96, 0.10f),
        RARE(         1, 1,  5, -64,  64, 0.15f),
        VERY_RARE(    0, 2,  4, -64,  32, 0.25f),
        EPIC(         0, 4,  3, -64,   0, 0.50f),
        LEGENDARY(    0, 10, 3, -64,  16, 1.00f);

        private final int veinsPerChunk;
        private final int chunksPerVein;
        private final int veinSize;
        private final int minY;
        private final int maxY;
        private final float extraDropChance;

        OreRarity(int veinsPerChunk, int chunksPerVein, int veinSize, int minY, int maxY, float extraDropChance) {
            this.veinsPerChunk = veinsPerChunk;
            this.chunksPerVein = chunksPerVein;
            this.veinSize = veinSize;
            this.minY = minY;
            this.maxY = maxY;
            this.extraDropChance = extraDropChance;
        }

        public int getVeinsPerChunk() { return veinsPerChunk; }
        public int getChunksPerVein() { return chunksPerVein; }
        public int getVeinSize() { return veinSize; }
        public int getMinY() { return minY; }
        public int getMaxY() { return maxY; }
        /** Chance de um chunk ter pelo menos um veio deste nível (1.0 = sempre). */
        public float getSpawnChance() { return veinsPerChunk > 0 ? 1.0f : 1.0f / chunksPerVein; }
        public float getExtraDropChance() { return extraDropChance; }
    }
}
