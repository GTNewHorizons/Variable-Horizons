package com.LazyFlesh.variablehorizons.net;

import java.util.HashSet;
import java.util.Set;

import com.LazyFlesh.variablehorizons.variants.VariantNames;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;

/**
 * Adapted from Galacticraft's net handler in micdoodle8.mods.galacticraft.core.network
 */
public class ConnectionEvent {

    @SubscribeEvent
    public void onConnectionReceived(FMLNetworkEvent.ServerConnectionFromClientEvent event) {
        // send server's VariantNames
        if (VariantNames.getActiveVariantNames()
            .isEmpty()) return;

        Set<Integer> variantOrdinals = new HashSet<>();
        for (String name : VariantNames.getActiveVariantNames()) {
            variantOrdinals.add(
                VariantNames.getVariantFromID(name)
                    .ordinal());
        }

        event.manager.scheduleOutboundPacket(ConnectionPacket.createVariantOrdinalsPacket(variantOrdinals));
    }

}
