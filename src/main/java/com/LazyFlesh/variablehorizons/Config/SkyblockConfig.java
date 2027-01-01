package com.LazyFlesh.variablehorizons.Config;

import com.LazyFlesh.variablehorizons.VariableHorizons;
import com.gtnewhorizon.gtnhlib.config.Config;

@Config.RequiresMcRestart
@Config(
    modid = VariableHorizons.MODID,
    configSubDirectory = "VariableHorizons",
    filename = "GeneralConfig",
    category = "Skyblock")
public class SkyblockConfig {

    @Config.Comment("Should mob cramming be turned off for Skyblock variant")
    @Config.DefaultBoolean(true)
    public static boolean disableMobCramming;

}
