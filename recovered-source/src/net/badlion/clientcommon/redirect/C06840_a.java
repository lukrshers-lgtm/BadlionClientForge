/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.redirect;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;

public enum C06840_a {
    BYTE(0),
    SHORT(1),
    INT(2),
    FLOAT(2);

    public final int leftShiftMultiplier;
    public static final C06840_a[] VALUES;

    private C06840_a(int n2) {
        this.leftShiftMultiplier = n2;
    }

    public static C06840_a getBufferType(Buffer buffer) {
        if (buffer instanceof ByteBuffer) {
            return BYTE;
        }
        if (buffer instanceof ShortBuffer) {
            return SHORT;
        }
        if (buffer instanceof IntBuffer) {
            return INT;
        }
        if (buffer instanceof FloatBuffer) {
            return FLOAT;
        }
        throw new RuntimeException("Unsupported buffer type: " + buffer.getClass());
    }

    static {
        VALUES = C06840_a.values();
    }
}

