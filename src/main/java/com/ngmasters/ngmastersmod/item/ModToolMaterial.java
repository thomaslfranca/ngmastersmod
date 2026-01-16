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
        // Durabilidade baseada na raridade: comum (250) até lendária (2500)
        return (element.getRarity().ordinal() + 1) * 350;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return 4.0f + (element.getRarity().ordinal() * 1.5f);
    }

    @Override
    public float getAttackDamage() {
        return 2.0f + element.getRarity().ordinal();
    }

    @Override
    public int getMiningLevel() {
        // Nível de mineração (0=Madeira, 1=Pedra, 2=Ferro, 3=Diamante, 4=Netherite)
        return Math.min(4, element.getRarity().ordinal() + 1);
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
