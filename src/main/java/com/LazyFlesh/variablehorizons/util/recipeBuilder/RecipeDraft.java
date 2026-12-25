package com.LazyFlesh.variablehorizons.util.recipeBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntUnaryOperator;
import java.util.function.LongUnaryOperator;
import java.util.function.UnaryOperator;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import com.LazyFlesh.variablehorizons.util.recipeBuilder.Ingredients.Kinds;
import com.LazyFlesh.variablehorizons.variants.VariantNames;

import gregtech.api.enums.GTValues;
import gregtech.api.interfaces.IRecipeMap;
import gregtech.api.objects.OreDictItemStack;
import gregtech.api.objects.SubstituteFluidStack;
import gregtech.api.recipe.RecipeMetadataKey;
import gregtech.api.util.GTRecipeBuilder;

public final class RecipeDraft implements Registrable {

    private final IRecipeMap[] maps;
    private final Ingredients<Object> itemIn = new Ingredients<>(Kinds.ITEM_INPUT);
    private final Ingredients<ItemStack> itemOut = new Ingredients<>(Kinds.ITEM_OUTPUT);
    private final Ingredients<Object> fluidIn = new Ingredients<>(Ingredients.Kinds.FLUID_SUBSTITUTABLE);
    private final Ingredients<FluidStack> fluidOut = new Ingredients<>(Kinds.FLUID);
    private final Map<RecipeMetadataKey<?>, Object> metadata = new LinkedHashMap<>();
    private Object special = null;
    private int duration;
    private long eut;
    private double balance = 1d;
    private String[] requiredVariants = new String[0];
    private GTRecipeBuilder base;
    private boolean oreDictPath = true;
    private boolean fluidAltPath = true;

    private RecipeDraft(IRecipeMap... maps) {
        this.maps = maps;
    }

    public static RecipeDraft of(IRecipeMap... maps) {
        return new RecipeDraft(maps);
    }

    public static RecipeDraft fromBuilder(GTRecipeBuilder snapshot, IRecipeMap... maps) {
        RecipeDraft draft = new RecipeDraft(maps);
        draft.base = snapshot;

        // item inputs
        Object[] oreInputs = snapshot.getItemInputsOreDict();
        ItemStack[] basic = snapshot.getItemInputsBasic();
        draft.oreDictPath = oreInputs != null;
        if (oreInputs != null) {
            for (Object object : oreInputs) {
                draft.itemIn.add(normalizeInput(object));
            }
            if (basic != null) {
                for (int i = oreInputs.length; i < basic.length; i++) {
                    if (basic[i] != null) {
                        draft.itemIn.add(basic[i]);
                    }
                }
            }
        } else if (basic != null) {
            for (ItemStack stack : basic) {
                if (stack != null) {
                    draft.itemIn.add(stack);
                }
            }
        }

        // fluid inputs
        Object[] fluidAlts = snapshot.getFluidInputsInterchangeable();
        draft.fluidAltPath = fluidAlts != null;
        if (fluidAlts != null) {
            for (Object group : fluidAlts) {
                FluidStack[] alts = (FluidStack[]) group;
                if (alts.length == 1) {
                    draft.fluidIn.add(alts[0]);
                } else if (alts.length > 1) {
                    draft.fluidIn.add(new SubstituteFluidStack(alts));
                }
            }
        } else if (snapshot.getFluidInputs() != null) {
            for (FluidStack fluid : snapshot.getFluidInputs()) {
                if (fluid != null) {
                    draft.fluidIn.add(fluid);
                }
            }
        }

        // outputs
        if (snapshot.getItemOutputs() != null) {
            for (ItemStack stack : snapshot.getItemOutputs()) {
                if (stack != null) {
                    draft.itemOut.add(stack);
                }
            }
        }
        if (snapshot.getFluidOutputs() != null) {
            for (FluidStack fluid : snapshot.getFluidOutputs()) {
                if (fluid != null) {
                    draft.fluidOut.add(fluid);
                }
            }
        }

        // chances
        if (snapshot.getInputChances() != null) {
            draft.itemIn.setChances(padChances(snapshot.getInputChances(), draft.itemIn));
        }
        if (snapshot.getOutputChances() != null) {
            draft.itemOut.setChances(snapshot.getOutputChances());
        }
        if (snapshot.getFluidInputChances() != null) {
            draft.fluidIn.setChances(snapshot.getFluidInputChances());
        }
        if (snapshot.getFluidOutputChances() != null) {
            draft.fluidOut.setChances(snapshot.getFluidOutputChances());
        }

        draft.duration = snapshot.getDuration();
        draft.eut = snapshot.getEUt();
        return draft;
    }

    private static Object normalizeInput(Object object) {
        if (object instanceof Object[]arr && !(object instanceof ItemStack[]) && arr.length == 2) {
            return new OreDictItemStack(arr[0].toString(), ((Number) arr[1]).intValue());
        }
        return object;
    }

    private static int[] padChances(int[] chances, Ingredients<?> target) {
        int size = target.size();
        if (chances.length >= size) return chances;
        int[] padded = new int[size];
        Arrays.fill(padded, 10000);
        System.arraycopy(chances, 0, padded, 0, chances.length);
        return padded;
    }

    public RecipeDraft requireVariants(VariantNames... variants) {
        this.requiredVariants = Arrays.stream(variants)
            .map(v -> v.id)
            .toArray(String[]::new);
        return this;
    }

    @Override
    public boolean shouldRegister() {
        return requiredVariants.length == 0 || VariantNames.activeContains(requiredVariants);
    }

    public RecipeDraft itemInputs(Object... stacks) {
        for (Object stack : stacks) {
            itemIn.add(stack);
        }
        return this;
    }

    public RecipeDraft itemOutputs(ItemStack... stacks) {
        for (ItemStack stack : stacks) {
            itemOut.add(stack);
        }
        return this;
    }

    public RecipeDraft fluidInputs(Object... stacks) {
        for (Object stack : stacks) {
            fluidIn.add(stack);
        }
        return this;
    }

    public RecipeDraft fluidOutputs(FluidStack... stacks) {
        for (FluidStack stack : stacks) {
            fluidOut.add(stack);
        }
        return this;
    }

    public RecipeDraft duration(int ticks) {
        this.duration = ticks;
        return this;
    }

    public RecipeDraft eut(long eut) {
        this.eut = eut;
        return this;
    }

    public <T> RecipeDraft metadata(RecipeMetadataKey<T> key, T value) {
        metadata.put(key, value);
        return this;
    }

    public <T> RecipeDraft special(T value) {
        this.special = value;
        return this;
    }

    /**
     * Scale all inputs
     */
    public RecipeDraft scaleAllInputs(double factor) {
        itemIn.scaleAll(factor);
        fluidIn.scaleAll(factor);
        return this;
    }

    /**
     * Scale all outputs
     */
    public RecipeDraft scaleAllOutputs(double factor) {
        itemOut.scaleAll(factor);
        fluidOut.scaleAll(factor);
        return this;
    }

    /**
     * Scale all inputs except the listed ones
     */
    public RecipeDraft scaleAllInputsExcept(double factor, Object... excluded) {
        List<Object> items = new ArrayList<>();
        List<Object> fluids = new ArrayList<>();
        for (Object object : excluded) {
            if (object instanceof FluidStack || object instanceof SubstituteFluidStack) {
                fluids.add(object);
            } else {
                items.add(object);
            }
        }
        itemIn.scaleAllExcept(factor, items.toArray());
        fluidIn.scaleAllExcept(factor, fluids.toArray());
        return this;
    }

    /**
     * Scale all outputs except the listed ones
     */
    public RecipeDraft scaleAllOutputsExcept(double factor, Object... excluded) {
        List<ItemStack> items = new ArrayList<>();
        List<FluidStack> fluids = new ArrayList<>();
        for (Object object : excluded) {
            if (object instanceof FluidStack) {
                fluids.add((FluidStack) object);
            } else {
                items.add((ItemStack) object);
            }
        }
        itemOut.scaleAllExcept(factor, items.toArray(new ItemStack[0]));
        fluidOut.scaleAllExcept(factor, fluids.toArray(new FluidStack[0]));
        return this;
    }

    /**
     * Scale all inputs (except the listed ones) and, if the combined factor ends up below 1, raise the outputs by
     * 1/factor
     */
    public RecipeDraft scaleAllInputsBalanced(double factor, Object... excluded) {
        List<Object> items = new ArrayList<>();
        List<Object> fluids = new ArrayList<>();
        for (Object object : excluded) {
            if (object instanceof FluidStack || object instanceof SubstituteFluidStack) {
                fluids.add(object);
            } else {
                items.add(object);
            }
        }
        itemIn.scaleAllBalanced(factor, items.toArray());
        fluidIn.scaleAllBalanced(factor, fluids.toArray());
        balance *= factor;
        return this;
    }

    /**
     * Set item input chances
     */
    public RecipeDraft inputChances(int... chances) {
        itemIn.setChances(chances);
        return this;
    }

    /**
     * Set item output chances
     */
    public RecipeDraft outputChances(int... chances) {
        itemOut.setChances(chances);
        return this;
    }

    /**
     * Set fluid input chances
     */
    public RecipeDraft fluidInputChances(int... chances) {
        fluidIn.setChances(chances);
        return this;
    }

    /**
     * Set fluid output chances
     */
    public RecipeDraft fluidOutputChances(int... chances) {
        fluidOut.setChances(chances);
        return this;
    }

    /**
     * Set recipe time
     */
    public RecipeDraft mapDuration(IntUnaryOperator fn) {
        this.duration = fn.applyAsInt(duration);
        return this;
    }

    /**
     * Set power draw
     */
    public RecipeDraft mapEut(LongUnaryOperator fn) {
        this.eut = fn.applyAsLong(eut);
        return this;
    }

    // modifier side
    public Ingredients<Object> itemIn() {
        return itemIn;
    }

    public Ingredients<ItemStack> itemOut() {
        return itemOut;
    }

    public Ingredients<Object> fluidIn() {
        return fluidIn;
    }

    public Ingredients<FluidStack> fluidOut() {
        return fluidOut;
    }

    @SuppressWarnings("unchecked")
    public <T> RecipeDraft updateMetadata(RecipeMetadataKey<T> key, UnaryOperator<T> fn) {
        T current = metadata.containsKey(key) ? (T) metadata.get(key) : (base != null ? base.getMetadata(key) : null);
        metadata.put(key, fn.apply(current));
        return this;
    }

    public RecipeDraft removeMetadata(RecipeMetadataKey<?> key) {
        if (base != null && base.getMetadata(key) != null) {
            throw new UnsupportedOperationException("Can't remove metadata that came from a GT recipe builder");
        }
        metadata.remove(key);
        return this;
    }

    private double outputCompensation() {
        return balance < 1d ? 1d / balance : 1d;
    }

    @Override
    public void register() {
        double compensation = outputCompensation();

        // snapshot copy for special value, NEI text, category, flags, metadata
        GTRecipeBuilder builder = base != null ? base.copy() : GTValues.RA.stdBuilder();
        if (base != null) {
            builder.inputChances((int[]) null);
            builder.outputChances((int[]) null);
            builder.fluidInputChances((int[]) null);
            builder.fluidOutputChances((int[]) null);
        }

        // item inputs
        if (!itemIn.isEmpty()) {
            Object[] in = itemIn.build(Object[]::new);
            boolean allItemStacks = true;
            for (Object object : in) {
                if (!(object instanceof ItemStack)) {
                    allItemStacks = false;
                    break;
                }
            }
            if (!oreDictPath && allItemStacks) {
                ItemStack[] stacks = new ItemStack[in.length];
                for (int i = 0; i < in.length; i++) {
                    stacks[i] = (ItemStack) in[i];
                }
                builder.itemInputsUnsafe(stacks);
            } else {
                builder.itemInputs(in);
            }
            if (itemIn.hasChances()) {
                builder.inputChances(itemIn.buildChances());
            }
        } else if (base != null) {
            builder.itemInputs();
        }

        // fluid inputs
        if (!fluidIn.isEmpty()) {
            Object[] in = fluidIn.build(Object[]::new);
            boolean allFluidStacks = true;
            for (Object object : in) {
                if (!(object instanceof FluidStack)) {
                    allFluidStacks = false;
                    break;
                }
            }
            if (!fluidAltPath && allFluidStacks) {
                FluidStack[] fluids = new FluidStack[in.length];
                for (int i = 0; i < in.length; i++) {
                    fluids[i] = (FluidStack) in[i];
                }
                builder.fluidInputs(fluids);
            } else {
                builder.fluidInputs(in);
            }
            if (fluidIn.hasChances()) {
                builder.fluidInputChances(fluidIn.buildChances());
            }
        } else if (base != null) {
            if (fluidAltPath) {
                builder.fluidInputs(new Object[0]);
            } else {
                builder.fluidInputs();
            }
        }

        // outputs
        if (!itemOut.isEmpty()) {
            builder.itemOutputs(itemOut.build(ItemStack[]::new, compensation));
            if (itemOut.hasChances()) {
                builder.outputChances(itemOut.buildChances());
            }
        } else if (base != null) {
            builder.itemOutputs();
        }
        if (!fluidOut.isEmpty()) {
            builder.fluidOutputs(fluidOut.build(FluidStack[]::new, compensation));
            if (fluidOut.hasChances()) {
                builder.fluidOutputChances(fluidOut.buildChances());
            }
        } else if (base != null) {
            builder.fluidOutputs();
        }

        builder.duration(duration)
            .eut(eut);
        for (Map.Entry<RecipeMetadataKey<?>, Object> entry : metadata.entrySet()) {
            applyMeta(builder, entry.getKey(), entry.getValue());
        }
        if (special != null) {
            applySpecial(builder, special);
        }
        builder.addTo(maps);
    }

    @SuppressWarnings("unchecked")
    private static <T> void applyMeta(GTRecipeBuilder builder, RecipeMetadataKey<T> key, Object value) {
        builder.metadata(key, (T) value);
    }

    private static <T> void applySpecial(GTRecipeBuilder builder, Object value) {
        builder.special(value);
    }
}
