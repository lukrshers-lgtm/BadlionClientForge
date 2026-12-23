/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.C03862_aek;
import org.lwjgl.BufferUtils;

public class C03831_aeF {
    private final int ban;
    private final int bao;
    private final C03862_aek bap;
    private final ByteBuffer buffer;

    public C03831_aeF(int n, int n2) {
        this.ban = n;
        this.bao = n2;
        this.bap = C03862_aek.minContaining(n2);
        this.buffer = BufferUtils.createByteBuffer((int)(this.ban * this.bap.getBytes()));
    }

    public void put(int n) {
        this.bap.put(this.buffer, n);
    }

    public int get(int n) {
        return this.bap.get(this.buffer, n * this.bap.getBytes());
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public C03862_aek auY() {
        return this.bap;
    }

    public int avJ() {
        return this.ban;
    }

    public void flip() {
        this.buffer.flip();
    }

    public int avK() {
        return this.bao;
    }
}

