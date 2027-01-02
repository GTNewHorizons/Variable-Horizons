package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.circuitCostMultiplier;
import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.miscCostMultiplier;
import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.partCostMultiplier;
import static gregtech.api.enums.Mods.NewHorizonsCoreMod;
import static gregtech.api.util.GTModHandler.getModItem;

import net.minecraft.item.ItemStack;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTOreDictUnificator;

public class Assembler implements Runnable {

    private static final ItemStack[] PUMPS = new ItemStack[] { ItemList.Electric_Pump_MV.get(1),
        ItemList.Electric_Pump_HV.get(1), ItemList.Electric_Pump_EV.get(1), ItemList.Electric_Pump_IV.get(1),
        ItemList.Electric_Pump_LuV.get(1), ItemList.Electric_Pump_ZPM.get(1), ItemList.Electric_Pump_UV.get(1),
        ItemList.Electric_Pump_UHV.get(1), ItemList.Electric_Pump_UEV.get(1), ItemList.Electric_Pump_UIV.get(1),
        ItemList.Electric_Pump_UMV.get(1) };
    private static final ItemStack[] QUAD_HATCHES = new ItemStack[] { ItemList.Hatch_Input_Multi_2x2_EV.get(1),
        ItemList.Hatch_Input_Multi_2x2_IV.get(1), ItemList.Hatch_Input_Multi_2x2_LuV.get(1),
        ItemList.Hatch_Input_Multi_2x2_ZPM.get(1), ItemList.Hatch_Input_Multi_2x2_UV.get(1),
        ItemList.Hatch_Input_Multi_2x2_UHV.get(1), ItemList.Hatch_Input_Multi_2x2_UEV.get(1),
        ItemList.Hatch_Input_Multi_2x2_UIV.get(1), ItemList.Hatch_Input_Multi_2x2_UMV.get(1) };
    private static final String[] TIER_NAMES = new String[] { "ulv", "lv", "mv", "hv", "ev", "iv", "luv", "zpm", "uv",
        "uhv", "uev", "uiv", "umv", "uxv", "max" };
    private static final Materials[] COIL_MATS = new Materials[] { Materials.Cupronickel, Materials.Kanthal,
        Materials.Nichrome, Materials.TPV, Materials.HSSG, Materials.HSSS, Materials.Naquadah, Materials.NaquadahAlloy,
        Materials.Trinium, Materials.ElectrumFlux, Materials.DraconiumAwakened };
    private static final String[] PIPE_CASING_MATS = new String[] { "bronze", "steel", "titanium", "tungstensteel",
        "ptfe", "pbi", "niobium_titanium", "mysterious_crystal", "neutronium", "infinity", "transcendent_metal",
        "spacetime", "tin", "brass", "electrum", "platinum", "osmium", "quantium", "fluxed_electrum",
        "black_plutonium" };

    @Override
    public void run() {

        circuitStuff();
        lvParts();
        mvParts();
        hvParts();
        evParts();
        ivParts();
        hulls();
        superconductors();
        if (NewHorizonsCoreMod.isModLoaded()) {
            coils();
        }
        energyAndDynamoHatches();
        inOutBusesHatches();
        misc();
    }

    private static void circuitStuff() {
        for (int i = 0; i < 5; i++) {
            RecipeModifiers.modify("assembler/vacuum_tube_" + i, VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(circuitCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });
        }
    }

    private static void lvParts() {
        RecipeModifiers.modify("assembler/lv_motor_iron", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_motor_steel", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_LV.get(1),
                ItemList.Electric_Piston_LV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void mvParts() {

        RecipeModifiers.modify("assembler/mv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_LV.get(1));
            });

        RecipeModifiers.modify("assembler/mv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_LV.get(1));
            });

        RecipeModifiers.modify("assembler/mv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_LV.get(1));
            });

        RecipeModifiers.modify("assembler/mv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_LV.get(1));
            });

        RecipeModifiers.modify("assembler/mv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_MV.get(1),
                ItemList.Electric_Piston_MV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_LV.get(1));
            });

        RecipeModifiers.modify("assembler/mv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_LV.get(1));
            });

        RecipeModifiers.modify("assembler/mv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_LV.get(1));
            });

        RecipeModifiers.modify("assembler/mv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_LV.get(1));
            });
    }

    private static void hvParts() {

        RecipeModifiers.modify("assembler/hv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_MV.get(1));
            });

        RecipeModifiers.modify("assembler/hv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_MV.get(1));
            });

        RecipeModifiers.modify("assembler/hv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_MV.get(1));
            });

        RecipeModifiers.modify("assembler/hv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_MV.get(1));
            });

        RecipeModifiers.modify("assembler/hv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_HV.get(1),
                ItemList.Electric_Piston_HV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_MV.get(1));
            });

        RecipeModifiers.modify("assembler/hv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_MV.get(1));
            });

        RecipeModifiers.modify("assembler/hv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_MV.get(1));
            });

        RecipeModifiers.modify("assembler/hv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_MV.get(1));
            });
    }

    private static void evParts() {

        RecipeModifiers.modify("assembler/ev_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_HV.get(1));
            });

        RecipeModifiers.modify("assembler/ev_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_HV.get(1));
            });

        RecipeModifiers.modify("assembler/ev_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_HV.get(1));
            });

        RecipeModifiers.modify("assembler/ev_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_HV.get(1));
            });

        RecipeModifiers.modify("assembler/ev_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_EV.get(1),
                ItemList.Electric_Piston_EV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_HV.get(1));
            });

        RecipeModifiers.modify("assembler/ev_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_HV.get(1));
            });

        RecipeModifiers.modify("assembler/ev_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_HV.get(1));
            });

        RecipeModifiers.modify("assembler/ev_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LuV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_HV.get(1));
            });
    }

    private static void ivParts() {

        RecipeModifiers.modify("assembler/iv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_motor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Motor_EV.get(1));
            });

        RecipeModifiers.modify("assembler/iv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_IV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_pump",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Pump_EV.get(1));
            });

        RecipeModifiers.modify("assembler/iv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_IV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_conveyor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Conveyor_Module_EV.get(1));
            });

        RecipeModifiers.modify("assembler/iv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, ItemList.Electric_Motor_IV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_piston",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Electric_Piston_EV.get(1));
            });

        RecipeModifiers.modify("assembler/iv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                ItemList.Electric_Motor_IV.get(1),
                ItemList.Electric_Piston_IV.get(1),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_robot_arm",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Robot_Arm_EV.get(1));
            });

        RecipeModifiers.modify("assembler/iv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_emitter",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Emitter_EV.get(1));
            });

        RecipeModifiers.modify("assembler/iv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_sensor",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Sensor_EV.get(1));
            });

        RecipeModifiers.modify("assembler/iv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.ZPM, 1L));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_field_gen",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Field_Generator_EV.get(1));
            });
    }

    private static void hulls() {

        RecipeModifiers.modify("assembler/bronze_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/bricked_bronze_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/bricked_bronze_hull",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_Bronze.get(1L));
            });

        RecipeModifiers.modify("assembler/steel_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/steel_hull",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_Bronze_Bricks.get(1L));
            });

        RecipeModifiers
            .modify("assembler/bricked_cast_iron_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(miscCostMultiplier);
                d.itemIn()
                    .condenseAll();
            });

        RecipeModifiers.modify(
            "assembler/bricked_cast_iron_hull",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_HP.get(1L));
            });

        RecipeModifiers.modify("assembler/ulv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ulv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_HP_Bricks.get(1L));
            });

        RecipeModifiers.modify("assembler/ulv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_ULV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/lv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_ULV.get(1L));
            });

        RecipeModifiers.modify("assembler/lv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/lv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_LV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/mv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/mv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_LV.get(1L));
            });

        RecipeModifiers.modify("assembler/mv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_MV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/hv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/hv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_MV.get(1L));
            });

        RecipeModifiers.modify("assembler/hv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_HV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/ev_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/ev_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_HV.get(1L));
            });

        RecipeModifiers.modify("assembler/ev_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_EV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/iv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/iv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_EV.get(1L));
            });

        RecipeModifiers.modify("assembler/iv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_IV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/luv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/luv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_IV.get(1L));
            });

        RecipeModifiers.modify("assembler/luv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_LuV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/zpm_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/zpm_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_LuV.get(1L));
            });

        RecipeModifiers.modify("assembler/zpm_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_ZPM.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/uv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/uv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_ZPM.get(1L));
            });

        RecipeModifiers.modify("assembler/uv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_UV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/uhv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/uhv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_UV.get(1L));
            });

        RecipeModifiers.modify("assembler/uhv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_UHV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/uev_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/uev_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_UHV.get(1L));
            });

        RecipeModifiers.modify("assembler/uev_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_UEV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/uiv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/uiv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_UEV.get(1L));
            });

        RecipeModifiers.modify("assembler/uiv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_UIV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/umv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/umv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_UIV.get(1L));
            });

        RecipeModifiers.modify("assembler/umv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_UMV.get(1));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("assembler/uxv_casing", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify(
            "assembler/uxv_casing",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hull_UMV.get(1L));
            });

        RecipeModifiers.modify("assembler/uxv_hull", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(miscCostMultiplier, ItemList.Casing_UXV.get(1));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void superconductors() {
        for (int i = 0; i < 11; i++) {
            int finalI = i;

            if (i < 8) {
                RecipeModifiers.modify(
                    "assembler/" + TIER_NAMES[i + 2] + "_superconductor_helium",
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsExcept(Math.max(1, partCostMultiplier), PUMPS[finalI]);
                        d.itemIn()
                            .condenseAll();
                        d.scaleAllOutputs(Math.max(1, partCostMultiplier));
                    });
            }

            if (i < 10) {
                RecipeModifiers.modify(
                    "assembler/" + TIER_NAMES[i + 2] + "_superconductor_liquid_helium",
                    VariantNames.ALTERED_PRICING,
                    RecipePhase.SCALE,
                    d -> {
                        d.scaleAllInputsExcept(Math.max(1, partCostMultiplier), PUMPS[finalI]);
                        d.itemIn()
                            .condenseAll();
                        d.scaleAllOutputs(Math.max(1, partCostMultiplier));
                    });
            }

            RecipeModifiers.modify(
                "assembler/" + TIER_NAMES[i + 2] + "_superconductor_spacetime",
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsExcept(Math.max(1, partCostMultiplier), PUMPS[finalI]);
                    d.itemIn()
                        .condenseAll();
                    d.scaleAllOutputs(Math.max(1, partCostMultiplier));
                });
        }
    }

    private static void coils() {
        for (int i = 0; i < COIL_MATS.length; i++) {
            ItemStack insulator = i < 8 ? getModItem(NewHorizonsCoreMod.ID, "MicaInsulatorFoil", 1, 0)
                : ItemList.Naquarite_Universal_Insulator_Foil.get(1);

            RecipeModifiers.modify(
                "assembler/coil_" + COIL_MATS[i].getName(),
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsBalanced(miscCostMultiplier);
                    if (miscCostMultiplier > 1) {
                        d.itemIn()
                            .scale(insulator, 1 / Math.pow(miscCostMultiplier, 2 / 3f));
                    }
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers
            .modify("assembler/coil_Cupronickel_wool", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(miscCostMultiplier);
                if (miscCostMultiplier > 1) {
                    d.itemIn()
                        .scale(
                            getModItem(NewHorizonsCoreMod.ID, "AluminoSilicateWool", 1, 0),
                            1 / Math.pow(miscCostMultiplier, 2 / 3f));
                }
                d.itemIn()
                    .condenseAll();
            });

        for (int i = 0; i < 7; i++) {
            RecipeModifiers
                .modify("assembler/superconducting_coil_" + i, VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(miscCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });
        }
    }

    private static void energyAndDynamoHatches() {

        RecipeModifiers.modify(
            "assembler/lv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_ULV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/lv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_ULV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/mv_energy_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_LV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/mv_dynamo_hatch",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_LV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/hv_energy_hatch_helium",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_MV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/hv_dynamo_hatch_helium",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_MV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/hv_energy_hatch_nak",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_MV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/hv_dynamo_hatch_nak",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_MV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/ev_energy_hatch_helium",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_HV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/ev_dynamo_hatch_helium",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_HV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/ev_energy_hatch_nak",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_HV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/ev_dynamo_hatch_nak",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_HV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/iv_energy_hatch_helium",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_EV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/iv_dynamo_hatch_helium",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_EV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/iv_energy_hatch_nak",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Energy_EV.get(1L));
            });

        RecipeModifiers.modify(
            "assembler/iv_dynamo_hatch_nak",
            VariantNames.RECURSION_SQUARED,
            RecipePhase.STRUCTURE,
            d -> {
                d.itemIn()
                    .addFirst(ItemList.Hatch_Dynamo_EV.get(1L));
            });
    }

    private static void inOutBusesHatches() {
        for (int i = 0; i < 4; i++) {
            RecipeModifiers.modify(
                "assembler/lv_input_bus_" + i,
                VariantNames.RECURSION_SQUARED,
                RecipePhase.STRUCTURE,
                d -> {
                    d.itemIn()
                        .addFirst(ItemList.Hatch_Input_Bus_ULV.get(1L));
                });

            RecipeModifiers.modify(
                "assembler/lv_input_hatch_" + i,
                VariantNames.RECURSION_SQUARED,
                RecipePhase.STRUCTURE,
                d -> {
                    d.itemIn()
                        .addFirst(ItemList.Hatch_Input_ULV.get(1L));
                });

            RecipeModifiers.modify(
                "assembler/lv_output_bus_" + i,
                VariantNames.RECURSION_SQUARED,
                RecipePhase.STRUCTURE,
                d -> {
                    d.itemIn()
                        .addFirst(ItemList.Hatch_Output_Bus_ULV.get(1L));
                });

            RecipeModifiers.modify(
                "assembler/lv_output_hatch_" + i,
                VariantNames.RECURSION_SQUARED,
                RecipePhase.STRUCTURE,
                d -> {
                    d.itemIn()
                        .addFirst(ItemList.Hatch_Output_ULV.get(1L));
                });

            if (i < 3) {
                RecipeModifiers.modify(
                    "assembler/mv_input_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_Bus_LV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/mv_input_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_LV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/mv_output_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_Bus_LV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/mv_output_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_LV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/hv_input_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_Bus_MV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/hv_input_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_MV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/hv_output_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_Bus_MV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/hv_output_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_MV.get(1L));
                    });
            }

            if (i < 2) {
                RecipeModifiers.modify(
                    "assembler/ev_input_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_Bus_HV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/ev_input_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_HV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/ev_output_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_Bus_HV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/ev_output_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_HV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/iv_input_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_Bus_EV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/iv_input_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_EV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/iv_output_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_Bus_EV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/iv_output_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_EV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/luv_input_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_Bus_IV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/luv_input_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Input_IV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/luv_output_bus_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_Bus_IV.get(1L));
                    });

                RecipeModifiers.modify(
                    "assembler/luv_output_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.Hatch_Output_IV.get(1L));
                    });
            }
        }

        for (int i = 7; i < TIER_NAMES.length; i++) {
            int finalI = i;
            if (i < 10) {
                RecipeModifiers.modify(
                    "assembler/" + TIER_NAMES[i] + "_input_bus",
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.HATCHES_INPUT_BUS[finalI - 1].get(1));
                    });

                RecipeModifiers.modify(
                    "assembler/" + TIER_NAMES[i] + "_output_bus",
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.HATCHES_OUTPUT_BUS[finalI - 1].get(1));
                    });

                RecipeModifiers.modify(
                    "assembler/" + TIER_NAMES[i] + "_input_hatch",
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.HATCHES_INPUT[finalI - 1].get(1));
                    });

                RecipeModifiers.modify(
                    "assembler/" + TIER_NAMES[i] + "_output_hatch",
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.HATCHES_OUTPUT[finalI - 1].get(1));
                    });
            } else {
                RecipeModifiers.modify(
                    "assembler/input_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.HATCHES_INPUT[finalI - 1].get(1));
                    });

                RecipeModifiers.modify(
                    "assembler/output_hatch_" + i,
                    VariantNames.RECURSION_SQUARED,
                    RecipePhase.STRUCTURE,
                    d -> {
                        d.itemIn()
                            .addFirst(ItemList.HATCHES_OUTPUT[finalI - 1].get(1));
                    });
            }

        }

        for (int i = 5; i < TIER_NAMES.length - 1; i++) {
            int finalI = i;
            RecipeModifiers.modify(
                "assembler/" + TIER_NAMES[i] + "_quad_hatch",
                VariantNames.RECURSION_SQUARED,
                RecipePhase.STRUCTURE,
                d -> {
                    d.itemIn()
                        .addFirst(QUAD_HATCHES[finalI - 5]);
                });
        }

    }

    private static void misc() {
        for (String pipeCasingMat : PIPE_CASING_MATS) {
            RecipeModifiers.modify(
                "assembler/pipe_casing_" + pipeCasingMat,
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsBalanced(miscCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });
        }
    }
}
