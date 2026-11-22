package com.ngmasters.ngmastersmod.item;

import com.ngmasters.ngmastersmod.element.ElementData;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

public class ModToolMaterial implements ToolMaterial {
    private final ElementData element;

    public ModToolMaterial(ElementData element) {
        this.element = element;
    }

    // Referência vanilla: ferro 250 usos / 6x / nível 2, diamante 1561 / 8x / nível 3,
    // netherite 2031 / 9x / nível 4.

    @Override
    public int getDurability() {
        // Baseada na tenacidade real: Sódio (0.1) ~ 52 usos | Tungstênio (9.5) ~ 1932 usos
        return (int) (32 + element.getToughness() * 200);
    }

    @Override
    public float getMiningSpeedMultiplier() {
        // Baseada na dureza Mohs: Sódio (0.5) ~ 2.5x | Crômio (8.5) ~ 9.7x (teto 10x)
        return (float) Math.min(10.0, 2.0 + element.getHardness() * 0.9);
    }

    @Override
    public float getAttackDamage() {
        // Bônus de dano pela dureza: Crômio ~ 3.8 (netherite é 4.0)
        return (float) (element.getHardness() * 0.45);
    }

    @Override
    public int getMiningLevel() {
        // 0=Madeira, 1=Pedra, 2=Ferro, 3=Diamante. Nenhum metal chega ao nível de netherite.
        double h = element.getHardness();
        if (h < 1.5) return 0;   // metais alcalinos moles (Na, K, Rb, Cs)
        if (h < 3.5) return 1;
        if (h < 6.0) return 2;
        return 3;
    }

    @Override
    public int getEnchantability() {
        return 10 + (element.getRarity().ordinal() * 2);
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(ModItems.getElementItems(element.getSymbol()).ingot);
    }
}
