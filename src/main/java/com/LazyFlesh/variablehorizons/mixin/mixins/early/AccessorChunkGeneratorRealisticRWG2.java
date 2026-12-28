package com.LazyFlesh.variablehorizons.mixin.mixins.early;

import net.minecraft.world.gen.structure.MapGenVillage;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import rwg2.world.ChunkGeneratorRealistic;

@Mixin(value = ChunkGeneratorRealistic.class, remap = false)
public interface AccessorChunkGeneratorRealisticRWG2 {

    @Accessor("villageGenerator")
    MapGenVillage getVillageGenerator();
}
