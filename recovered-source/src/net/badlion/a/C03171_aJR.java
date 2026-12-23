/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.C02744_aBO;
import org.jetbrains.annotations.Nullable;

public class C03171_aJR {
    private final N04189_a cKd;
    @Nullable
    private final Object[] aww;

    public C03171_aJR(N04189_a n04189_a, Object ... objectArray) {
        this.cKd = n04189_a;
        this.aww = objectArray;
    }

    public C03171_aJR(N04189_a n04189_a) {
        this.cKd = n04189_a;
        this.aww = null;
    }

    public N04189_a bDF() {
        return this.cKd;
    }

    @Nullable
    public Object[] bDG() {
        return this.aww;
    }

    public String toString() {
        return this.cKd.name() + (this.aww == null ? "" : Arrays.toString(this.aww));
    }

    @C02744_aBO
    public static enum N04189_a {
        MULTIPLY,
        DIVIDE,
        SUBTRACT,
        ADD,
        MODULO,
        AND,
        OR,
        GREATER_EQUAL,
        LESS_EQUAL,
        GREATER,
        LESS,
        NOT_EQUAL,
        EQUAL,
        PUSH_IDENTIFIER,
        FUNCTION,
        PUSH_FLOAT,
        INVERT;

    }
}

