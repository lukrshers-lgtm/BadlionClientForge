/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04606_asm;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05217_fN
extends Event {
    private final C04606_asm rv;
    private final int rw;
    private final int rx;

    public C05217_fN(C04606_asm c04606_asm, int n, int n2) {
        super(C06391_a.SKYBLOCK_ESSENCE_UPDATE);
        this.rv = c04606_asm;
        this.rw = n;
        this.rx = n2;
    }

    public C04606_asm lE() {
        return this.rv;
    }

    public int lF() {
        return this.rw;
    }

    public int lG() {
        return this.rx;
    }

    public boolean lH() {
        return this.lG() == 0;
    }
}

