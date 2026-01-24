package com.ngmasters.ngmastersmod.item;

import com.ngmasters.ngmastersmod.element.ElementData;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

public class ModToolMaterial implements ToolMaterial {
    private final ElementData element;

    public ModToolMaterial(ElementData element) {
        this.element = element;
    }

    @Override
    public int getDurability() {
        // Durabilidade baseada na tenacidade real (toughness)
        // Escala: 0.1 (Sódio) ~ 40 usos | 9.5 (Tungstênio) ~ 3800 usos
        return (int) (element.getToughness() * 400);
    }

    @Override
    public float getMiningSpeedMultiplier() {
        // Velocidade baseada na dureza Mohs
        // Escala: 0.5 (Sódio) ~ 2.0x | 8.5 (Crômio) ~ 17.0x
        return (float) (element.getHardness() * 2.0f + 1.0f);
    }

    @Override
    public float getAttackDamage() {
        // Dano baseado na dureza do material
        return (float) (element.getHardness() * 0.7f);
    }

    @Override
    public int getMiningLevel() {
        // Nível de mineração (0=Madeira, 1=Pedra, 2=Ferro, 3=Diamante, 4=Netherite)
        // Agora baseado na dureza Mohs: < 2: Nível 1 | < 4: Nível 2 | < 6: Nível 3 | > 6: Nível 4
        if (element.getHardness() < 2.0) return 1;
        if (element.getHardness() < 4.0) return 2;
        if (element.getHardness() < 6.0) return 3;
        return 4;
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
