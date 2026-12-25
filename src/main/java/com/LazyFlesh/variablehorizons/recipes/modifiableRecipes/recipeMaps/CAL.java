package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.circuitCostMultiplier;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.util.GTModHandler.getModItem;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.ItemList;

public class CAL implements Runnable {

    private static final String[] SMD_STRING = new String[] { "_smd", "_smd_advanced", "_smd_optical" };

    @Override
    public void run() {
        RecipeModifiers.modify("CAL/good_electronic_circuit", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier, getModItem(IndustrialCraft2.ID, "itemPartCircuit", 32, 0));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/integrated_logic_circuit", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        // SMD & advanced SMD
        for (int i = 0; i < 2; i++) {
            RecipeModifiers.modify(
                "CAL/good_integrated_logic_circuit" + SMD_STRING[i],
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Basic.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers.modify(
                "CAL/integrated_processor" + SMD_STRING[i],
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers.modify(
                "CAL/processor_assembly" + SMD_STRING[i],
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Processor.get(2L));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/workstation" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Advanced.get(2L));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/mainframe" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Data.get(2L));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/nano_processor" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/nano_assembly" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Nanoprocessor.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/nano_computer" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Nanocomputer.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/nano_mainframe" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Elitenanocomputer.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/quantum_processor" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/quantum_assembly" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Quantumprocessor.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/quantum_computer" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Quantumcomputer.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/quantum_mainframe" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Masterquantumcomputer.get(32));
                    d.itemIn()
                        .condenseAll();
                });
        }

        // advanced SMD & optical SMD
        for (int i = 1; i < 3; i++) {

            RecipeModifiers
                .modify("CAL/wetware_processor" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/wetware_assembly" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Neuroprocessor.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/wetware_computer" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Wetwarecomputer.get(32));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/bio_processor" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("CAL/bio_assembly" + SMD_STRING[i], VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Bioprocessor.get(32));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("CAL/integrated_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/nano_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/quantum_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/crystal_processor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/crystal_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/crystal_assembly", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Crystalprocessor.get(32));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/crystal_computer", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Crystalcomputer.get(32));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/crystal_mainframe", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Ultimatecrystalcomputer.get(32));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/wetware_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/bio_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/optical_processor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        // NAND Chip Array
        for (int i = 0; i < 6; i++) {
            RecipeModifiers.modify("CAL/nand_chip_array_" + i, VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });
        }

        RecipeModifiers.modify("CAL/microprocessor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("CAL/microprocessor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });
    }
}
