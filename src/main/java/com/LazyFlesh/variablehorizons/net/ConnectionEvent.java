package com.LazyFlesh.variablehorizons.net;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import com.LazyFlesh.variablehorizons.variants.VariantNames;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import cpw.mods.fml.common.network.internal.FMLProxyPacket;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

public class ConnectionEvent {

    public static final String CHANNEL = "variablehorizons";

    @SubscribeEvent
    public void onConnectionReceived(FMLNetworkEvent.ServerConnectionFromClientEvent event) {
        // send server's VariantNames
        Set<Integer> variantOrdinals = new HashSet<>();
        for (String name : VariantNames.getActiveVariantNames()) {
            variantOrdinals.add(
                VariantNames.getVariantFromID(name)
                    .ordinal());
        }

        event.manager.scheduleOutboundPacket(createVariantOrdinalsPacket(variantOrdinals));

    }

    public static FMLProxyPacket createVariantOrdinalsPacket(Collection<Integer> ordinals) {
        return createPacket((byte) 10, ordinals);
    }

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
}
