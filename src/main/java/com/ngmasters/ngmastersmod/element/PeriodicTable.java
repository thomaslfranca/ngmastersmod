package com.ngmasters.ngmastersmod.element;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Tabela periódica com dados de abundância na crosta terrestre
 * Valores em ppm (partes por milhão)
 * Fonte aproximada: dados geológicos da crosta terrestre
 */
public class PeriodicTable {
    private static final Map<String, ElementData> ELEMENTS = new HashMap<>();

    /** Metais que já existem no Minecraft vanilla — não registrados pelo mod. */
    private static final Set<String> VANILLA_METALS = Set.of("Fe", "Cu", "Au");

    /** Elementos sem variante de minério em deepslate (sem textura). */
    private static final Set<String> NO_DEEPSLATE_ORE = Set.of("Ir");

    private static void registerElement(String name, String symbol, int atomicNumber, double abundance, boolean isMetal, int color, double hardness, double toughness, int luminance) {
        ELEMENTS.put(symbol, new ElementData(name, symbol, atomicNumber, abundance, isMetal, color, hardness, toughness, luminance));
    }

    private static void registerElement(String name, String symbol, int atomicNumber, double abundance, boolean isMetal, int color, double hardness, double toughness) {
        registerElement(name, symbol, atomicNumber, abundance, isMetal, color, hardness, toughness, 0);
    }

    static {
        // Colors: approximate hex values

        registerElement("Aluminium", "Al", 13, 82300.0, true, 0xE5E5E5, 2.75, 4.0);
        registerElement("Calcium", "Ca", 20, 41500.0, true, 0xFFF5E1, 1.75, 2.0);
        registerElement("Sodium", "Na", 11, 23000.0, true, 0xE6E6E6, 0.5, 0.2);
        registerElement("Potassium", "K", 19, 20900.0, true, 0xFFE4E1, 0.4, 0.1);
        registerElement("Magnesium", "Mg", 12, 23300.0, true, 0xF0F0F0, 2.5, 3.0);
        registerElement("Titanium", "Ti", 22, 5650.0, true, 0xC6C6C6, 6.0, 9.0);
        registerElement("Manganese", "Mn", 25, 950.0, true, 0x9B9B9B, 6.0, 5.0);
        registerElement("Barium", "Ba", 56, 425.0, true, 0xE0E0D0, 1.25, 1.5);
        registerElement("Strontium", "Sr", 38, 370.0, true, 0xEAD9D9, 1.5, 1.8);
        registerElement("Zirconium", "Zr", 40, 165.0, true, 0xE0E0E0, 5.0, 7.0);
        registerElement("Vanadium", "V", 23, 120.0, true, 0x959595, 7.0, 8.0);
        registerElement("Chromium", "Cr", 24, 102.0, true, 0xDAE5E5, 8.5, 6.0);
        registerElement("Nickel", "Ni", 28, 84.0, true, 0xE3E3E3, 4.0, 7.0);
        registerElement("Zinc", "Zn", 30, 70.0, true, 0xD0D0D0, 2.5, 3.5);

        registerElement("Cobalt", "Co", 27, 25.0, true, 0x4D5C96, 5.0, 7.0);
        registerElement("Lead", "Pb", 82, 14.0, true, 0x565656, 1.5, 1.5);
        registerElement("Gallium", "Ga", 31, 19.0, true, 0xBDBDBD, 1.5, 1.0);
        registerElement("Thallium", "Tl", 81, 0.85, true, 0xA3A3A3, 1.2, 1.2);
        registerElement("Bismuth", "Bi", 83, 0.0085, true, 0xF0E0D0, 2.25, 1.5);
        registerElement("Indium", "In", 49, 0.25, true, 0xD9D9D9, 1.2, 1.0);
        registerElement("Tin", "Sn", 50, 2.3, true, 0xD6D6D6, 1.5, 1.8);
        registerElement("Cadmium", "Cd", 48, 0.15, true, 0xEBEBEB, 2.0, 2.0);
        registerElement("Antimony", "Sb", 51, 0.2, true, 0xC2C2C2, 3.0, 2.0);
        registerElement("Mercury", "Hg", 80, 0.085, true, 0xB5B5B5, 1.5, 0.5);
        registerElement("Silver", "Ag", 47, 0.075, true, 0xEEEEEE, 2.5, 2.5);
        registerElement("Palladium", "Pd", 46, 0.015, true, 0xDEDEDE, 4.75, 5.0);
        registerElement("Platinum", "Pt", 78, 0.005, true, 0xE5E5E5, 3.5, 6.0);
        registerElement("Rhodium", "Rh", 45, 0.001, true, 0xDEDEDE, 6.0, 6.0);
        registerElement("Ruthenium", "Ru", 44, 0.001, true, 0xD9D9D9, 6.5, 6.0);
        registerElement("Yttrium", "Y", 39, 33.0, true, 0xE0E0E0, 3.0, 3.5);
        registerElement("Lanthanum", "La", 57, 39.0, true, 0xE8E8E8, 2.5, 3.0);
        registerElement("Cerium", "Ce", 58, 66.5, true, 0xE8E8C0, 2.5, 3.0);
        registerElement("Praseodymium", "Pr", 59, 9.2, true, 0xE0E0A0, 2.5, 3.0);
        registerElement("Neodymium", "Nd", 60, 41.5, true, 0xD8D8D8, 2.5, 3.0);
        registerElement("Samarium", "Sm", 62, 7.05, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Europium", "Eu", 63, 2.0, true, 0xD0D0D0, 2.0, 2.0);
        registerElement("Gadolinium", "Gd", 64, 6.2, true, 0xD0D0D0, 4.5, 4.0);
        registerElement("Terbium", "Tb", 65, 1.2, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Dysprosium", "Dy", 66, 5.2, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Holmium", "Ho", 67, 1.3, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Erbium", "Er", 68, 3.5, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Thulium", "Tm", 69, 0.52, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Ytterbium", "Yb", 70, 3.2, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Lutetium", "Lu", 71, 0.8, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Scandium", "Sc", 21, 22.0, true, 0xD0D0D0, 2.5, 3.0);
        registerElement("Hafnium", "Hf", 72, 3.0, true, 0xD0D0D0, 5.5, 6.0);
        registerElement("Tantalum", "Ta", 73, 2.0, true, 0x8080A0, 6.5, 9.0);
        registerElement("Tungsten", "W", 74, 1.25, true, 0x909090, 7.5, 9.5);
        registerElement("Rhenium", "Re", 75, 0.0007, true, 0xA0A0A0, 7.0, 9.0);
        registerElement("Osmium", "Os", 76, 0.0015, true, 0x707090, 7.0, 6.0);
        registerElement("Iridium", "Ir", 77, 0.001, true, 0xA0A0B0, 6.5, 8.0);
        registerElement("Molybdenum", "Mo", 42, 1.2, true, 0x909090, 5.5, 8.0);
        registerElement("Niobium", "Nb", 41, 20.0, true, 0x9090A0, 6.0, 8.0);
        registerElement("Germanium", "Ge", 32, 1.5, true, 0x909090, 6.0, 4.0);
        registerElement("Arsenic", "As", 33, 1.8, true, 0xA0A0A0, 3.5, 2.0);
        registerElement("Rubidium", "Rb", 37, 90.0, true, 0xD0D0D0, 0.3, 0.1);
        registerElement("Cesium", "Cs", 55, 3.0, true, 0xD0D0D0, 0.2, 0.1);
        registerElement("Radium", "Ra", 88, 0.0000009, true, 0xD0D0D0, 1.5, 1.5, 15);
        registerElement("Thorium", "Th", 90, 9.6, true, 0xD0D0D0, 3.0, 5.0);
        registerElement("Protactinium", "Pa", 91, 0.0000014, true, 0xD0D0D0, 5.0, 5.0, 5);
        registerElement("Uranium", "U", 92, 2.7, true, 0x40B040, 6.0, 7.0, 10);
    }

    public static ElementData getElement(String symbol) {
        return ELEMENTS.get(symbol);
    }

    public static Map<String, ElementData> getAllElements() {
        return new HashMap<>(ELEMENTS);
    }

    public static Map<String, ElementData> getAllMetals() {
        Map<String, ElementData> metals = new HashMap<>();
        for (Map.Entry<String, ElementData> entry : ELEMENTS.entrySet()) {
            if (entry.getValue().isMetal() && !VANILLA_METALS.contains(entry.getKey())) {
                metals.put(entry.getKey(), entry.getValue());
            }
        }
        return metals;
    }

    public static boolean hasDeepslateOre(String symbol) {
        return !NO_DEEPSLATE_ORE.contains(symbol);
    }
}

