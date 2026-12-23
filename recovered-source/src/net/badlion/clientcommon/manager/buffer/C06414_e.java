/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

import net.badlion.clientcommon.manager.buffer.C06417_h;

public final class C06414_e {
    public final int id;
    public final C06417_h asU;

    public C06414_e(int n, C06417_h c06417_h) {
        this.id = n;
        this.asU = c06417_h;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C06414_e c06414_e = (C06414_e)object;
        if (this.id != c06414_e.id) {
            return false;
        }
        return this.asU.equals(c06414_e.asU);
    }

    public int hashCode() {
        int n = this.id;
        n = 31 * n + this.asU.hashCode();
        return n;
    }
}

