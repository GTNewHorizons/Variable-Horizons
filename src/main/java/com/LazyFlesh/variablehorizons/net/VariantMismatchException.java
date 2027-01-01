package com.LazyFlesh.variablehorizons.net;

import java.util.Set;

import com.LazyFlesh.variablehorizons.variants.VariantNames;

import cpw.mods.fml.common.EnhancedRuntimeException;

/**
 * Adapted from {@link cpw.mods.fml.common.MissingModsException}
 */
public class VariantMismatchException extends EnhancedRuntimeException {

    private static final long serialVersionUID = 1L;
    public final Set<VariantNames> serverVariants;

    public VariantMismatchException(Set<VariantNames> serverVariants) {
        this.serverVariants = serverVariants;
    }

    @Override
    protected void printStackTrace(EnhancedRuntimeException.WrappedPrintStream stream) {
        stream.println("Server Variants:");
        for (VariantNames v : serverVariants) {
            stream.println("\t" + v.id + "\t");
        }
        stream.println("");
    }
}
