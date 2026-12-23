/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.concurrent.TimeUnit;

public class C07031_cf {
    private long cJh = -1L;
    private long cJi;

    public C07031_cf(long l, TimeUnit timeUnit) {
        this.b(l, timeUnit);
    }

    public void b(long l, TimeUnit timeUnit) {
        this.cJi = timeUnit.toMillis(l);
    }

    public boolean aHa() {
        if (this.bDb()) {
            this.bDc();
            return true;
        }
        return false;
    }

    public boolean bDb() {
        long l = System.currentTimeMillis();
        return l - this.cJh >= this.cJi;
    }

    public void bDc() {
        this.cJh = System.currentTimeMillis();
    }

    public void reset() {
        this.cJh = -1L;
    }
}

