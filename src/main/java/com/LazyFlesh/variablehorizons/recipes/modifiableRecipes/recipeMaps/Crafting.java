package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static gregtech.api.enums.Mods.IronChests;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

import com.LazyFlesh.variablehorizons.api.VHItemList;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.CraftingDraft;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTModHandler;
import gregtech.api.util.GTOreDictUnificator;

public class Crafting implements Runnable {

    @Override
    public void run() {
        if (IronChests.isModLoaded()) {
            RecipeModifiers.defineBase(
                "crafting/manufacturing_table",
                () -> CraftingDraft.shaped(VHItemList.ManufacturingTable.get(1))
                    .pattern("SPS", "GTG", "SCS")
                    .where('S', GTOreDictUnificator.get(OrePrefixes.screw, Materials.Tin, 1))
                    .where('P', GTOreDictUnificator.get(OrePrefixes.plate, Materials.Iron, 1))
                    .where('G', GTOreDictUnificator.get(OrePrefixes.gearGt, Materials.Wood, 1))
                    .where('T', new ItemStack(Blocks.crafting_table, 1))
                    .where('C', GTModHandler.getModItem(IronChests.ID, "BlockIronChest", 1, 0)));
        }
    }
}
