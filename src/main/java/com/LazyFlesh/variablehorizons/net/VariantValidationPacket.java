package com.LazyFlesh.variablehorizons.net;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.util.ChatComponentText;

import com.LazyFlesh.variablehorizons.variants.VariantNames;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

/**
 * Verifies client has the same variants active as the server when joining
 * <p/>
 * Adapted from Galacticraft's net handler in micdoodle8.mods.galacticraft.core.network
 *
 */
public class VariantValidationPacket {

    @SideOnly(Side.CLIENT)
    public static void handlePacketClient(Collection<Integer> data) {
        try {
            Set<VariantNames> serverVariants = new HashSet<>();
            VariantNames[] variants = VariantNames.values();
            for (int i : data) {
                serverVariants.add(variants[i]);
            }
            // server -> client
            for (VariantNames var : serverVariants) {
                if (!VariantNames.activeContains(var.id)) {
                    throw new VariantMismatchException(serverVariants);
                }
            }
            // client -> server
            for (String name : VariantNames.getActiveVariantNames()) {
                if (serverVariants.contains(VariantNames.getVariantFromID(name))) {
                    throw new VariantMismatchException(serverVariants);
                }
            }

        } catch (VariantMismatchException v) {
            NetHandlerPlayClient handler = (NetHandlerPlayClient) FMLClientHandler.instance()
                .getClientPlayHandler();
            // FMLClientHandler.instance().showGuiScreen(new GuiVariantMismatchForServer(v));

            handler.handleDisconnect(new S40PacketDisconnect(new ChatComponentText("Variant mismatch.")));

        }
    }

}
