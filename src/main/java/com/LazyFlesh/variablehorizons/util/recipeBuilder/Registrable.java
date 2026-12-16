package com.LazyFlesh.variablehorizons.util.recipeBuilder;

public interface Registrable {

    void register();

    default boolean shouldRegister() {
        return true;
    }
}
