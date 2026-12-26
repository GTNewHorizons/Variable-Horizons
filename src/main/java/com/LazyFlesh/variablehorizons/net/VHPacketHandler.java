package com.LazyFlesh.variablehorizons.net;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.INetHandler;

import com.LazyFlesh.variablehorizons.VariableHorizons;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.NetworkRegistry;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class VHPacketHandler extends SimpleChannelInboundHandler<IPacket> {

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, IPacket msg) throws Exception {
        final INetHandler netHandler = ctx.channel()
            .attr(NetworkRegistry.NET_HANDLER)
            .get();
        final EntityPlayer player = VariableHorizons.proxy.getPlayerFromNetHandler(netHandler);

        switch (FMLCommonHandler.instance()
            .getEffectiveSide()) {
            case CLIENT -> msg.handleClientSide(player);
            case SERVER -> msg.handleServerSide(player);
            default -> {}
        }
    }
}
