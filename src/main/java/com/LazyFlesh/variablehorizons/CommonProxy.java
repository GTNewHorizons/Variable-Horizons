package com.LazyFlesh.variablehorizons;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.INetHandler;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.MinecraftForge;

import com.LazyFlesh.variablehorizons.Config.GeneralConfig;
import com.LazyFlesh.variablehorizons.net.ConnectionEvent;
import com.LazyFlesh.variablehorizons.net.ConnectionPacket;
import com.LazyFlesh.variablehorizons.recipes.modifiableRecipes.RecipeLoader;
import com.LazyFlesh.variablehorizons.tileentity.MTELoader;
import com.LazyFlesh.variablehorizons.util.RecipeRemover;
import com.LazyFlesh.variablehorizons.util.VillagerRecipe;
import com.LazyFlesh.variablehorizons.util.islands.IslandCommands;
import com.LazyFlesh.variablehorizons.util.islands.IslandControl;
import com.LazyFlesh.variablehorizons.util.islands.IslandControlSaveData;
import com.LazyFlesh.variablehorizons.util.randomUtil;
import com.LazyFlesh.variablehorizons.util.recipeBuilder.VariantRecipeBridge;
import com.LazyFlesh.variablehorizons.variants.VariantCommands;
import com.LazyFlesh.variablehorizons.variants.VariantLoader;
import com.LazyFlesh.variablehorizons.variants.VariantNames;
import com.LazyFlesh.variablehorizons.variants.invasive.DimLocked;
import com.LazyFlesh.variablehorizons.variants.runtime.AlteredRecipeTime;
import com.LazyFlesh.variablehorizons.variants.runtime.ChancedRecipes;
import com.LazyFlesh.variablehorizons.variants.runtime.CrimsonApocalypse;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLLoadCompleteEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartedEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.registry.VillagerRegistry;
import forestry.core.config.Constants;
import galacticgreg.api.enums.DimensionDef;
import gregtech.crossmod.variablehorizons.VariantRecipeHook;

public class CommonProxy {

    // preInit "Run before anything else. Read your config, create blocks, items, etc, and register them with the
    // GameRegistry." (Remove if not needed)
    public void preInit(FMLPreInitializationEvent event) {
        VariableHorizons.LOG.info("Variable Horizons, version " + Tags.VERSION);

        // damn it needs to be registered in preinit
        // register if no quest rewards is on, and either dimlocked in a void dim, or all dim are void
        if (VariantNames.activeContains(VariantNames.NO_QUEST_REWARDS.id)
            && ((VariantNames.activeContains(VariantNames.DIMLOCKED.id)
                && randomUtil.generateVoidInThisDim(GeneralConfig.startingDimID))
                || VariantNames.activeContains(VariantNames.VOID_WORLD.id))) {
            VillagerRegistry.instance()
                .registerVillageTradeHandler(Constants.ID_VILLAGER_BEEKEEPER, new VillagerRecipe());
        }

        if (VariantNames.activeContains(VariantNames.ALTERED_RECIPE_TIME.id)) {
            FMLCommonHandler.instance()
                .bus()
                .register(VariantNames.ALTERED_RECIPE_TIME.loaderClass);
        }

        FMLCommonHandler.instance()
            .bus()
            .register(VariantNames.CHANCED_RECIPES.loaderClass);

        FMLCommonHandler.instance()
            .bus()
            .register(VariantNames.ARCADE.loaderClass);

        VariantRecipeHook.set(new VariantRecipeBridge());
    }

    // load "Do your mod setup. Build whatever data structures you care about. Register recipes." (Remove if not needed)
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(VariantNames.CRIMSON_APOCALYPSE.loaderClass);
        MTELoader.init();
    }

    // postInit "Handle interaction with other mods, complete your setup based on this." (Remove if not needed)
    public void postInit(FMLPostInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ConnectionEvent());
        MinecraftForge.EVENT_BUS.register(new ConnectionPacket());
    }

    // damn nhcoremod... loads recipes too late. At least its not on server starting.
    public void completeLoad(FMLLoadCompleteEvent event) {
        VariantLoader.loadActiveVariants();

        // Once all variants loaded and added their items to the to-be-removed hashset, run remover
        RecipeRemover.removeRecipesByOutput();
        // Then after the recipes are removed, add the custom recipes.
        // Some chance a custom recipe could be removed. if run before remover.
        VariableHorizons.LOG.info("Added recipes.");
        new RecipeLoader().run();
        VariantLoader.loadVariantRecipes();
    }

    // register server commands in this event handler (Remove if not needed)
    public void serverStarting(FMLServerStartingEvent event) {
        VariableHorizons.LOG.info("Loading commands:");

        // Don't forget to add new commands to the command list under /variants commands
        VariableHorizons.LOG.info("Loading VariantCommands.");
        event.registerServerCommand(new VariantCommands());

        if (VariantNames.activeContains(VariantNames.DIMLOCKED.id)) {
            VariableHorizons.LOG.info("Loading Demon Invasion Blacklist Command.");
            event.registerServerCommand(new DimLocked.DemonInvasionBlacklistCommand());
        }
        if (VariantNames.activeContains(VariantNames.VOID_ISLAND.id)) {
            VariableHorizons.LOG.info("Loading Island Commands.");
            event.registerServerCommand(new IslandCommands());
            FMLCommonHandler.instance()
                .bus()
                .register(IslandControl.instance);

            WorldServer startingDim = event.getServer()
                .worldServerForDimension(GeneralConfig.startingDimID);
            DimensionDef.getDefForWorld(startingDim)
                .setOreVeinChance(0);

        }
        if (VariantNames.activeContains(VariantNames.ALTERED_RECIPE_TIME.id)) {
            VariableHorizons.LOG.info("Loading Recipe Time Altering Command.");
            event.registerServerCommand(new AlteredRecipeTime.AlteredRecipeTimeCommand());
        }
    }

    public void serverStarted(FMLServerStartedEvent event) {
        IslandControlSaveData.init();
        CrimsonApocalypse.applyDifficultyToServer();
        AlteredRecipeTime.applyToServer();
        ChancedRecipes.applyToServer();
        if (VariantNames.activeContains(VariantNames.INFINITE_POWER.id)) {
            FMLCommonHandler.instance()
                .bus()
                .register(VariantNames.INFINITE_POWER.loaderClass);
        }
    }

    public EntityPlayer getPlayerFromNetHandler(INetHandler handler) {
        if (handler instanceof NetHandlerPlayServer) {
            return ((NetHandlerPlayServer) handler).playerEntity;
        }
        return null;
    }
}
