/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
package net.badlion.clientcommon.util;

import io.netty.buffer.ByteBuf;

public class C07013_bt {
    public static int b(ByteBuf byteBuf) {
        int n = 0;
        int n2 = Math.min(5, byteBuf.readableBytes());
        for (int i = 0; i < n2; ++i) {
            byte by = byteBuf.readByte();
            n |= (by & 0x7F) << i * 7;
            if ((by & 0x80) == 128) continue;
            return n;
        }
        throw new RuntimeException("VarInt too big");
    }
}

