package com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.recipeMaps;

import static com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader.partCostMultiplier;
import static gregtech.api.enums.ItemList.Electric_Motor_EV;
import static gregtech.api.enums.ItemList.Electric_Motor_HV;
import static gregtech.api.enums.ItemList.Electric_Motor_IV;
import static gregtech.api.enums.ItemList.Electric_Motor_LV;
import static gregtech.api.enums.ItemList.Electric_Motor_LuV;
import static gregtech.api.enums.ItemList.Electric_Motor_MV;
import static gregtech.api.enums.ItemList.Electric_Motor_UEV;
import static gregtech.api.enums.ItemList.Electric_Motor_UHV;
import static gregtech.api.enums.ItemList.Electric_Motor_UIV;
import static gregtech.api.enums.ItemList.Electric_Motor_UMV;
import static gregtech.api.enums.ItemList.Electric_Motor_UV;
import static gregtech.api.enums.ItemList.Electric_Motor_UXV;
import static gregtech.api.enums.ItemList.Electric_Motor_ZPM;
import static gregtech.api.enums.ItemList.Electric_Piston_EV;
import static gregtech.api.enums.ItemList.Electric_Piston_HV;
import static gregtech.api.enums.ItemList.Electric_Piston_IV;
import static gregtech.api.enums.ItemList.Electric_Piston_LV;
import static gregtech.api.enums.ItemList.Electric_Piston_LuV;
import static gregtech.api.enums.ItemList.Electric_Piston_MV;
import static gregtech.api.enums.ItemList.Electric_Piston_UEV;
import static gregtech.api.enums.ItemList.Electric_Piston_UHV;
import static gregtech.api.enums.ItemList.Electric_Piston_UIV;
import static gregtech.api.enums.ItemList.Electric_Piston_UMV;
import static gregtech.api.enums.ItemList.Electric_Piston_UV;
import static gregtech.api.enums.ItemList.Electric_Piston_UXV;
import static gregtech.api.enums.ItemList.Electric_Piston_ZPM;
import static gregtech.api.enums.ItemList.Emitter_LuV;
import static gregtech.api.enums.ItemList.Emitter_UEV;
import static gregtech.api.enums.ItemList.Emitter_UHV;
import static gregtech.api.enums.ItemList.Emitter_UIV;
import static gregtech.api.enums.ItemList.Emitter_UMV;
import static gregtech.api.enums.ItemList.Emitter_UV;
import static gregtech.api.enums.ItemList.Emitter_UXV;
import static gregtech.api.enums.ItemList.Emitter_ZPM;
import static gregtech.api.enums.Materials.AnnealedCopper;
import static gregtech.api.enums.Materials.Copper;
import static gregtech.api.enums.Materials.EV;
import static gregtech.api.enums.Materials.HV;
import static gregtech.api.enums.Materials.IV;
import static gregtech.api.enums.Materials.LV;
import static gregtech.api.enums.Materials.LuV;
import static gregtech.api.enums.Materials.MAX;
import static gregtech.api.enums.Materials.MV;
import static gregtech.api.enums.Materials.UEV;
import static gregtech.api.enums.Materials.UHV;
import static gregtech.api.enums.Materials.UIV;
import static gregtech.api.enums.Materials.UMV;
import static gregtech.api.enums.Materials.UV;
import static gregtech.api.enums.Materials.UXV;
import static gregtech.api.enums.Materials.ZPM;
import static gregtech.api.enums.OrePrefixes.wrapCircuit;

import net.minecraft.item.ItemStack;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipeModifiers;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.RecipePhase;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import bartworks.system.material.Werkstoff;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTOreDictUnificator;
import gregtech.api.util.GTUtility;

public class CoAL implements Runnable {

    private static final Materials[] RUBBERS = new Materials[] { Materials.Rubber, Materials.RubberSilicone,
        Materials.StyreneButadieneRubber };
    private static final Materials[] COPPERS = new Materials[] { Copper, AnnealedCopper };

    @Override
    public void run() {

        lvParts();
        mvParts();
        hvParts();
        evParts();
        ivParts();
        luvParts();
        zpmParts();
        uvParts();
        uhvParts();
        uevParts();
        uivParts();
        umvParts();
        uxvParts();
    }

    private static void lvParts() {

        for (Materials copper : COPPERS) {
            RecipeModifiers.modify(
                "coal/lv_motor_iron_" + copper.getName(),
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers.modify(
                "coal/lv_motor_steel_" + copper.getName(),
                VariantNames.ALTERED_PRICING,
                RecipePhase.SCALE,
                d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/lv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_LV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/lv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_LV, 96),
                get(Electric_Piston_LV, 48),
                get(wrapCircuit, LV, 3));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/lv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_LV, 96));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/lv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_LV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/lv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, LV, 3));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/lv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, LV, 6));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/lv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, HV, 12));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void mvParts() {

        for (Materials copper : COPPERS) {
            RecipeModifiers
                .modify("coal/mv_motor_" + copper.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier);
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/mv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_MV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/mv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_MV, 96),
                get(Electric_Piston_MV, 48),
                get(wrapCircuit, MV, 3));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/mv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_MV, 96));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/mv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_MV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/mv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, MV, 3));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/mv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, MV, 6));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/mv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, EV, 12));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void hvParts() {

        RecipeModifiers.modify("coal/hv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/hv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_HV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/hv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_HV, 96),
                get(Electric_Piston_HV, 48),
                get(wrapCircuit, HV, 3));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/hv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_HV, 96));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/hv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_HV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/hv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, HV, 3));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/hv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, HV, 6));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/hv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, IV, 12));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void evParts() {

        RecipeModifiers.modify("coal/ev_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/ev_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_EV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/ev_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_EV, 96),
                get(Electric_Piston_EV, 48),
                get(wrapCircuit, EV, 3));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/ev_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_EV, 96));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/ev_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_EV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/ev_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, EV, 3));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/ev_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, EV, 6));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/ev_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, LuV, 12));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void ivParts() {

        RecipeModifiers.modify("coal/iv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/iv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_IV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/iv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_IV, 96),
                get(Electric_Piston_IV, 48),
                get(wrapCircuit, IV, 3));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/iv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_IV, 96));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/iv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_IV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/iv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, IV, 3));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/iv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, IV, 6));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/iv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, ZPM, 12));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void luvParts() {

        RecipeModifiers.modify("coal/luv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/luv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_LuV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/luv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_LuV, 96),
                get(Electric_Piston_LuV, 48),
                get(wrapCircuit, LuV, 6),
                get(wrapCircuit, IV, 12),
                get(wrapCircuit, EV, 24));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/luv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_LuV, 96));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/luv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_LuV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/luv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, LuV, 3), get(Electric_Motor_LuV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/luv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, LuV, 6), get(Electric_Motor_LuV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/luv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, ZPM, 12), get(Emitter_LuV, 192));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void zpmParts() {

        RecipeModifiers.modify("coal/zpm_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/zpm_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_ZPM, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/zpm_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_ZPM, 96),
                get(Electric_Piston_ZPM, 48),
                get(wrapCircuit, ZPM, 6),
                get(wrapCircuit, LuV, 12),
                get(wrapCircuit, IV, 24));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/zpm_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_ZPM, 48));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/zpm_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_ZPM, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/zpm_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, ZPM, 3), get(Electric_Motor_ZPM, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/zpm_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, ZPM, 6), get(Electric_Motor_ZPM, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/zpm_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UV, 12), get(Emitter_ZPM, 192));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void uvParts() {

        RecipeModifiers.modify("coal/uv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_UV, 96),
                get(Electric_Piston_UV, 48),
                get(wrapCircuit, UV, 6),
                get(wrapCircuit, ZPM, 12),
                get(wrapCircuit, LuV, 24));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/uv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UV, 48));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/uv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/uv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UV, 3), get(Electric_Motor_UV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UV, 6), get(Electric_Motor_UV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UHV, 12), get(Emitter_UV, 192));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void uhvParts() {

        RecipeModifiers.modify("coal/uhv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uhv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UHV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uhv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_UHV, 96),
                get(Electric_Piston_UHV, 48),
                get(wrapCircuit, UHV, 6),
                get(wrapCircuit, UV, 12),
                get(wrapCircuit, ZPM, 24));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/uhv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UHV, 48));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/uhv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UHV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/uhv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UHV, 3), get(Electric_Motor_UHV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uhv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UHV, 6), get(Electric_Motor_UHV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uhv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UEV, 12), get(Emitter_UHV, 192));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void uevParts() {

        RecipeModifiers.modify("coal/uev_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uev_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UEV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uev_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_UEV, 96),
                get(Electric_Piston_UEV, 48),
                get(wrapCircuit, UEV, 6),
                get(wrapCircuit, UHV, 12),
                get(wrapCircuit, UV, 24));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/uev_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UEV, 48));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/uev_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UEV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/uev_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UEV, 3), get(Electric_Motor_UEV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uev_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UEV, 6), get(Electric_Motor_UEV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uev_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UIV, 12), get(Emitter_UEV, 192));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void uivParts() {

        RecipeModifiers.modify("coal/uiv_motor_infinity", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uiv_motor_creon_mellion", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uiv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UIV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uiv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_UIV, 96),
                get(Electric_Piston_UIV, 48),
                get(wrapCircuit, UIV, 6),
                get(wrapCircuit, UEV, 12),
                get(wrapCircuit, UHV, 24));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/uiv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UIV, 48));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/uiv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UIV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/uiv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UIV, 3), get(Electric_Motor_UIV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uiv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UIV, 6), get(Electric_Motor_UIV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uiv_field_gen_infinity", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UMV, 12), get(Emitter_UIV, 192));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers
            .modify("coal/uiv_field_gen_creon_mellion", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UMV, 12), get(Emitter_UIV, 192));
                d.itemIn()
                    .condenseAll();
            });
    }

    private static void umvParts() {

        RecipeModifiers.modify("coal/umv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier);
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/umv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UMV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/umv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_UMV, 96),
                get(Electric_Piston_UMV, 48),
                get(wrapCircuit, UMV, 6),
                get(wrapCircuit, UIV, 12),
                get(wrapCircuit, UEV, 24));
            d.itemIn()
                .condenseAll();
        });

        for (Materials rubber : RUBBERS) {
            RecipeModifiers
                .modify("coal/umv_pump_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UMV, 48));
                    d.itemIn()
                        .condenseAll();
                });

            RecipeModifiers
                .modify("coal/umv_conveyor_" + rubber.getName(), VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
                    d.scaleAllInputsBalanced(partCostMultiplier, get(Electric_Motor_UMV, 96));
                    d.itemIn()
                        .condenseAll();
                });
        }

        RecipeModifiers.modify("coal/umv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UMV, 3), get(Electric_Motor_UMV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/umv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UMV, 6), get(Electric_Motor_UMV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/umv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UXV, 12), get(Emitter_UMV, 192));
            d.itemIn()
                .condenseAll();
        });
    }

    private static void uxvParts() {

        RecipeModifiers.modify("coal/uxv_motor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UHV, 3));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uxv_piston", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UHV, 3), get(Electric_Motor_UXV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uxv_robot_arm", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(Electric_Motor_UXV, 96),
                get(Electric_Piston_UXV, 48),
                get(wrapCircuit, UXV, 6),
                get(wrapCircuit, UMV, 12),
                get(wrapCircuit, UIV, 24),
                get(wrapCircuit, UHV, 3));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uxv_pump", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UHV, 3), get(Electric_Motor_UXV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uxv_conveyor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(partCostMultiplier, get(wrapCircuit, UHV, 3), get(Electric_Motor_UXV, 96));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uxv_sensor", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(wrapCircuit, UXV, 3),
                get(wrapCircuit, UHV, 3),
                get(Electric_Motor_UXV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uxv_emitter", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(wrapCircuit, UXV, 6),
                get(wrapCircuit, UHV, 3),
                get(Electric_Motor_UXV, 48));
            d.itemIn()
                .condenseAll();
        });

        RecipeModifiers.modify("coal/uxv_field_gen", VariantNames.ALTERED_PRICING, RecipePhase.SCALE, d -> {
            d.scaleAllInputsBalanced(
                partCostMultiplier,
                get(wrapCircuit, MAX, 12),
                get(wrapCircuit, UHV, 3),
                get(Emitter_UXV, 192));
            d.itemIn()
                .condenseAll();
        });
    }

    private static ItemStack get(OrePrefixes prefix, Object material, int amount) {
        if (material instanceof Werkstoff w) {
            return GTUtility.copyAmountUnsafe(amount, w.get(prefix, 1));
        }
        return GTUtility.copyAmountUnsafe(amount, GTOreDictUnificator.get(prefix, material, 1));
    }

    private static ItemStack get(ItemList item, int amount) {
        return GTUtility.copyAmountUnsafe(amount, item.get(1));
    }
}
