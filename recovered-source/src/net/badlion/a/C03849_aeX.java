/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Date;

public class C03849_aeX {
    private String baO;
    private long baP;

    public C03849_aeX(String string, long l) {
        this.baO = string;
        this.baP = l;
    }

    public String awB() {
        return this.baO;
    }

    public Date awC() {
        if (this.baP != -1L) {
            return new Date(this.baP);
        }
        return null;
    }
}

