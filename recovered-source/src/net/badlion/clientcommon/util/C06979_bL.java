/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public final class C06979_bL
extends RuntimeException {
    public C06979_bL() {
        super(null, null, false, false);
    }

    public C06979_bL(String string) {
        super(string, null, false, false);
    }

    @Override
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override
    public Throwable initCause(Throwable throwable) {
        return this;
    }
}

