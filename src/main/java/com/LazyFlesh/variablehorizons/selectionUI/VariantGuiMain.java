package com.LazyFlesh.variablehorizons.selectionUI;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.minecraftforge.client.event.GuiScreenEvent;

import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

import com.LazyFlesh.variablehorizons.Config.GeneralConfig;
import com.LazyFlesh.variablehorizons.Config.MobConfig;
import com.LazyFlesh.variablehorizons.variants.VariantCategory;
import com.LazyFlesh.variablehorizons.variants.VariantLoader;
import com.LazyFlesh.variablehorizons.variants.VariantNames;
import com.LazyFlesh.variablehorizons.variants.runtime.CrimsonApocalypse;
import com.gtnewhorizon.gtnhlib.config.ConfigurationManager;
import com.gtnewhorizon.gtnhlib.eventbus.EventBusSubscriber;

import cpw.mods.fml.client.config.GuiCheckBox;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import lumien.randomthings.Configuration.Settings;

@EventBusSubscriber(side = Side.CLIENT)
public class VariantGuiMain extends GuiScreen {

    private int selectedIndex = -1;
    private final GuiScreen parent;
    private static final int OPENING_BUTTON_ID = 8192;
    private static final int SIDEBAR_WIDTH = 150;
    private static final int PADDING = 6;
    private static final int ICON_SIZE = 32;
    private static final int ICON_TO_DESC_GAP = 40;
    private static final int DESC_TO_FIELD_GAP = 8;
    private static final int CATEGORY_BUTTON_ID = 8500;
    private static final int CATEGORY_BUTTON_SIZE = 20;

    private static final Set<VariantNames> fullVariants = VariantNames.allCompositionVariants;
    private static final Set<VariantNames> subVariants = VariantNames.allSubVariants;
    private static final ResourceLocation DEFAULT_ICON = new ResourceLocation(
        "variablehorizons",
        "textures/gui/variants/ohno.png");
    private boolean showingFullVariants = true;
    private VariantList optionList;
    private DetailsPanel detailsPanel;
    private GuiTextField searchField;
    private GuiCategoryButton categoryButton;
    private VariantCategory selectedCategory = VariantCategory.ALL;
    private Set<String> activeVariantsCache = new HashSet<>();
    private final List<VariantNames> filteredVariants = new ArrayList<>();
    private final Map<String, ResourceLocation> iconCache = new HashMap<>();
    private final List<CheckboxEntry> checkboxEntries = new ArrayList<>();
    private final List<TextFieldEntry> textFieldEntries = new ArrayList<>();
    private final List<CycleButtonEntry> cycleButtonEntries = new ArrayList<>();

    private final Set<String> initialActiveVariants;
    private final int initialStartingDimID;
    private final float initialEfficiencyMultiplier;
    private final boolean initialSuperflatPopulation;
    private final boolean initialSuperflatBiomes;
    private final double initialPartCostMultiplier;
    private final boolean initialCircuitCostChange;
    private final boolean initialPartCostChange;
    private final boolean initialMiscCostChange;

    public VariantGuiMain(GuiScreen parent) {
        this.parent = parent;
        this.initialActiveVariants = new HashSet<>(VariantNames.getActiveVariantsToCheck());
        this.initialStartingDimID = GeneralConfig.startingDimID;
        this.initialEfficiencyMultiplier = GeneralConfig.efficiencyMultiplier;
        this.initialSuperflatPopulation = GeneralConfig.allowSuperflatPopulation;
        this.initialSuperflatBiomes = GeneralConfig.allowSuperflatBiomes;
        this.initialPartCostMultiplier = GeneralConfig.partCostMultiplier;
        this.initialCircuitCostChange = GeneralConfig.changeCircuitCosts;
        this.initialPartCostChange = GeneralConfig.changePartCosts;
        this.initialMiscCostChange = GeneralConfig.changeMiscCosts;
    }

    private boolean hasUnsavedChanges() {
        if (!initialActiveVariants.equals(VariantNames.getActiveVariantsToCheck())) return true;
        if (initialStartingDimID != GeneralConfig.startingDimID) return true;
        if (initialEfficiencyMultiplier != GeneralConfig.efficiencyMultiplier) return true;
        if (initialSuperflatPopulation != GeneralConfig.allowSuperflatPopulation) return true;
        if (initialSuperflatBiomes != GeneralConfig.allowSuperflatBiomes) return true;
        if (initialPartCostMultiplier != GeneralConfig.partCostMultiplier) return true;
        if (initialCircuitCostChange != GeneralConfig.changeCircuitCosts) return true;
        if (initialPartCostChange != GeneralConfig.changePartCosts) return true;
        if (initialMiscCostChange != GeneralConfig.changeMiscCosts) return true;
        return false;
    }

    @SuppressWarnings("unchecked")
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onGuiInit(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.gui instanceof GuiSelectWorld gui) {
            if (event.gui.width / 2 + 248 > event.gui.width) return;
            event.buttonList.add(
                new GuiVariantsButton(
                    6,
                    event.gui.height - 52,
                    82,
                    20,
                    StatCollector.translateToLocal("variantgui.header"),
                    gui));
        }
    }

    private static class CheckboxEntry {

        final GuiCheckBox checkbox;
        final VariantNames variant;
        final BooleanSupplier configGetter;
        final Consumer<Boolean> configSetter;

        CheckboxEntry(GuiCheckBox checkbox, VariantNames variant, BooleanSupplier configGetter,
            Consumer<Boolean> configSetter) {
            this.checkbox = checkbox;
            this.variant = variant;
            this.configGetter = configGetter;
            this.configSetter = configSetter;
        }
    }

    private CheckboxEntry makeCheckbox(int idOffset, VariantNames variant, String labelKey, BooleanSupplier getter,
        Consumer<Boolean> setter) {
        GuiCheckBox box = new GuiCheckBox(
            idOffset,
            SIDEBAR_WIDTH + PADDING * 2,
            90,
            StatCollector.translateToLocal(labelKey),
            getter.getAsBoolean());
        return new CheckboxEntry(box, variant, getter, setter);
    }

    private static class TextFieldEntry {

        final GuiTextField field;
        final List<VariantNames> variants;
        final Predicate<Character> charFilter;
        final Supplier<String> configGetter;
        final Consumer<String> configSetter;
        final String tooltip;
        final String label;

        TextFieldEntry(GuiTextField field, List<VariantNames> variants, Predicate<Character> charFilter,
            Supplier<String> configGetter, Consumer<String> configSetter, String tooltip, String label) {
            this.field = field;
            this.variants = variants;
            this.charFilter = charFilter;
            this.configGetter = configGetter;
            this.configSetter = configSetter;
            this.tooltip = tooltip;
            this.label = label;
        }
    }

    private static class CycleButtonEntry {

        final GuiCyclingButton button;
        final List<VariantNames> variants;

        CycleButtonEntry(GuiCyclingButton button, List<VariantNames> variants) {
            this.button = button;
            this.variants = variants;
        }
    }

    private TextFieldEntry makeTextField(List<VariantNames> variants, Predicate<Character> charFilter,
        Supplier<String> getter, Consumer<String> setter, String tooltip, String label) {
        int fieldLength = charFilter == null ? 200 : 50;
        GuiTextField field = new GuiTextField(this.fontRendererObj, SIDEBAR_WIDTH + PADDING * 2, 90, fieldLength, 16);
        field.setMaxStringLength(charFilter == null ? 64 : 10);
        field.setText(getter.get());
        return new TextFieldEntry(field, variants, charFilter, getter, setter, tooltip, label);
    }

    private int descriptionBlockHeight(VariantNames selected, int wrapWidth) {
        List<String> lines = getWrappedDescriptionLines(selected, wrapWidth);
        return ICON_TO_DESC_GAP + lines.size() * (this.fontRendererObj.FONT_HEIGHT + 2) + DESC_TO_FIELD_GAP;
    }

    private int totalContentHeight(VariantNames selected, int wrapWidth) {
        int height = descriptionBlockHeight(selected, wrapWidth);
        for (CheckboxEntry entry : checkboxEntries) {
            if (selected.equals(entry.variant)) height += 15;
        }
        for (TextFieldEntry entry : textFieldEntries) {
            if (entry.variants.contains(selected)) height += 20;
        }
        for (CycleButtonEntry entry : cycleButtonEntries) {
            if (entry.variants.contains(selected)) height += 25;
        }
        return height;
    }

    private static class GuiVariantsButton extends GuiButton {

        private final GuiSelectWorld gui;

        public GuiVariantsButton(int x, int y, int widthIn, int heightIn, String buttonText, GuiSelectWorld gui) {
            super(OPENING_BUTTON_ID, x, y, widthIn, heightIn, buttonText);
            this.gui = gui;
        }

        @Override
        public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
            if (!super.mousePressed(mc, mouseX, mouseY)) {
                return false;
            }

            mc.displayGuiScreen(new VariantGuiMain(gui));

            return true;
        }
    }

    private Set<VariantNames> getActiveVariantList() {
        subVariants.remove(VariantNames.NO_RECIPE_ADDITIONS);
        return showingFullVariants ? fullVariants : subVariants;
    }

    private void cycleCategory(int direction) {
        VariantCategory[] categories = VariantCategory.values();
        int index = Math.floorMod(selectedCategory.ordinal() + direction, categories.length);

        selectedCategory = categories[index];
        categoryButton.category = selectedCategory;
        refreshFilteredVariants();
        optionList.scrollBy(-optionList.getAmountScrolled());
    }

    private void refreshFilteredVariants() {
        VariantNames previousSelection = getSelectedVariant();
        String query = searchField.getText()
            .trim()
            .toLowerCase();
        filteredVariants.clear();

        for (VariantNames variant : getActiveVariantList()) {
            if (!selectedCategory.contains(variant)) {
                continue;
            }
            if (query.isEmpty()) {
                filteredVariants.add(variant);
                continue;
            }
            String translatedName = VariantNames.getTranslatedVariantName(variant)
                .toLowerCase();
            if (translatedName.contains(query) || variant.id.toLowerCase()
                .contains(query)) {
                filteredVariants.add(variant);
            }
        }

        // Variants are ordered based on their order in the VariantNames enum
        filteredVariants.sort(Comparator.comparingInt(Enum::ordinal));

        // Keep the same variant selected, or nothing if it has been filtered out
        selectedIndex = filteredVariants.indexOf(previousSelection);
        updateBottomButtons();
    }

    private List<String> getWrappedDescriptionLines(VariantNames variant, int wrapWidth) {
        String description = StatCollector.translateToLocal("variants." + variant.id + ".desc");
        return this.fontRendererObj.listFormattedStringToWidth(description, wrapWidth);
    }

    private void syncTextFields(VariantNames connectedVariant) {
        for (TextFieldEntry entry : textFieldEntries) {
            if (entry.variants.contains(connectedVariant)) {
                entry.field.setText(entry.configGetter.get());
            }
        }
    }

    private void refreshActiveVariantsCache() {
        activeVariantsCache = VariantNames.getActiveVariantNames();
    }

    private boolean isIncompatibleWithActive(VariantNames variant) {
        for (String activeId : activeVariantsCache) {
            if (activeId.equals(variant.id)) continue;
            VariantNames active = VariantNames.getVariantFromID(activeId);
            if (VariantNames.checkIncompatibility(variant, active)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void initGui() {
        this.buttonList.add(
            new GuiButton(
                0,
                this.width / 2 - 75,
                this.height - 27,
                150,
                20,
                StatCollector.translateToLocal("variantgui.done")));
        this.buttonList.add(
            new GuiButton(
                1,
                PADDING,
                this.height - 52,
                SIDEBAR_WIDTH - PADDING,
                20,
                StatCollector.translateToLocal("variantgui.toggle")));
        this.buttonList.add(
            new GuiButton(
                2,
                PADDING,
                this.height - 27,
                SIDEBAR_WIDTH - PADDING,
                20,
                showingFullVariants ? StatCollector.translateToLocal("variantgui.showsub")
                    : StatCollector.translateToLocal("variantgui.showfull")));

        categoryButton = new GuiCategoryButton(
            CATEGORY_BUTTON_ID,
            SIDEBAR_WIDTH - CATEGORY_BUTTON_SIZE,
            this.height - 77,
            selectedCategory);
        this.buttonList.add(categoryButton);

        checkboxEntries.clear();
        checkboxEntries.add(
            makeCheckbox(
                3,
                VariantNames.SUPERFLAT,
                "variantgui.superflat.population",
                () -> GeneralConfig.allowSuperflatPopulation,
                value -> GeneralConfig.allowSuperflatPopulation = value));
        checkboxEntries.add(
            makeCheckbox(
                4,
                VariantNames.SUPERFLAT,
                "variantgui.superflat.biomes",
                () -> GeneralConfig.allowSuperflatBiomes,
                value -> GeneralConfig.allowSuperflatBiomes = value));
        checkboxEntries.add(
            makeCheckbox(
                5,
                VariantNames.VOID_ISLAND,
                "variantgui.voidisland.tree",
                () -> GeneralConfig.allowVoidIslandTree,
                value -> GeneralConfig.allowVoidIslandTree = value));
        checkboxEntries.add(
            makeCheckbox(
                6,
                VariantNames.VOID_ISLAND,
                "variantgui.voidisland.chest",
                () -> GeneralConfig.allowVoidIslandChest,
                value -> GeneralConfig.allowVoidIslandChest = value));
        checkboxEntries.add(
            makeCheckbox(
                7,
                VariantNames.CHANCED_RECIPES,
                "variantgui.chancedrecipes.randominputs",
                () -> GeneralConfig.inputChanceRandom,
                value -> GeneralConfig.inputChanceRandom = value));
        checkboxEntries.add(
            makeCheckbox(
                8,
                VariantNames.CHANCED_RECIPES,
                "variantgui.chancedrecipes.randomoutputs",
                () -> GeneralConfig.outputChanceRandom,
                value -> GeneralConfig.outputChanceRandom = value));
        checkboxEntries.add(
            makeCheckbox(
                9,
                VariantNames.CRIMSON_APOCALYPSE,
                "variantgui.crimsonapocalypse.tint",
                () -> MobConfig.bloodMoonTint,
                value -> {
                    MobConfig.bloodMoonTint = value;
                    if (VariantNames.CRIMSON_APOCALYPSE.hasLoaded) {
                        Settings.BLOODMOON_VISUAL_REDLIGHT = MobConfig.bloodMoonTint;
                    }
                }));
        checkboxEntries.add(
            makeCheckbox(
                10,
                VariantNames.ALTERED_PRICING,
                "variantgui.alteredpricing.parts",
                () -> GeneralConfig.changePartCosts,
                value -> GeneralConfig.changePartCosts = value));
        checkboxEntries.add(
            makeCheckbox(
                11,
                VariantNames.ALTERED_PRICING,
                "variantgui.alteredpricing.circuits",
                () -> GeneralConfig.changeCircuitCosts,
                value -> GeneralConfig.changeCircuitCosts = value));
        checkboxEntries.add(
            makeCheckbox(
                12,
                VariantNames.ALTERED_PRICING,
                "variantgui.alteredpricing.misc",
                () -> GeneralConfig.changeMiscCosts,
                value -> GeneralConfig.changeMiscCosts = value));

        textFieldEntries.clear();
        Predicate<Character> dimIdFilter = c -> Character.isDigit(c) || c == '-';
        Predicate<Character> posDigitFilter = Character::isDigit;
        Predicate<Character> decimalFilter = c -> Character.isDigit(c) || c == '.';
        textFieldEntries.add(
            makeTextField(
                Arrays.asList(VariantNames.DIMLOCKED, VariantNames.CUSTOM_DIM_START),
                dimIdFilter,
                () -> String.valueOf(GeneralConfig.startingDimID),
                text -> {
                    try {
                        GeneralConfig.startingDimID = Integer.parseInt(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.dimidfield.tooltip"),
                StatCollector.translateToLocal("variantgui.dimidfield.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.ALTERED_RECIPE_TIME),
                decimalFilter,
                () -> String.valueOf(GeneralConfig.recipeTimeMultiplier),
                text -> {
                    try {
                        GeneralConfig.recipeTimeMultiplier = Float.parseFloat(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.recipetimefield.tooltip"),
                StatCollector.translateToLocal("variantgui.recipetimefield.label")));
        /*
         * textFieldEntries.add(
         * makeTextField(
         * Collections.singletonList(VariantNames.ALTERED_EFFICIENCY),
         * decimalFilter,
         * () -> String.valueOf(GeneralConfig.efficiencyMultiplier),
         * text -> {
         * try {
         * GeneralConfig.efficiencyMultiplier = Float.parseFloat(text);
         * } catch (NumberFormatException ignored) {}
         * },
         * StatCollector.translateToLocal("variantgui.efficiencyfield.tooltip"),
         * StatCollector.translateToLocal("variantgui.efficiencyfield.label")));
         */
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.MONOBLOCK),
                null,
                () -> GeneralConfig.replacementBlock,
                text -> GeneralConfig.replacementBlock = text,
                StatCollector.translateToLocal("variantgui.monoblockfield.tooltip"),
                StatCollector.translateToLocal("variantgui.monoblockfield.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.SKYGRID),
                posDigitFilter,
                () -> String.valueOf(GeneralConfig.skygridDistance),
                text -> {
                    try {
                        GeneralConfig.skygridDistance = Integer.parseInt(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.skygridfield.tooltip"),
                StatCollector.translateToLocal("variantgui.skygridfield.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CHANCED_RECIPES),
                decimalFilter,
                () -> String.valueOf(GeneralConfig.inputChanceMultiplier),
                text -> {
                    try {
                        GeneralConfig.inputChanceMultiplier = Float.parseFloat(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomiteminputs.tooltip"),
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomiteminputs.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CHANCED_RECIPES),
                decimalFilter,
                () -> String.valueOf(GeneralConfig.fluidInputChanceMultiplier),
                text -> {
                    try {
                        GeneralConfig.fluidInputChanceMultiplier = Float.parseFloat(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomfluidinputs.tooltip"),
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomfluidinputs.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CHANCED_RECIPES),
                decimalFilter,
                () -> String.valueOf(GeneralConfig.outputChanceMultiplier),
                text -> {
                    try {
                        GeneralConfig.outputChanceMultiplier = Float.parseFloat(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomitemoutputs.tooltip"),
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomitemoutputs.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CHANCED_RECIPES),
                decimalFilter,
                () -> String.valueOf(GeneralConfig.fluidOutputChanceMultiplier),
                text -> {
                    try {
                        GeneralConfig.fluidOutputChanceMultiplier = Float.parseFloat(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomfluidoutputs.tooltip"),
                StatCollector.translateToLocal("variantgui.chancedrecipes.randomfluidoutputs.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CRIMSON_APOCALYPSE),
                decimalFilter,
                () -> String.valueOf(MobConfig.mobHealthMultiplier),
                text -> {
                    try {
                        MobConfig.mobHealthMultiplier = Double.parseDouble(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.mobhealth.tooltip"),
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.mobhealth.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CRIMSON_APOCALYPSE),
                decimalFilter,
                () -> String.valueOf(MobConfig.mobDamageMultiplier),
                text -> {
                    try {
                        MobConfig.mobDamageMultiplier = Double.parseDouble(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.mobmelee.tooltip"),
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.mobmelee.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CRIMSON_APOCALYPSE),
                posDigitFilter,
                () -> String.valueOf(MobConfig.bloodMoonMobcapMultiplier),
                text -> {
                    try {
                        MobConfig.bloodMoonMobcapMultiplier = Integer.parseInt(text);
                        if (VariantNames.CRIMSON_APOCALYPSE.hasLoaded) {
                            Settings.BLOODMOON_SPAWNLIMIT_MULTIPLIER = MobConfig.bloodMoonMobcapMultiplier;
                        }
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.mobcap.tooltip"),
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.mobcap.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.CRIMSON_APOCALYPSE),
                posDigitFilter,
                () -> String.valueOf(MobConfig.infernalMobDifficulty),
                text -> {
                    try {
                        MobConfig.infernalMobDifficulty = Math.min(Integer.parseInt(text), 3);
                        if (VariantNames.CRIMSON_APOCALYPSE.hasLoaded) {
                            CrimsonApocalypse.modifyInfernalMobDifficulty(MobConfig.infernalMobDifficulty);
                        }
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.infernaldifficulty.tooltip"),
                StatCollector.translateToLocal("variantgui.crimsonapocalypse.infernaldifficulty.label")));
        textFieldEntries.add(
            makeTextField(
                Collections.singletonList(VariantNames.ALTERED_PRICING),
                decimalFilter,
                () -> String.valueOf(GeneralConfig.partCostMultiplier),
                text -> {
                    try {
                        GeneralConfig.partCostMultiplier = Double.parseDouble(text);
                    } catch (NumberFormatException ignored) {}
                },
                StatCollector.translateToLocal("variantgui.alteredpricing.multiplier.tooltip"),
                StatCollector.translateToLocal("variantgui.alteredpricing.multiplier.label")));

        cycleButtonEntries.clear();
        cycleButtonEntries.add(
            new CycleButtonEntry(
                new GuiCyclingButton(
                    1000,
                    0,
                    0,
                    150,
                    20,
                    StatCollector.translateToLocal("variantgui.presets.preset"),
                    new String[] { StatCollector.translateToLocal("variantgui.presets.customdimstart.0"),
                        StatCollector.translateToLocal("variantgui.presets.customdimstart.1"),
                        StatCollector.translateToLocal("variantgui.presets.customdimstart.2"),
                        StatCollector.translateToLocal("variantgui.presets.customdimstart.3"),
                        StatCollector.translateToLocal("variantgui.presets.customdimstart.4") },
                    0,
                    index -> {
                        switch (index) {
                            case 0 -> GeneralConfig.startingDimID = 0;
                            case 1 -> GeneralConfig.startingDimID = -1;
                            case 2 -> GeneralConfig.startingDimID = 1;
                            case 3 -> GeneralConfig.startingDimID = 64;
                            case 4 -> GeneralConfig.startingDimID = 28;
                        }
                        ConfigurationManager.save(GeneralConfig.class);
                        syncTextFields(VariantNames.CUSTOM_DIM_START);
                    }),
                Arrays.asList(VariantNames.CUSTOM_DIM_START, VariantNames.DIMLOCKED)));
        cycleButtonEntries.add(
            new CycleButtonEntry(
                new GuiCyclingButton(
                    1000,
                    0,
                    0,
                    150,
                    20,
                    StatCollector.translateToLocal("variantgui.presets.preset"),
                    new String[] { StatCollector.translateToLocal("variantgui.presets.monoblock.0"),
                        StatCollector.translateToLocal("variantgui.presets.monoblock.1"),
                        StatCollector.translateToLocal("variantgui.presets.monoblock.2") },
                    0,
                    index -> {
                        switch (index) {
                            case 0 -> GeneralConfig.replacementBlock = "";
                            case 1 -> GeneralConfig.replacementBlock = "minecraft:bedrock:0";
                            case 2 -> GeneralConfig.replacementBlock = "chisel:neonite:10";
                        }
                        ConfigurationManager.save(GeneralConfig.class);
                        syncTextFields(VariantNames.MONOBLOCK);
                    }),
                Collections.singletonList(VariantNames.MONOBLOCK)));
        cycleButtonEntries.add(
            new CycleButtonEntry(
                new GuiCyclingButton(
                    1000,
                    0,
                    0,
                    150,
                    20,
                    StatCollector.translateToLocal("variantgui.presets.preset"),
                    new String[] { StatCollector.translateToLocal("variantgui.presets.chancedrecipes.0"),
                        StatCollector.translateToLocal("variantgui.presets.chancedrecipes.1"),
                        StatCollector.translateToLocal("variantgui.presets.chancedrecipes.2"),
                        StatCollector.translateToLocal("variantgui.presets.chancedrecipes.3") },
                    0,
                    this::switchChancedRecipesPreset),
                Collections.singletonList(VariantNames.CHANCED_RECIPES)));
        cycleButtonEntries.add(
            new CycleButtonEntry(
                new GuiCyclingButton(
                    1000,
                    0,
                    0,
                    150,
                    20,
                    StatCollector.translateToLocal("variantgui.presets.preset"),
                    new String[] { StatCollector.translateToLocal("variantgui.presets.crimsonapocalypse.0"),
                        StatCollector.translateToLocal("variantgui.presets.crimsonapocalypse.1"),
                        StatCollector.translateToLocal("variantgui.presets.crimsonapocalypse.2"),
                        StatCollector.translateToLocal("variantgui.presets.crimsonapocalypse.3") },
                    0,
                    this::switchCrimsonApocalypsePreset),
                Collections.singletonList(VariantNames.CRIMSON_APOCALYPSE)));
        this.searchField = new GuiTextField(
            this.fontRendererObj,
            PADDING + 1,
            this.height - 75,
            SIDEBAR_WIDTH - CATEGORY_BUTTON_SIZE - PADDING - 5,
            16);
        this.searchField.setMaxStringLength(64);
        this.searchField.setFocused(true);
        this.optionList = new VariantList();
        this.detailsPanel = new DetailsPanel(
            SIDEBAR_WIDTH + PADDING * 2,
            this.width - (SIDEBAR_WIDTH + PADDING * 2),
            50,
            this.height - 32);

        refreshFilteredVariants();
        syncTextFields(VariantNames.NORMAL);
        refreshActiveVariantsCache();
    }

    private void switchChancedRecipesPreset(int index) {
        switch (index) {
            case 0 -> {
                GeneralConfig.fluidInputChanceMultiplier = 1;
                GeneralConfig.fluidOutputChanceMultiplier = 1;
                GeneralConfig.inputChanceMultiplier = 1;
                GeneralConfig.outputChanceMultiplier = 1;
            }
            case 1 -> {
                GeneralConfig.fluidInputChanceMultiplier = 0.4f;
                GeneralConfig.fluidOutputChanceMultiplier = 0.8f;
                GeneralConfig.inputChanceMultiplier = 0.4f;
                GeneralConfig.outputChanceMultiplier = 0.8f;
            }
            case 2 -> {
                GeneralConfig.fluidInputChanceMultiplier = 0.5f;
                GeneralConfig.fluidOutputChanceMultiplier = 0.5f;
                GeneralConfig.inputChanceMultiplier = 0.5f;
                GeneralConfig.outputChanceMultiplier = 0.5f;
            }
            case 3 -> {
                GeneralConfig.fluidInputChanceMultiplier = 0.8f;
                GeneralConfig.fluidOutputChanceMultiplier = 0.4f;
                GeneralConfig.inputChanceMultiplier = 0.8f;
                GeneralConfig.outputChanceMultiplier = 0.4f;
            }
        }
        GeneralConfig.inputChanceRandom = false;
        GeneralConfig.outputChanceRandom = false;
        ConfigurationManager.save(GeneralConfig.class);
        for (CheckboxEntry entry : checkboxEntries) {
            if (entry.variant.equals(getSelectedVariant())) {
                entry.checkbox.setIsChecked(false);
            }
        }
        syncTextFields(VariantNames.CHANCED_RECIPES);
    }

    private void switchCrimsonApocalypsePreset(int index) {
        switch (index) {
            case 0 -> {
                MobConfig.mobHealthMultiplier = 1;
                MobConfig.mobDamageMultiplier = 1;
                MobConfig.bloodMoonMobcapMultiplier = 3;
                MobConfig.infernalMobDifficulty = 0;
            }
            case 1 -> {
                MobConfig.mobHealthMultiplier = 1.5;
                MobConfig.mobDamageMultiplier = 2;
                MobConfig.bloodMoonMobcapMultiplier = 3;
                MobConfig.infernalMobDifficulty = 1;
            }
            case 2 -> {
                MobConfig.mobHealthMultiplier = 2;
                MobConfig.mobDamageMultiplier = 3;
                MobConfig.bloodMoonMobcapMultiplier = 4;
                MobConfig.infernalMobDifficulty = 2;
            }
            case 3 -> {
                MobConfig.mobHealthMultiplier = 8;
                MobConfig.mobDamageMultiplier = 8;
                MobConfig.bloodMoonMobcapMultiplier = 5;
                MobConfig.infernalMobDifficulty = 3;
            }
        }
        ConfigurationManager.save(MobConfig.class);
        Settings.BLOODMOON_SPAWNLIMIT_MULTIPLIER = MobConfig.bloodMoonMobcapMultiplier;
        CrimsonApocalypse.modifyInfernalMobDifficulty(MobConfig.infernalMobDifficulty);
        syncTextFields(VariantNames.CRIMSON_APOCALYPSE);
    }

    private void updateBottomButtons() {
        boolean enableToggle = selectedIndex >= 0 && selectedIndex < filteredVariants.size();
        if (selectedIndex >= 0 && filteredVariants.get(selectedIndex) == VariantNames.NORMAL) {
            enableToggle = false;
        }
        this.buttonList.get(1).enabled = enableToggle;
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 0) {
            if (hasUnsavedChanges()) {
                this.mc.displayGuiScreen(new GuiRestartRequired(parent));
            } else {
                this.mc.displayGuiScreen(parent);
            }
        } else if (button.id == 1) {
            VariantNames selectedVariant = filteredVariants.get(selectedIndex);
            boolean variantState = VariantNames.activeContains(selectedVariant.id);
            VariantLoader.toggleVariant(selectedVariant, !variantState);
            refreshActiveVariantsCache();
        } else if (button.id == 2) {
            showingFullVariants = !showingFullVariants;
            selectedIndex = -1;
            button.displayString = showingFullVariants ? StatCollector.translateToLocal("variantgui.showsub")
                : StatCollector.translateToLocal("variantgui.showfull");
            refreshFilteredVariants();
            syncTextFields(VariantNames.NORMAL);
        } else if (button.id == CATEGORY_BUTTON_ID) {
            cycleCategory(1);
        } else {
            for (CheckboxEntry entry : checkboxEntries) {
                if (button.id == entry.checkbox.id) {
                    entry.configSetter.accept(entry.checkbox.isChecked());
                    ConfigurationManager.save(GeneralConfig.class);
                    ConfigurationManager.save(MobConfig.class);
                    return;
                }
            }
        }
    }

    private boolean isNavigationKey(int keyCode) {
        return keyCode == Keyboard.KEY_BACK || keyCode == Keyboard.KEY_DELETE
            || keyCode == Keyboard.KEY_LEFT
            || keyCode == Keyboard.KEY_RIGHT
            || keyCode == Keyboard.KEY_HOME
            || keyCode == Keyboard.KEY_END;
    }

    private VariantNames getSelectedVariant() {
        return (selectedIndex >= 0 && selectedIndex < filteredVariants.size()) ? filteredVariants.get(selectedIndex)
            : null;
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (keyCode == Keyboard.KEY_ESCAPE) {
            if (hasUnsavedChanges()) {
                this.mc.displayGuiScreen(new GuiRestartRequired(parent));
            } else {
                this.mc.displayGuiScreen(parent);
            }
            return;
        }

        if (searchField.textboxKeyTyped(typedChar, keyCode)) {
            refreshFilteredVariants();
            return;
        }

        VariantNames selected = getSelectedVariant();
        for (TextFieldEntry entry : textFieldEntries) {
            if (!entry.variants.contains(selected)) continue;

            boolean allowed = entry.charFilter == null || isNavigationKey(keyCode) || entry.charFilter.test(typedChar);

            if (allowed && entry.field.textboxKeyTyped(typedChar, keyCode)) {
                entry.configSetter.accept(entry.field.getText());
                ConfigurationManager.save(GeneralConfig.class);
                ConfigurationManager.save(MobConfig.class);
                return;
            }
        }

        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        searchField.mouseClicked(mouseX, mouseY, mouseButton);
        // Right click handling
        if (mouseButton == 1 && categoryButton.mousePressed(this.mc, mouseX, mouseY)) {
            // Play button click sound
            categoryButton.func_146113_a(this.mc.getSoundHandler());
            cycleCategory(-1);
            return;
        }

        VariantNames selected = getSelectedVariant();
        if (selected == null) return;

        boolean mouseInPanelBounds = mouseX >= detailsPanel.left && mouseX <= detailsPanel.right
            && mouseY >= detailsPanel.top
            && mouseY <= detailsPanel.bottom;

        for (TextFieldEntry entry : textFieldEntries) {
            if (entry.variants.contains(selected)) {
                if (mouseInPanelBounds) {
                    entry.field.mouseClicked(mouseX, mouseY, mouseButton);
                } else {
                    // Unfocus if clicked while scrolled out of bounds
                    entry.field.setFocused(false);
                }
            } else {
                entry.field.setFocused(false);
            }
        }

        if (mouseInPanelBounds) {
            for (CheckboxEntry entry : checkboxEntries) {
                if (entry.variant.equals(selected)) {
                    if (entry.checkbox.mousePressed(this.mc, mouseX, mouseY)) {
                        // Play button click sound
                        entry.checkbox.func_146113_a(this.mc.getSoundHandler());
                        // Toggle and save
                        entry.configSetter.accept(entry.checkbox.isChecked());
                        ConfigurationManager.save(GeneralConfig.class);
                        ConfigurationManager.save(MobConfig.class);
                    }
                }
            }
            for (CycleButtonEntry entry : cycleButtonEntries) {
                if (entry.variants.contains(selected)) {
                    if (entry.button.mousePressed(this.mc, mouseX, mouseY)) {
                        // Play button click sound
                        entry.button.func_146113_a(this.mc.getSoundHandler());
                    }
                }
            }
        }
    }

    private boolean isMouseOverTextField(GuiTextField field, int mouseX, int mouseY) {
        return mouseX >= field.xPosition && mouseX < field.xPosition + field.width
            && mouseY >= field.yPosition
            && mouseY < field.yPosition + field.height;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.optionList.drawScreen(mouseX, mouseY, partialTicks);
        searchField.drawTextBox();

        VariantNames selectedVariant = getSelectedVariant();
        this.detailsPanel.drawScreen(mouseX, mouseY, partialTicks);

        this.drawCenteredString(
            this.fontRendererObj,
            StatCollector.translateToLocal("variantgui.header"),
            this.width / 2,
            20,
            0xFFFFFF);

        for (TextFieldEntry entry : textFieldEntries) {
            if (entry.variants.contains(selectedVariant) && isMouseOverTextField(entry.field, mouseX, mouseY)) {
                List<String> tooltip = this.fontRendererObj.listFormattedStringToWidth(entry.tooltip, 200);
                this.drawHoveringText(tooltip, mouseX, mouseY, this.fontRendererObj);
                GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                GL11.glDisable(GL11.GL_LIGHTING);
                break;
            }
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
        if (categoryButton.isHovered(mouseX, mouseY)) {
            this.drawHoveringText(
                Collections.singletonList(StatCollector.translateToLocal(selectedCategory.getTranslationKey())),
                mouseX,
                mouseY,
                this.fontRendererObj);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            GL11.glDisable(GL11.GL_LIGHTING);
        }
    }

    private ResourceLocation getVariantIcon(String variantId) {
        return iconCache.computeIfAbsent(variantId, id -> {
            ResourceLocation candidate = new ResourceLocation(
                "variablehorizons",
                "textures/gui/variants/" + id + ".png");
            try {
                this.mc.getResourceManager()
                    .getResource(candidate);
                return candidate;
            } catch (IOException e) {
                return DEFAULT_ICON;
            }
        });
    }

    class DetailsPanel extends GuiSlot {

        DetailsPanel(int panelX, int panelWidth, int top, int bottom) {
            super(VariantGuiMain.this.mc, panelWidth, VariantGuiMain.this.height, top, bottom, 20);
            this.setSlotXBoundsFromLeft(panelX);
            this.field_148163_i = false;
        }

        @Override
        public int getListWidth() {
            return this.width - PADDING * 2;
        }

        @Override
        protected int getScrollBarX() {
            return this.left + this.width - 6;
        }

        @Override
        protected int getSize() {
            return getSelectedVariant() != null ? 1 : 0;
        }

        @Override
        protected int getContentHeight() {
            VariantNames selected = getSelectedVariant();
            if (selected == null) return 0;
            return totalContentHeight(selected, getListWidth());
        }

        @Override
        protected void elementClicked(int index, boolean doubleClick, int mouseX, int mouseY) {}

        @Override
        protected boolean isSelected(int index) {
            return false;
        }

        @Override
        protected void drawBackground() {}

        @Override
        protected void drawSelectionBox(int x, int y, int mouseX, int mouseY) {
            if (getSize() == 0) return;
            Tessellator tessellator = Tessellator.instance;
            this.drawSlot(0, x, y, this.slotHeight - 4, tessellator, mouseX, mouseY);
        }

        @Override
        protected void drawSlot(int index, int x, int y, int slotHeight, Tessellator tessellator, int mouseX,
            int mouseY) {
            VariantNames selected = getSelectedVariant();
            if (selected == null) return;

            int wrapWidth = getListWidth();
            drawDetailsContent(selected, x, y, wrapWidth);

            int nextY = y + descriptionBlockHeight(selected, wrapWidth);
            for (CheckboxEntry entry : checkboxEntries) {
                if (selected.equals(entry.variant)) {
                    entry.checkbox.xPosition = x;
                    entry.checkbox.yPosition = nextY;
                    entry.checkbox.drawButton(VariantGuiMain.this.mc, mouseX, mouseY);
                    nextY += 15;
                }
            }

            for (TextFieldEntry entry : textFieldEntries) {
                if (entry.variants.contains(selected)) {
                    int rowY = nextY + (16 - VariantGuiMain.this.fontRendererObj.FONT_HEIGHT) / 2;
                    VariantGuiMain.this.drawString(
                        VariantGuiMain.this.fontRendererObj,
                        entry.label,
                        x + PADDING + (entry.charFilter == null ? 200 : 50),
                        rowY,
                        14737632);
                    entry.field.xPosition = x + 2;
                    entry.field.yPosition = nextY;
                    entry.field.drawTextBox();
                    nextY += 20;
                }
            }

            for (CycleButtonEntry entry : cycleButtonEntries) {
                if (entry.variants.contains(selected)) {
                    entry.button.xPosition = x;
                    entry.button.yPosition = nextY;
                    entry.button.width = SIDEBAR_WIDTH;
                    entry.button.drawButton(VariantGuiMain.this.mc, mouseX, mouseY);
                    nextY += 25;
                }
            }
        }
    }

    private void drawDetailsContent(VariantNames selectedVariant, int panelX, int panelY, int wrapWidth) {
        // icons disabled for now until we get non-placeholder ones
        /*
         * ResourceLocation icon = getVariantIcon(selectedVariant.id);
         * this.mc.getTextureManager()
         * .bindTexture(icon);
         * GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         * // is actually drawScaledCustomSizeModalRect I think
         * func_152125_a(panelX, panelY, 0, 0, 256, 256, ICON_SIZE, ICON_SIZE, 256, 256);
         */

        this.drawString(
            this.fontRendererObj,
            VariantNames.getTranslatedVariantName(selectedVariant),
            panelX,
            panelY + (ICON_SIZE - fontRendererObj.FONT_HEIGHT) / 2,
            0xFFFFFF);

        List<String> lines = getWrappedDescriptionLines(selectedVariant, wrapWidth);
        int lineY = panelY + ICON_TO_DESC_GAP;
        for (String line : lines) {
            this.drawString(this.fontRendererObj, line, panelX, lineY, 0xCCCCCC);
            lineY += this.fontRendererObj.FONT_HEIGHT + 2;
        }
    }

    class VariantList extends GuiSlot {

        VariantList() {
            super(
                VariantGuiMain.this.mc,
                SIDEBAR_WIDTH,
                VariantGuiMain.this.height,
                32,
                VariantGuiMain.this.height - 80,
                20);
            this.setSlotXBoundsFromLeft(0);
        }

        @Override
        public int getListWidth() {
            return SIDEBAR_WIDTH - PADDING;
        }

        @Override
        protected int getScrollBarX() {
            return SIDEBAR_WIDTH - 6;
        }

        @Override
        protected int getSize() {
            return filteredVariants.size();
        }

        @Override
        protected void elementClicked(int index, boolean doubleClick, int mouseX, int mouseY) {
            selectedIndex = index;
            syncTextFields(getSelectedVariant());
            updateBottomButtons();
            detailsPanel.scrollBy(-detailsPanel.getAmountScrolled());
        }

        @Override
        protected boolean isSelected(int index) {
            return index == selectedIndex;
        }

        @Override
        protected void drawBackground() {
            VariantGuiMain.this.drawDefaultBackground();
        }

        @Override
        protected void drawSlot(int index, int x, int y, int slotHeight, Tessellator tessellator, int mouseX,
            int mouseY) {
            VariantNames selectedVariant = filteredVariants.get(index);
            String selectedVariantID = selectedVariant.id;
            String label = VariantNames.getTranslatedVariantName(selectedVariantID);
            int xOffset = x + (getListWidth() - 4) / 2;
            int yOffset = y + (slotHeight - VariantGuiMain.this.fontRendererObj.FONT_HEIGHT) / 2;

            int color;
            if (activeVariantsCache.contains(selectedVariantID)
                || Objects.equals(selectedVariantID, VariantNames.NORMAL.id)) {
                color = 0x45f542;
            } else if (isIncompatibleWithActive(selectedVariant)) {
                color = 0xFF5555;
            } else {
                color = 0xFFFFFF;
            }

            VariantGuiMain.this.drawCenteredString(VariantGuiMain.this.fontRendererObj, label, xOffset, yOffset, color);
        }
    }

    public class GuiCyclingButton extends GuiButton {

        private final String prefix;
        private final String[] options;
        private int currentIndex;
        private final Consumer<Integer> onSelect;

        public GuiCyclingButton(int id, int x, int y, int width, int height, String prefix, String[] options,
            int startIndex, Consumer<Integer> onSelect) {
            super(id, x, y, width, height, "");
            this.prefix = prefix;
            this.options = options;
            this.currentIndex = startIndex;
            this.onSelect = onSelect;
            this.updateDisplayString();
        }

        private void updateDisplayString() {
            this.displayString = StatCollector.translateToLocal(this.prefix) + ": "
                + StatCollector.translateToLocal(this.options[this.currentIndex]);
        }

        @Override
        public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
            if (super.mousePressed(mc, mouseX, mouseY)) {
                this.currentIndex = (this.currentIndex + 1) % this.options.length;
                this.updateDisplayString();
                this.onSelect.accept(this.currentIndex);
                return true;
            }
            return false;
        }
    }

    private static class GuiCategoryButton extends GuiButton {

        private VariantCategory category;

        GuiCategoryButton(int id, int x, int y, VariantCategory category) {
            super(id, x, y, CATEGORY_BUTTON_SIZE, CATEGORY_BUTTON_SIZE, "");
            this.category = category;
        }

        boolean isHovered(int mouseX, int mouseY) {
            return mouseX >= xPosition && mouseX < xPosition + width
                && mouseY >= yPosition
                && mouseY < yPosition + height;
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY) {
            super.drawButton(mc, mouseX, mouseY);
            if (!this.visible) {
                return;
            }

            mc.getTextureManager()
                .bindTexture(category.icon);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            // Draws the whole texture into 16x16, whatever its real resolution is
            func_146110_a(xPosition + 2, yPosition + 2, 0, 0, 16, 16, 16, 16);
        }
    }

    private static class GuiRestartRequired extends GuiScreen {

        private final GuiScreen target;
        private static final int UNDERSTAND_BUTTON_ID = 0;

        GuiRestartRequired(GuiScreen target) {
            this.target = target;
        }

        @Override
        public void initGui() {
            this.buttonList.add(
                new GuiButton(
                    UNDERSTAND_BUTTON_ID,
                    this.width / 2 - 100,
                    this.height / 2 + 36,
                    200,
                    20,
                    StatCollector.translateToLocal("fml.configgui.confirmRestartMessage")));
        }

        @Override
        protected void actionPerformed(GuiButton button) {
            if (button.id == UNDERSTAND_BUTTON_ID) {
                this.mc.displayGuiScreen(target);
            }
        }

        @Override
        public void drawScreen(int mouseX, int mouseY, float partialTicks) {
            this.drawDefaultBackground();

            this.drawCenteredString(
                this.fontRendererObj,
                StatCollector.translateToLocal("fml.configgui.gameRestartTitle"),
                this.width / 2,
                this.height / 2 - 40,
                0xCCCCCC);

            List<String> lines = this.fontRendererObj.listFormattedStringToWidth(
                StatCollector.translateToLocal("fml.configgui.gameRestartRequired"),
                this.width - 50);
            int lineY = this.height / 2;
            for (String line : lines) {
                this.drawCenteredString(this.fontRendererObj, line, this.width / 2, lineY, 0xFFFFFF);
                lineY += this.fontRendererObj.FONT_HEIGHT + 2;
            }

            super.drawScreen(mouseX, mouseY, partialTicks);
        }

        @Override
        public boolean doesGuiPauseGame() {
            return false;
        }
    }
}
