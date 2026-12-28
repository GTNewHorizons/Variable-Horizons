package com.LazyFlesh.variablehorizons.net;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.NetworkManager;

import com.LazyFlesh.variablehorizons.VariableHorizons;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLEventChannel;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import cpw.mods.fml.common.network.internal.FMLProxyPacket;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

/**
 * Adapted from Galacticraft's net handler in micdoodle8.mods.galacticraft.core.network
 */
public class ConnectionPacket {

    public static final String CHANNEL = "variablehorizons";
    public static FMLEventChannel bus;

    public void handle(ByteBuf payload, EntityPlayer player) {
        final int packetId = payload.readByte();
        List<Integer> data = new ArrayList<>();
        switch (packetId) {
            case 10 -> {
                final int length = payload.readInt();
                for (int i = 0; i < length; i++) {
                    data.add(payload.readInt());
                }
                VariantValidationPacket.handlePacketClient(data, player);

            }
            default -> {}
        }
        if (payload.readInt() != 2811) {
            VariableHorizons.LOG.error("Packet completion problem for connection packet {}", packetId);
        }
    }

    public static FMLProxyPacket createVariantOrdinalsPacket(Collection<Integer> ordinals) {
        return createPacket((byte) 10, ordinals);
    }

    // creates packet to "variablehorizons" channel. Only things registered on this event bus channel will receive them.
    public static FMLProxyPacket createPacket(byte packetId, Collection<Integer> data) {
        final ByteBuf payload = Unpooled.buffer();

        payload.writeByte(packetId);
        payload.writeInt(data.size());
        for (final Integer i : data) {
            payload.writeInt(i);
        }
        payload.writeInt(2811); // signature
        return new FMLProxyPacket(payload, CHANNEL);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onPacketData(FMLNetworkEvent.ClientCustomPacketEvent event) {
        final FMLProxyPacket pkt = event.packet;

        this.onFMLProxyPacketData(event.manager, pkt, Minecraft.getMinecraft().thePlayer);
    }

    public void onFMLProxyPacketData(NetworkManager manager, FMLProxyPacket packet, EntityPlayer player) {
        try {
            if (packet == null || packet.payload() == null) {
                throw new RuntimeException("Empty packet sent to VariableHorizons channel");
            }
            final ByteBuf data = packet.payload();
            this.handle(data, player);
        } catch (final Exception e) {
            VariableHorizons.LOG.error("VH login packet handler: Failed to read packet");
            VariableHorizons.LOG.error(e.toString());
            e.printStackTrace();
        }
    }
}
