/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05219_fP
extends Event {
    private final String rA;
    private final int rx;

    public C05219_fP(String string, int n) {
        super(C06391_a.SKYBLOCK_SACK_UPDATE);
        this.rA = string;
        this.rx = n;
    }

    public String lK() {
        return this.rA;
    }

    public int lG() {
        return this.rx;
    }

    public boolean lH() {
        return this.rx != 0;
    }
}

