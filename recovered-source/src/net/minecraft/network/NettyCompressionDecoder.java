/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.DecoderException
 */
package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.Inflater;
import net.badlion.clientcommon.util.C07013_bt;

public class NettyCompressionDecoder
extends ByteToMessageDecoder {
    private final Inflater inflater;
    private int treshold;
    private byte[] buffer = new byte[0];

    public NettyCompressionDecoder(int n) {
        this.treshold = n;
        this.inflater = new Inflater();
    }

    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        if (byteBuf.readableBytes() != 0) {
            int n = C07013_bt.b(byteBuf);
            if (n == 0) {
                list.add(byteBuf.slice().retain());
                byteBuf.readerIndex(byteBuf.writerIndex());
            } else {
                Object object;
                if (n < this.treshold) {
                    throw new DecoderException("Badly compressed packet - size of " + n + " is below server threshold of " + this.treshold);
                }
                if (n > 0x200000) {
                    throw new DecoderException("Badly compressed packet - size of " + n + " is larger than protocol maximum of " + 0x200000);
                }
                int n2 = byteBuf.readableBytes();
                if (byteBuf.hasArray()) {
                    this.inflater.setInput(byteBuf.array(), byteBuf.arrayOffset() + byteBuf.readerIndex(), n2);
                    byteBuf.skipBytes(n2);
                } else {
                    object = this.buffer;
                    if (((byte[])object).length < n2) {
                        this.buffer = object = new byte[n2];
                    }
                    byteBuf.readBytes(object, 0, n2);
                    this.inflater.setInput((byte[])object, 0, n2);
                }
                object = channelHandlerContext.alloc().buffer(n);
                int n3 = this.inflater.inflate(object.array(), object.arrayOffset(), n);
                object.writerIndex(n3);
                list.add(object);
                this.inflater.reset();
            }
        }
    }

    public void setCompressionTreshold(int n) {
        this.treshold = n;
    }
}

