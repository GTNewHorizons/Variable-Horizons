package com.LazyFlesh.variablehorizons.net;

import java.util.EnumMap;

import cpw.mods.fml.common.network.FMLEmbeddedChannel;
import cpw.mods.fml.common.network.FMLIndexedMessageToMessageCodec;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.relauncher.Side;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

public class VHChannelHandler extends FMLIndexedMessageToMessageCodec<IPacket> {

    public static final String CHANNEL_NAME = "VH|VarCH";

    private EnumMap<Side, FMLEmbeddedChannel> channels;

    private VHChannelHandler() {
        this.addDiscriminator(0, VariantValidationPacket.class);
    }

    public static VHChannelHandler init() {
        final VHChannelHandler channelHandler = new VHChannelHandler();
        channelHandler.channels = NetworkRegistry.INSTANCE
            .newChannel(CHANNEL_NAME, channelHandler, new VHPacketHandler());
        return channelHandler;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, IPacket msg, ByteBuf target) throws Exception {
        msg.encodeInto(ctx, target);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf source, IPacket msg) {
        msg.decodeInto(ctx, source);
    }
}
