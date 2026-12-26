package com.LazyFlesh.variablehorizons.net;

import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

import net.minecraft.entity.player.EntityPlayer;

import com.LazyFlesh.variablehorizons.VariableHorizons;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/*
 * Verifies client has the same variants active as the server when joining
 */
public class VariantValidationPacket implements IPacket {

    Set<Integer> activeVariantOrdinals;

    public VariantValidationPacket(Set<Integer> activeVariantOrdinals) {
        this.activeVariantOrdinals = activeVariantOrdinals;
    }

    @SubscribeEvent
    public void onClientPacket(FMLNetworkEvent.ClientCustomPacketEvent event) {
        try {
            ByteBuf payload = event.packet.payload();
            byte[] bytes = new byte[payload.readableBytes()];
            payload.readBytes(bytes);
            String json = new String(bytes, StandardCharsets.UTF_8);

        } catch (Exception e) {
            VariableHorizons.LOG.warn("Failed to parse VH|VarHS packet", e);
        }
    }

    @Override
    public void encodeInto(ChannelHandlerContext context, ByteBuf buffer) {
        buffer.writeInt(this.activeVariantOrdinals.size());
        for (final Integer i : this.activeVariantOrdinals) {
            buffer.writeInt(i);
        }
        buffer.writeInt(2811); // signature
    }

    @Override
    public void decodeInto(ChannelHandlerContext context, ByteBuf buffer) {
        final Set<Integer> data = new HashSet<>();
        int size = buffer.readInt();

        for (int i = 0; i < size; ++i) {
            data.add(buffer.readInt());
        }

        int signature = buffer.readInt();

        if (signature != 2811) {
            VariableHorizons.LOG.error("Wrong signature: {}! Refusing connection.", signature);
        }

        this.activeVariantOrdinals = data;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void handleClientSide(EntityPlayer player) {

    }

    @SideOnly(Side.SERVER)
    @Override
    public void handleServerSide(EntityPlayer player) {

    }
}
