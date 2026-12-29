package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.VHRecipeMaps.manufacturingTableRecipes;
import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.circuitCostMultiplier;
import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.miscCostMultiplier;
import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.partCostMultiplier;
import static com.LazyFlesh.variablehorizons.variants.VariantNames.ALTERED_PRICING;
import static com.LazyFlesh.variablehorizons.variants.VariantNames.RECURSION_SQUARED;
import static gregtech.api.enums.Mods.IndustrialCraft2;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeDraft;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import bartworks.system.material.CircuitGeneration.CircuitWraps;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.objects.OreDictItemStack;
import gregtech.api.util.GTModHandler;
import gregtech.api.util.GTOreDictUnificator;
import gregtech.api.util.GTUtility;

public class ManufacturingTable implements Runnable {

    private static final Materials[] TIER_MATS = new Materials[] { Materials.ULV, Materials.LV, Materials.MV,
        Materials.HV, Materials.EV, Materials.IV, Materials.LuV, Materials.ZPM, Materials.UV, Materials.UHV,
        Materials.UEV, Materials.UIV, Materials.UMV, Materials.UXV, Materials.MAX };
    private static final Materials[] DENSE_PLATE_MATS = new Materials[] { Materials.Bronze, Materials.CastIron,
        Materials.Steel, Materials.Aluminium, Materials.Rubber };

    @Override
    public void run() {

        circuitStuff();
        lvParts();
        mvParts();
        hvParts();
        evParts();
        ivParts();
        hulls();
        misc();
    }

    private static void circuitStuff() {
        RecipeModifiers.defineBase(
            "manufacturing/vacuum_tube",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.wireGt01, Materials.Copper, 3L),
                    GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Copper, 2L),
                    ItemList.Circuit_Parts_Glass_Tube.get(1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Steel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.bolt, Materials.RedAlloy, 1L))
                .itemOutputs(ItemList.Circuit_Parts_Vacuum_Tube.get(1L)));

        RecipeModifiers.modify("manufacturing/vacuum_tube", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(circuitCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/electronic_circuit",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    ItemList.Circuit_Parts_Resistor.get(2),
                    GTOreDictUnificator.get(OrePrefixes.itemCasing, Materials.Steel, 1L),
                    ItemList.Circuit_Parts_Vacuum_Tube.get(2),
                    ItemList.Circuit_Board_Coated_Basic.get(1),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.RedAlloy, 3L))
                .itemOutputs(GTModHandler.getModItem(IndustrialCraft2.ID, "itemPartCircuit", 1, 0)));

        RecipeModifiers
            .modify("manufacturing/electronic_circuit", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Parts_Vacuum_Tube.get(2));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.defineBase(
            "manufacturing/good_electronic_circuit",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.wireGt01, Materials.Copper, 2L),
                    GTOreDictUnificator.get(OrePrefixes.itemCasing, Materials.Steel, 1L),
                    GTModHandler.getModItem(IndustrialCraft2.ID, "itemPartCircuit", 3, 0),
                    ItemList.Circuit_Board_Phenolic_Good.get(1),
                    ItemList.Circuit_Parts_Diode.get(2))
                .itemOutputs(ItemList.Circuit_Good.get(1)));

        RecipeModifiers
            .modify("manufacturing/good_electronic_circuit", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    circuitCostMultiplier,
                    GTModHandler.getModItem(IndustrialCraft2.ID, "itemPartCircuit", 1, 0));
                d.itemIn()
                    .condenseAll();
            });

        // Wraps
        {
            for (CircuitWraps partWrap : CircuitWraps.VALUES) {
                RecipeModifiers.defineBase(
                    "manufacturing/wrap_part_" + partWrap.id,
                    () -> RecipeDraft.of(manufacturingTableRecipes)
                        .requireVariants(ALTERED_PRICING)
                        .itemInputs(
                            partWrap.itemSingle.get(16),
                            GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.SolderingAlloy, 4L),
                            GTUtility.getIntegratedCircuit(16))
                        .itemOutputs(partWrap.itemWrap.get(1)));
            }

            for (int i = 0; i < 15; i++) {
                int finalI = i;
                RecipeModifiers.defineBase(
                    "manufacturing/wrap_circuit_" + i,
                    () -> RecipeDraft.of(manufacturingTableRecipes)
                        .requireVariants(ALTERED_PRICING)
                        .itemInputs(
                            GTOreDictUnificator.get(OrePrefixes.circuit, TIER_MATS[finalI], 16L),
                            GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.SolderingAlloy, 4L),
                            GTUtility.getIntegratedCircuit(16))
                        .itemOutputs(GTOreDictUnificator.get(OrePrefixes.wrapCircuit, TIER_MATS[finalI], 1L)));
            }
        }
    }

    private static void lvParts() {
        RecipeModifiers.defineBase(
            "manufacturing/lv_motor_iron",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.IronMagnetic, 1L),
                    new OreDictItemStack("stickAnyIron", 2),
                    new OreDictItemStack("wireGt01AnyCopper", 4),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 2L))
                .itemOutputs(ItemList.Electric_Motor_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_motor_iron", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_motor_steel",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.SteelMagnetic, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Steel, 2L),
                    new OreDictItemStack("wireGt01AnyCopper", 4),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 2L))
                .itemOutputs(ItemList.Electric_Motor_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_motor_steel", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_pump",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_LV.get(1),
                    new OreDictItemStack("ringAnyRubber", 2),
                    GTOreDictUnificator.get(OrePrefixes.rotor, Materials.Tin, 1L),
                    GTOreDictUnificator.get(OrePrefixes.screw, Materials.Tin, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 1L),
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Bronze, 1L))
                .itemOutputs(ItemList.Electric_Pump_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_conveyor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_LV.get(2),
                    new OreDictItemStack("plateAnyRubber", 6),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 1L))
                .itemOutputs(ItemList.Conveyor_Module_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_piston",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_LV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Steel, 3L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Steel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 2L),
                    GTOreDictUnificator.get(OrePrefixes.gearGtSmall, Materials.Steel, 1L))
                .itemOutputs(ItemList.Electric_Piston_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_robot_arm",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_LV.get(2),
                    ItemList.Electric_Piston_LV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Steel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 3L))
                .itemOutputs(ItemList.Robot_Arm_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_LV.get(1),
                ItemList.Electric_Piston_LV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_emitter",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.gem, Materials.CertusQuartz, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Brass, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 2L))
                .itemOutputs(ItemList.Emitter_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_sensor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.gem, Materials.CertusQuartz, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Steel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Brass, 1L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L))
                .itemOutputs(ItemList.Sensor_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_field_gen",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.EnderPearl, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.RedSteel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 4L))
                .itemOutputs(ItemList.Field_Generator_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void mvParts() {
        // MV Parts
        RecipeModifiers.defineBase(
            "manufacturing/mv_motor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.SteelMagnetic, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Aluminium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.wireGt02, Materials.Cupronickel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Copper, 2L))
                .itemOutputs(ItemList.Electric_Motor_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_pump",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_MV.get(1),
                    new OreDictItemStack("ringAnyRubber", 2),
                    GTOreDictUnificator.get(OrePrefixes.rotor, Materials.Bronze, 1L),
                    GTOreDictUnificator.get(OrePrefixes.screw, Materials.Bronze, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Copper, 1L),
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Steel, 1L))
                .itemOutputs(ItemList.Electric_Pump_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_conveyor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_MV.get(2),
                    new OreDictItemStack("plateAnyRubber", 6),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Copper, 1L))
                .itemOutputs(ItemList.Conveyor_Module_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_piston",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_MV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Aluminium, 3L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Aluminium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Copper, 2L),
                    GTOreDictUnificator.get(OrePrefixes.gearGtSmall, Materials.Aluminium, 1L))
                .itemOutputs(ItemList.Electric_Piston_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_robot_arm",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_MV.get(2),
                    ItemList.Electric_Piston_MV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Aluminium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Copper, 3L))
                .itemOutputs(ItemList.Robot_Arm_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_MV.get(1),
                ItemList.Electric_Piston_MV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_emitter",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.gem, Materials.EnderPearl, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Electrum, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Copper, 2L))
                .itemOutputs(ItemList.Emitter_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_sensor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.gemFlawless, Materials.Emerald, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Aluminium, 4L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Electrum, 1L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L))
                .itemOutputs(ItemList.Sensor_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_field_gen",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.EnderEye, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Titanium, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 4L))
                .itemOutputs(ItemList.Field_Generator_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_LV.get(1L));
            });
    }

    private static void hvParts() {
        RecipeModifiers.defineBase(
            "manufacturing/hv_motor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.SteelMagnetic, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.StainlessSteel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.wireGt04, Materials.Electrum, 4L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt02, Materials.Silver, 2L))
                .itemOutputs(ItemList.Electric_Motor_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_pump",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_HV.get(1),
                    new OreDictItemStack("ringAnyRubber", 2),
                    GTOreDictUnificator.get(OrePrefixes.rotor, Materials.Steel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.screw, Materials.Steel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Gold, 1L),
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.StainlessSteel, 1L))
                .itemOutputs(ItemList.Electric_Pump_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_conveyor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_HV.get(2),
                    new OreDictItemStack("plateAnyRubber", 6),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Gold, 1L))
                .itemOutputs(ItemList.Conveyor_Module_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_piston",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_HV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.StainlessSteel, 3L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.StainlessSteel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Gold, 2L),
                    GTOreDictUnificator.get(OrePrefixes.gearGtSmall, Materials.StainlessSteel, 1L))
                .itemOutputs(ItemList.Electric_Piston_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_robot_arm",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_HV.get(2),
                    ItemList.Electric_Piston_HV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.StainlessSteel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Gold, 3L))
                .itemOutputs(ItemList.Robot_Arm_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_HV.get(1),
                ItemList.Electric_Piston_HV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_emitter",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.gem, Materials.EnderEye, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Chrome, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Gold, 2L))
                .itemOutputs(ItemList.Emitter_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_sensor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.gem, Materials.EnderEye, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.StainlessSteel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Chrome, 1L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L))
                .itemOutputs(ItemList.Sensor_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_field_gen",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.QuantumEye.get(1),
                    GTOreDictUnificator.get(OrePrefixes.plateDouble, Materials.NiobiumTitanium, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 4L))
                .itemOutputs(ItemList.Field_Generator_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_MV.get(1L));
            });
    }

    private static void evParts() {
        RecipeModifiers.defineBase(
            "manufacturing/ev_motor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.NeodymiumMagnetic, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Titanium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.wireGt04, Materials.BlackSteel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt02, Materials.Aluminium, 2L))
                .itemOutputs(ItemList.Electric_Motor_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_pump",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_EV.get(1),
                    new OreDictItemStack("ringAnyRubber", 2),
                    GTOreDictUnificator.get(OrePrefixes.rotor, Materials.StainlessSteel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.screw, Materials.StainlessSteel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Aluminium, 1L),
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Titanium, 1L))
                .itemOutputs(ItemList.Electric_Pump_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_conveyor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_EV.get(2),
                    new OreDictItemStack("plateAnyRubber", 6),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Aluminium, 1L))
                .itemOutputs(ItemList.Conveyor_Module_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_piston",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_EV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Titanium, 3L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Titanium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Aluminium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.gearGtSmall, Materials.Titanium, 1L))
                .itemOutputs(ItemList.Electric_Piston_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_robot_arm",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_EV.get(2),
                    ItemList.Electric_Piston_EV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Titanium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Aluminium, 3L))
                .itemOutputs(ItemList.Robot_Arm_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_EV.get(1),
                ItemList.Electric_Piston_EV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_emitter",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.QuantumEye.get(1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Platinum, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Aluminium, 2L))
                .itemOutputs(ItemList.Emitter_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_sensor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.QuantumEye.get(1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Titanium, 4L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Platinum, 1L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L))
                .itemOutputs(ItemList.Sensor_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_field_gen",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.gem, Materials.NetherStar, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plateDouble, Materials.HSSG, 1L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LuV, 4L))
                .itemOutputs(ItemList.Field_Generator_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LuV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_HV.get(1L));
            });
    }

    private static void ivParts() {
        RecipeModifiers.defineBase(
            "manufacturing/iv_motor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.NeodymiumMagnetic, 1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.TungstenSteel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.wireGt04, Materials.Graphene, 4L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt02, Materials.Tungsten, 2L))
                .itemOutputs(ItemList.Electric_Motor_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_pump",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_IV.get(1),
                    new OreDictItemStack("ringAnyRubber", 2),
                    GTOreDictUnificator.get(OrePrefixes.rotor, Materials.TungstenSteel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.screw, Materials.TungstenSteel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tungsten, 1L),
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.TungstenSteel, 1L))
                .itemOutputs(ItemList.Electric_Pump_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_IV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_conveyor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_IV.get(2),
                    new OreDictItemStack("plateAnyRubber", 6),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tungsten, 1L))
                .itemOutputs(ItemList.Conveyor_Module_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_IV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_piston",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_IV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.TungstenSteel, 3L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.TungstenSteel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tungsten, 2L),
                    GTOreDictUnificator.get(OrePrefixes.gearGtSmall, Materials.TungstenSteel, 1L))
                .itemOutputs(ItemList.Electric_Piston_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_IV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_robot_arm",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.Electric_Motor_IV.get(2),
                    ItemList.Electric_Piston_IV.get(1),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.TungstenSteel, 2L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tungsten, 3L))
                .itemOutputs(ItemList.Robot_Arm_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_IV.get(1),
                ItemList.Electric_Piston_IV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_emitter",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.QuantumStar.get(1L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Iridium, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 2L),
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tungsten, 2L))
                .itemOutputs(ItemList.Emitter_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_sensor",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.QuantumStar.get(1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.TungstenSteel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.stick, Materials.Iridium, 1L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L))
                .itemOutputs(ItemList.Sensor_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_field_gen",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    ItemList.QuantumStar.get(1L),
                    GTOreDictUnificator.get(OrePrefixes.plateTriple, Materials.HSSS, 4L),
                    GTOreDictUnificator.get(OrePrefixes.circuit, Materials.ZPM, 4L))
                .itemOutputs(ItemList.Field_Generator_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.ZPM, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_EV.get(1L));
            });
    }

    private static void hulls() {
        RecipeModifiers.defineBase(
            "manufacturing/bronze_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Bronze, 8L),
                    GTUtility.getIntegratedCircuit(8))
                .itemOutputs(ItemList.Hull_Bronze.get(1L)));

        RecipeModifiers.modify("manufacturing/bronze_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/bricked_bronze_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Bronze, 5L),
                    new ItemStack(Blocks.brick_block, 3),
                    GTUtility.getIntegratedCircuit(6))
                .itemOutputs(ItemList.Hull_Bronze_Bricks.get(1L)));

        RecipeModifiers
            .modify("manufacturing/bricked_bronze_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(miscCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modify(
            "manufacturing/bricked_bronze_hull",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_Bronze.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/steel_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Steel, 8L),
                    GTUtility.getIntegratedCircuit(7))
                .itemOutputs(ItemList.Hull_HP.get(1L)));

        RecipeModifiers.modify("manufacturing/steel_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/steel_hull",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_Bronze_Bricks.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/bricked_cast_iron_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.CastIron, 5L),
                    new ItemStack(Blocks.brick_block, 3),
                    GTUtility.getIntegratedCircuit(6))
                .itemOutputs(ItemList.Hull_HP_Bricks.get(1L)));

        RecipeModifiers
            .modify("manufacturing/bricked_cast_iron_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(miscCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modify(
            "manufacturing/bricked_cast_iron_hull",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_HP.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ulv_casing",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.CastIron, 8L),
                    GTUtility.getIntegratedCircuit(8))
                .itemOutputs(ItemList.Casing_ULV.get(1L)));

        RecipeModifiers.modify("manufacturing/ulv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ulv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_HP_Bricks.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ulv_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Lead, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.CastIron, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Wood, 2L),
                    ItemList.Casing_ULV.get(1))
                .itemOutputs(ItemList.Hull_ULV.get(1L)));

        RecipeModifiers.modify("manufacturing/ulv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_ULV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/lv_casing",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Steel, 8L),
                    GTUtility.getIntegratedCircuit(8))
                .itemOutputs(ItemList.Casing_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/lv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_ULV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/lv_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tin, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Steel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.CastIron, 2L),
                    ItemList.Casing_LV.get(1))
                .itemOutputs(ItemList.Hull_LV.get(1L)));

        RecipeModifiers.modify("manufacturing/lv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/mv_casing",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Aluminium, 8L),
                    GTUtility.getIntegratedCircuit(8))
                .itemOutputs(ItemList.Casing_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/mv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_LV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/mv_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Copper, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Aluminium, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.CastIron, 2L),
                    ItemList.Casing_MV.get(1))
                .itemOutputs(ItemList.Hull_MV.get(1L)));

        RecipeModifiers.modify("manufacturing/mv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/hv_casing",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.StainlessSteel, 8L),
                    GTUtility.getIntegratedCircuit(8))
                .itemOutputs(ItemList.Casing_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/hv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_MV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/hv_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Gold, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.StainlessSteel, 1L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Polyethylene, 2L),
                    ItemList.Casing_HV.get(1))
                .itemOutputs(ItemList.Hull_HV.get(1L)));

        RecipeModifiers.modify("manufacturing/hv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/ev_casing",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Titanium, 8L),
                    GTUtility.getIntegratedCircuit(8))
                .itemOutputs(ItemList.Casing_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/ev_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_HV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/ev_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Aluminium, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Polyethylene, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Titanium, 1L),
                    ItemList.Casing_EV.get(1))
                .itemOutputs(ItemList.Hull_EV.get(1L)));

        RecipeModifiers.modify("manufacturing/ev_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/iv_casing",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.TungstenSteel, 8L),
                    GTUtility.getIntegratedCircuit(8))
                .itemOutputs(ItemList.Casing_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "manufacturing/iv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_EV.get(1L));
            });

        RecipeModifiers.defineBase(
            "manufacturing/iv_hull",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING, RECURSION_SQUARED)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.cableGt01, Materials.Tungsten, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Polytetrafluoroethylene, 2L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.TungstenSteel, 1L),
                    ItemList.Casing_IV.get(1))
                .itemOutputs(ItemList.Hull_IV.get(1L)));

        RecipeModifiers.modify("manufacturing/iv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_IV.get(1));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void misc() {
        for (Materials plateMat : DENSE_PLATE_MATS) {
            RecipeModifiers.defineBase(
                "manufacturing/dense_" + plateMat.getName() + "_plate",
                () -> RecipeDraft.of(manufacturingTableRecipes)
                    .requireVariants(ALTERED_PRICING)
                    .itemInputs(
                        GTOreDictUnificator.get(OrePrefixes.plate, plateMat, 11L),
                        GTUtility.getIntegratedCircuit(19))
                    .itemOutputs(GTOreDictUnificator.get(OrePrefixes.plateDense, plateMat, 1L)));
        }

        RecipeModifiers.defineBase(
            "manufacturing/pipe_casing_tin",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Tin, 4L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Tin, 4L),
                    GTOreDictUnificator.get(OrePrefixes.frameGt, Materials.Tin, 1L),
                    GTUtility.getIntegratedCircuit(12))
                .itemOutputs(ItemList.Casing_Item_Pipe_Tin.get(1)));

        RecipeModifiers.modify("manufacturing/pipe_casing_tin", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.defineBase(
            "manufacturing/pipe_casing_brass",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Brass, 4L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Brass, 4L),
                    GTOreDictUnificator.get(OrePrefixes.frameGt, Materials.Brass, 1L),
                    GTUtility.getIntegratedCircuit(12))
                .itemOutputs(ItemList.Casing_Item_Pipe_Brass.get(1)));

        RecipeModifiers
            .modify("manufacturing/pipe_casing_brass", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(miscCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.defineBase(
            "manufacturing/pipe_casing_bronze",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Bronze, 4L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Bronze, 4L),
                    GTOreDictUnificator.get(OrePrefixes.frameGt, Materials.Bronze, 1L),
                    GTUtility.getIntegratedCircuit(12))
                .itemOutputs(ItemList.Casing_Pipe_Bronze.get(1)));

        RecipeModifiers
            .modify("manufacturing/pipe_casing_bronze", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(miscCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.defineBase(
            "manufacturing/pipe_casing_steel",
            () -> RecipeDraft.of(manufacturingTableRecipes)
                .requireVariants(ALTERED_PRICING)
                .itemInputs(
                    GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Steel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.plate, Materials.Steel, 4L),
                    GTOreDictUnificator.get(OrePrefixes.frameGt, Materials.Steel, 1L),
                    GTUtility.getIntegratedCircuit(12))
                .itemOutputs(ItemList.Casing_Pipe_Steel.get(1)));

        RecipeModifiers
            .modify("manufacturing/pipe_casing_steel", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(miscCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });
    }
}
