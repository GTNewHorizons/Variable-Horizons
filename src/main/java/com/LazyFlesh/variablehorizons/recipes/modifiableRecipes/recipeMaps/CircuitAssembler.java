package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.circuitCostMultiplier;
import static com.LazyFlesh.variablehorizons.variants.VariantNames.ALTERED_PRICING;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.recipe.RecipeMaps.circuitAssemblerRecipes;
import static gregtech.api.util.GTRecipeBuilder.HALF_INGOTS;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeDraft;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.enums.TierEU;
import gregtech.api.objects.SubstituteFluidStack;
import gregtech.api.util.GTModHandler;
import gregtech.api.util.GTOreDictUnificator;
import gregtech.api.util.GTRecipeConstants;

public class CircuitAssembler implements Runnable {

    private static final String[] SMD_STRING = new String[] { "", "_smd", "_smd_advanced", "_smd_optical" };

    @Override
    public void run() {

        RecipeModifiers.defineBase(
            "circuitassembler/electronic_circuit_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Coated_Basic.get(1L),
                    ItemList.Circuit_Parts_ResistorSMD.get(2),
                    GTOreDictUnificator.get(OrePrefixes.wireGt01, Materials.RedAlloy, 2),
                    ItemList.Circuit_Parts_Vacuum_Tube.get(2L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .itemOutputs(GTModHandler.getModItem(IndustrialCraft2.ID, "itemPartCircuit", 1, 0))
                .duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2));

        RecipeModifiers
            .modify("circuitassembler/electronic_circuit", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Parts_Vacuum_Tube.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/electronic_circuit_smd", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Parts_Vacuum_Tube.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.defineBase(
            "circuitassembler/good_electronic_circuit_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Phenolic_Good.get(1),
                    GTModHandler.getModItem(IndustrialCraft2.ID, "itemPartCircuit", 2, 0),
                    ItemList.Circuit_Parts_DiodeSMD.get(2),
                    GTOreDictUnificator.get(OrePrefixes.wireGt01, Materials.Copper, 2L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .itemOutputs(ItemList.Circuit_Good.get(1))
                .duration(15 * SECONDS)
                .eut(TierEU.RECIPE_LV));

        RecipeModifiers.modify(
            "circuitassembler/good_electronic_circuit_smd",
            VariantNames.ALTERED_PRICING,
            RecipePhase.SCALE,
            d -> {
                d.scaleAllInputsBalanced(
                    circuitCostMultiplier,
                    GTModHandler.getModItem(IndustrialCraft2.ID, "itemPartCircuit", 1, 0));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/good_electronic_circuit", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    circuitCostMultiplier,
                    GTModHandler.getModItem(IndustrialCraft2.ID, "itemPartCircuit", 1, 0));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.defineBase(
            "circuitassembler/integrated_logic_circuit_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Coated_Basic.get(1),
                    ItemList.Circuit_Chip_ILC.get(1),
                    ItemList.Circuit_Parts_ResistorSMD.get(2),
                    ItemList.Circuit_Parts_DiodeSMD.get(2),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Copper, 2L),
                    GTOreDictUnificator.get(OrePrefixes.bolt, Materials.Tin, 2L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .itemOutputs(ItemList.Circuit_Basic.get(1))
                .duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2));

        RecipeModifiers
            .modify("circuitassembler/integrated_logic_circuit", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modify(
            "circuitassembler/integrated_logic_circuit_smd",
            VariantNames.ALTERED_PRICING,
            RecipePhase.SCALE,
            d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.defineBase(
            "circuitassembler/microprocessor_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                    ItemList.Circuit_Chip_CPU.get(1L),
                    ItemList.Circuit_Parts_ResistorSMD.get(2),
                    ItemList.Circuit_Parts_CapacitorSMD.get(2),
                    ItemList.Circuit_Parts_TransistorSMD.get(2),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Copper, 2))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .itemOutputs(ItemList.Circuit_Microprocessor.get(2))
                .metadata(GTRecipeConstants.CLEANROOM, true)
                .duration(10 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2));

        RecipeModifiers
            .modify("circuitassembler/microprocessor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/microprocessor_smd", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.defineBase(
            "circuitassembler/good_integrated_logic_circuit_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Phenolic_Good.get(1),
                    ItemList.Circuit_Basic.get(2),
                    ItemList.Circuit_Parts_ResistorSMD.get(4),
                    ItemList.Circuit_Parts_DiodeSMD.get(4),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Gold, 4L),
                    GTOreDictUnificator.get(OrePrefixes.bolt, Materials.Silver, 4L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .itemOutputs(ItemList.Circuit_Integrated_Good.get(1))
                .duration(20 * SECONDS)
                .eut(TierEU.RECIPE_LV / 5 * 4));

        RecipeModifiers.defineBase(
            "circuitassembler/advanced_circuit_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Integrated_Good.get(1L),
                    ItemList.Circuit_Chip_ILC.get(2L),
                    ItemList.Circuit_Chip_Ram.get(2L),
                    ItemList.Circuit_Parts_TransistorSMD.get(4),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Electrum, 8),
                    GTOreDictUnificator.get(OrePrefixes.bolt, Materials.AnnealedCopper, 8))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .itemOutputs(GTModHandler.getIC2Item("advancedCircuit", 1L))
                .duration(40 * SECONDS)
                .eut(TierEU.RECIPE_LV));

        RecipeModifiers.defineBase(
            "circuitassembler/integrated_processor_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                    ItemList.Circuit_Chip_CPU.get(1L),
                    ItemList.Circuit_Parts_ResistorSMD.get(4),
                    ItemList.Circuit_Parts_DiodeSMD.get(4),
                    ItemList.Circuit_Parts_TransistorSMD.get(4),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.RedAlloy, 4))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .itemOutputs(ItemList.Circuit_Processor.get(1L))
                .metadata(GTRecipeConstants.CLEANROOM, true)
                .duration(10 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2));

        RecipeModifiers.defineBase(
            "circuitassembler/processor_assembly_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                    ItemList.Circuit_Processor.get(2L),
                    ItemList.Circuit_Parts_InductorSMD.get(4),
                    ItemList.Circuit_Parts_CapacitorSMD.get(8),
                    ItemList.Circuit_Chip_Ram.get(4L),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.RedAlloy, 8))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .itemOutputs(ItemList.Circuit_Advanced.get(1L))
                .metadata(GTRecipeConstants.CLEANROOM, true)
                .duration(20 * SECONDS)
                .eut(TierEU.RECIPE_MV));

        RecipeModifiers.defineBase(
            "circuitassembler/workstation_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                    ItemList.Circuit_Advanced.get(2L),
                    ItemList.Circuit_Parts_DiodeSMD.get(4),
                    ItemList.Circuit_Chip_Ram.get(8L),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Electrum, 16),
                    GTOreDictUnificator.get(OrePrefixes.bolt, Materials.BlueAlloy, 16))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .itemOutputs(ItemList.Circuit_Data.get(1L))
                .metadata(GTRecipeConstants.CLEANROOM, true)
                .duration(20 * SECONDS)
                .eut(TierEU.RECIPE_MV));

        RecipeModifiers.defineBase(
            "circuitassembler/mainframe_smd",
            () -> RecipeDraft.of(circuitAssemblerRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.frameGt, Materials.Aluminium, 2),
                    ItemList.Circuit_Data.get(2),
                    ItemList.Circuit_Parts_InductorSMD.get(12),
                    ItemList.Circuit_Parts_CapacitorSMD.get(24),
                    ItemList.Circuit_Chip_Ram.get(16L),
                    GTOreDictUnificator.get(OrePrefixes.wireGt01, Materials.AnnealedCopper, 24))
                .fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS))
                .itemOutputs(ItemList.Circuit_Elite.get(1L))
                .metadata(GTRecipeConstants.CLEANROOM, true)
                .duration(80 * SECONDS)
                .eut(TierEU.RECIPE_HV));

        for (int i = 0; i < 4; i++) {
            // Up to advanced SMD
            if (i < 3) {
                RecipeModifiers.modify(
                    "circuitassembler/good_integrated_logic_circuit" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Integrated.get(2));
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/advanced_circuit" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Integrated_Good.get(1));
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/integrated_processor" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier);
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/processor_assembly" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Processor.get(2L));
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/workstation" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Advanced.get(2L));
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/mainframe" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Data.get(2L));
                        d.itemIn()
                            .condenseAll();
                    });
                // no more non-SMDs
                if (i > 0) {
                    RecipeModifiers.modify(
                        "circuitassembler/nano_processor" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(circuitCostMultiplier);
                            d.itemIn()
                                .condenseAll();
                        });

                    RecipeModifiers.modify(
                        "circuitassembler/nano_assembly" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Nanoprocessor.get(2L));
                            d.itemIn()
                                .condenseAll();
                        });

                    RecipeModifiers.modify(
                        "circuitassembler/nano_computer" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Nanocomputer.get(2L));
                            d.itemIn()
                                .condenseAll();
                        });

                    RecipeModifiers.modify(
                        "circuitassembler/nano_mainframe" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Elitenanocomputer.get(2L));
                            d.itemIn()
                                .condenseAll();
                        });

                    RecipeModifiers.modify(
                        "circuitassembler/quantum_processor" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(circuitCostMultiplier);
                            d.itemIn()
                                .condenseAll();
                        });

                    RecipeModifiers.modify(
                        "circuitassembler/quantum_assembly" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Quantumprocessor.get(2L));
                            d.itemIn()
                                .condenseAll();
                        });

                    RecipeModifiers.modify(
                        "circuitassembler/quantum_computer" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Quantumcomputer.get(2L));
                            d.itemIn()
                                .condenseAll();
                        });

                    RecipeModifiers.modify(
                        "circuitassembler/quantum_mainframe" + SMD_STRING[i],
                        VariantNames.ALTERED_PRICING,
                        RecipePhase.SCALE,
                        d -> {
                            d.scaleAllInputsBalanced(
                                circuitCostMultiplier,
                                ItemList.Circuit_Masterquantumcomputer.get(2L));
                            d.itemIn()
                                .condenseAll();
                        });
                }
            }

            // Advanced & optical SMD
            if (i > 0) {
                RecipeModifiers.modify(
                    "circuitassembler/wetware_processor" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier);
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/wetware_assembly" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Neuroprocessor.get(2));
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/wetware_computer" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Wetwarecomputer.get(2));
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/bio_processor" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier);
                        d.itemIn()
                            .condenseAll();
                    });

                RecipeModifiers.modify(
                    "circuitassembler/bio_assembly" + SMD_STRING[i],
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Bioprocessor.get(2));
                        d.itemIn()
                            .condenseAll();
                    });
            }
        }

        RecipeModifiers
            .modify("circuitassembler/integrated_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/nano_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/quantum_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/crystal_processor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/crystal_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/crystal_assembly", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Crystalprocessor.get(2));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/crystal_computer", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Crystalcomputer.get(2));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/crystal_mainframe", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Ultimatecrystalcomputer.get(2));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/wetware_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/bio_processor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modify("circuitassembler/optical_processor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        // NAND Chip Array
        for (int i = 0; i < 6; i++) {
            RecipeModifiers
                .modify("circuitassembler/nand_chip_array_" + i, VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(circuitCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers
            .modify("circuitassembler/microprocessor_soc", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });
    }
}
