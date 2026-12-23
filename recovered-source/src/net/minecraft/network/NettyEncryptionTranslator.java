/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 */
package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import net.badlion.a.C05125_db;

public class NettyEncryptionTranslator {
    private final Cipher cipher;
    private byte[] field_150505_b = new byte[0];
    private byte[] field_150506_c = new byte[0];

    protected NettyEncryptionTranslator(Cipher cipher) {
        this.cipher = cipher;
    }

    private byte[] func_150502_a(ByteBuf byteBuf) {
        int n = byteBuf.readableBytes();
        if (this.field_150505_b.length < n) {
            this.field_150505_b = new byte[n];
        }
        byteBuf.readBytes(this.field_150505_b, 0, n);
        return this.field_150505_b;
    }

    protected ByteBuf decipher(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
        int n = byteBuf.readableBytes();
        if (byteBuf.hasArray() && C05125_db.iT) {
            ByteBuf byteBuf2 = channelHandlerContext.alloc().buffer(this.cipher.getOutputSize(n));
            byteBuf2.writerIndex(this.cipher.update(byteBuf.array(), byteBuf.arrayOffset() + byteBuf.readerIndex(), n, byteBuf2.array(), byteBuf2.arrayOffset()));
            byteBuf.readerIndex(byteBuf.writerIndex());
            return byteBuf2;
        }
        byte[] byArray = this.func_150502_a(byteBuf);
        ByteBuf byteBuf3 = channelHandlerContext.alloc().heapBuffer(this.cipher.getOutputSize(n));
        byteBuf3.writerIndex(this.cipher.update(byArray, 0, n, byteBuf3.array(), byteBuf3.arrayOffset()));
        return byteBuf3;
    }

    protected void cipher(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int n = byteBuf.readableBytes();
        if (byteBuf.hasArray() && byteBuf2.hasArray() && C05125_db.iT) {
            byteBuf2.writerIndex(byteBuf2.writerIndex() + this.cipher.update(byteBuf.array(), byteBuf.arrayOffset() + byteBuf.readerIndex(), n, byteBuf2.array(), byteBuf2.arrayOffset() + byteBuf2.writerIndex()));
            byteBuf.readerIndex(byteBuf.writerIndex());
            return;
        }
        byte[] byArray = this.func_150502_a(byteBuf);
        int n2 = this.cipher.getOutputSize(n);
        if (this.field_150506_c.length < n2) {
            this.field_150506_c = new byte[n2];
        }
        byteBuf2.writeBytes(this.field_150506_c, 0, this.cipher.update(byArray, 0, n, this.field_150506_c));
    }
}

