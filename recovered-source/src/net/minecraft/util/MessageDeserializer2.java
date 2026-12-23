/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufProcessor
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.CorruptedFrameException
 */
package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufProcessor;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import java.util.List;
import net.badlion.a.C04960_azV;

public class MessageDeserializer2
extends ByteToMessageDecoder {
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        C04960_azV c04960_azV = new C04960_azV();
        int n = byteBuf.forEachByte((ByteBufProcessor)c04960_azV);
        if (n == -1) {
            return;
        }
        if (c04960_azV.cpz == 0) {
            int n2 = c04960_azV.cpx;
            byte by = c04960_azV.cpy;
            if (n2 < 0) {
                byteBuf.clear();
                return;
            }
            if (n2 == 0) {
                byteBuf.readerIndex(n + 1);
            } else {
                int n3 = by + n2;
                if (byteBuf.isReadable(n3)) {
                    list.add(byteBuf.slice(n + 1, n2).retain());
                    byteBuf.skipBytes(n3);
                }
            }
        } else if (c04960_azV.cpz == 2) {
            byteBuf.clear();
            throw new CorruptedFrameException("length wider than 21-bit");
        }
    }
}

