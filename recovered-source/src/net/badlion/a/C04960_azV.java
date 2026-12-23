/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBufProcessor
 */
package net.badlion.a;

import io.netty.buffer.ByteBufProcessor;

public final class C04960_azV
implements ByteBufProcessor {
    public static final byte cpv = 0;
    public static final byte SHORT = 1;
    public static final byte cpw = 2;
    public int cpx;
    public byte cpy;
    public byte cpz = 1;

    public boolean process(byte by) {
        byte by2 = this.cpy;
        this.cpy = (byte)(by2 + 1);
        byte by3 = by2;
        this.cpx |= (by & 0x7F) << by3 * 7;
        if (by3 > 2) {
            this.cpz = (byte)2;
            return false;
        }
        if ((by & 0x80) != 128) {
            this.cpz = 0;
            return false;
        }
        return true;
    }
}

