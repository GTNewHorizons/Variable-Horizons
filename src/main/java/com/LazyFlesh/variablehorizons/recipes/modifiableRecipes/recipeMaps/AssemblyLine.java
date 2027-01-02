package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.circuitCostMultiplier;
import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.miscCostMultiplier;
import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.partCostMultiplier;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gtPlusPlus.xmod.gregtech.api.enums.GregtechItemList;

public class AssemblyLine implements Runnable {

    @Override
    public void run() {

        circuitStuff();
        luvParts();
        zpmParts();
        uvParts();
        uhvParts();
        uevParts();
        uivParts();
        umvParts();
        uxvParts();
        coils();
        energyAndDynamoHatches();
        compressedBuses();
        misc();
    }

    private static void circuitStuff() {

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/wetware_mainframe",
            VariantNames.ALTERED_PRICING,
            RecipePhase.SCALE,
            d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Wetwaresupercomputer.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/bio_computer", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Biowarecomputer.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/bio_mainframe", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_Biowaresupercomputer.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/optical_assembly", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_OpticalProcessor.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/optical_computer", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_OpticalAssembly.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/optical_mainframe",
            VariantNames.ALTERED_PRICING,
            RecipePhase.SCALE,
            d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier, ItemList.Circuit_OpticalComputer.get(2L));
                d.itemIn()
                    .condenseAll();
            });
    }

    private static void luvParts() {

        RecipeModifiers.modify("assemblyLine/luv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_IV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/luv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LuV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_IV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/luv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LuV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_IV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/luv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LuV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_IV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/luv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_LuV.get(1),
                ItemList.Electric_Piston_LuV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.LuV), 2 },
                new Object[] { OrePrefixes.circuit.get(Materials.IV), 4 },
                new Object[] { OrePrefixes.circuit.get(Materials.EV), 8 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_IV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/luv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_LuV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.LuV), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_IV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/luv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_LuV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.LuV), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_IV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/luv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Emitter_LuV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.ZPM), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/luv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_IV.get(1));
            });
    }

    private static void zpmParts() {

        RecipeModifiers.modify("assemblyLine/zpm_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_LuV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/zpm_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_ZPM.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_LuV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/zpm_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_ZPM.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_LuV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/zpm_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_ZPM.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_LuV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/zpm_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_ZPM.get(2),
                ItemList.Electric_Piston_ZPM.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.ZPM), 2 },
                new Object[] { OrePrefixes.circuit.get(Materials.LuV), 4 },
                new Object[] { OrePrefixes.circuit.get(Materials.IV), 8 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_LuV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/zpm_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_ZPM.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.ZPM), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_LuV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/zpm_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_ZPM.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.ZPM), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_LuV.get(1));
            });

        RecipeModifiers.modify("assemblyLine/zpm_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Emitter_ZPM.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.UV), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/zpm_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_LuV.get(1));
            });
    }

    private static void uvParts() {

        RecipeModifiers.modify("assemblyLine/uv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_ZPM.get(1));
            });

        RecipeModifiers.modify("assemblyLine/uv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_ZPM.get(1));
            });

        RecipeModifiers.modify("assemblyLine/uv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_ZPM.get(1));
            });

        RecipeModifiers.modify("assemblyLine/uv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_ZPM.get(1));
            });

        RecipeModifiers.modify("assemblyLine/uv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_UV.get(2),
                ItemList.Electric_Piston_UV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.UV), 2 },
                new Object[] { OrePrefixes.circuit.get(Materials.ZPM), 4 },
                new Object[] { OrePrefixes.circuit.get(Materials.LuV), 8 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_ZPM.get(1));
            });

        RecipeModifiers.modify("assemblyLine/uv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_UV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.UV), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_ZPM.get(1));
            });

        RecipeModifiers.modify("assemblyLine/uv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_UV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.UV), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_ZPM.get(1));
            });

        RecipeModifiers.modify("assemblyLine/uv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Emitter_UV.get(1),
                new Object[] { OrePrefixes.circuit.get(Materials.UHV), 4 });
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assemblyLine/uv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_ZPM.get(1));
            });
    }

    private static void uhvParts() {

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_UV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UHV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_UV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UHV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_UV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UHV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_UV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UHV.get(2L),
                    ItemList.Electric_Piston_UHV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UHV), 2L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UV), 4L },
                    new Object[] { OrePrefixes.circuit.get(Materials.ZPM), 8L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_UV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UHV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UHV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_UV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UHV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UHV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_UV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uhv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Emitter_UHV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UEV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_UV.get(1));
            });
    }

    private static void uevParts() {

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_UHV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UEV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_UHV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UEV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_UHV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UEV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_UHV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UEV.get(2L),
                    ItemList.Electric_Piston_UEV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UEV), 2L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UHV), 4L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UV), 8L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_UHV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UEV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UEV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_UHV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UEV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UEV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_UHV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uev_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Emitter_UEV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UIV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_UHV.get(1));
            });
    }

    private static void uivParts() {

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_UEV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UIV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_UEV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UIV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_UEV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UIV.get(2L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_UEV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UIV.get(2L),
                    ItemList.Electric_Piston_UIV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UIV), 2L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UEV), 4L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UHV), 8L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_UEV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UIV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UIV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_UEV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UIV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UIV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_UEV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uiv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Emitter_UIV.get(4L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UMV), 4 });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_UEV.get(1));
            });
    }

    private static void umvParts() {

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_UIV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UMV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_UIV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UMV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_UIV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UMV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_UIV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UMV.get(2L),
                    ItemList.Electric_Piston_UMV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UMV), 2L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UIV), 4L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UEV), 8L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_UIV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UMV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UMV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_UIV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UMV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UMV), 4L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_UIV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/umv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Emitter_UMV.get(4L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UXV), 4 });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_UIV.get(1));
            });
    }

    private static void uxvParts() {

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_UMV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UXV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_UMV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UXV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_UMV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_UXV.get(1L));
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_UMV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UXV.get(2L),
                    ItemList.Electric_Piston_UXV.get(1L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UXV), 2L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UMV), 4L },
                    new Object[] { OrePrefixes.circuit.get(Materials.UIV), 8L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_UMV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UXV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UXV), 2L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_UMV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Electric_Motor_UXV.get(2L),
                    new Object[] { OrePrefixes.circuit.get(Materials.UXV), 2L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_UMV.get(1));
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/uxv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    partCostMultiplier,
                    ItemList.Emitter_UXV.get(4L),
                    new Object[] { OrePrefixes.circuit.get(Materials.MAX), 2L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_UMV.get(1));
            });
    }

    private static void coils() {

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/infinity_coil", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    miscCostMultiplier,
                    new Object[] { OrePrefixes.circuit.get(Materials.UHV), 2L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/hypogen_coil", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    miscCostMultiplier,
                    new Object[] { OrePrefixes.circuit.get(Materials.UEV), 2L });
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers
            .modifyAssemblyLine("assemblyLine/eternal_coil", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(
                    miscCostMultiplier,
                    new Object[] { OrePrefixes.circuit.get(Materials.UIV), 2L });
                d.itemIn()
                    .condenseAll();
            });
    }

    private static void energyAndDynamoHatches() {

        RecipeModifiers.modify(
            "assemblyLine/luv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_IV.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/luv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_IV.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/zpm_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_LuV.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/zpm_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_LuV.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/uv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_ZPM.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/uv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_ZPM.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_UV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_UV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_UHV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_UHV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_UEV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_UEV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_UIV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_UIV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_UMV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_UMV.get(1));
            });
    }

    private static void compressedBuses() {

        RecipeModifiers.modify(
            "assemblyLine/zpm_compressed_input_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedInputBusLuV.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/zpm_compressed_output_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedOutputBusLuV.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/uv_compressed_input_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedInputBusZPM.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/uv_compressed_output_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedOutputBusZPM.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_compressed_input_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedInputBusUV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uhv_compressed_output_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedOutputBusUV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_compressed_input_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedInputBusUHV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uev_compressed_output_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedOutputBusUHV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_compressed_input_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedInputBusUEV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uiv_compressed_output_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedOutputBusUEV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_compressed_input_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedInputBusUIV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/umv_compressed_output_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedOutputBusUIV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_compressed_input_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedInputBusUMV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/uxv_compressed_output_bus",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.CompressedOutputBusUMV.get(1));
            });
    }

    private static void misc() {

        RecipeModifiers.modify(
            "assemblyLine/fusion_controller_2",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.FusionComputer_LuV.get(1));
            });

        RecipeModifiers.modify(
            "assemblyLine/fusion_controller_3",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.FusionComputer_ZPMV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/fusion_controller_4",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.FusionComputer_UV.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/fusion_controller_5",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(GregtechItemList.FusionComputer_UV2.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/qft_shielding_cosmic",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(GregtechItemList.NeutronShieldingCore.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/qft_shielding_infinity",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(GregtechItemList.CosmicFabricShieldingCore.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/qft_shielding_spacetime",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(GregtechItemList.InfinityInfusedShieldingCore.get(1));
            });


        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/qft_manipulator_cosmic",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(GregtechItemList.NeutronPulseManipulator.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/qft_manipulator_infinity",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(GregtechItemList.CosmicFabricManipulator.get(1));
            });

        RecipeModifiers.modifyAssemblyLine(
            "assemblyLine/qft_manipulator_spacetime",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(GregtechItemList.InfinityInfusedManipulator.get(1));
            });
    }
}
