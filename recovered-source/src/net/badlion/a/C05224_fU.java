/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02555_Xm;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05224_fU
extends Event {
    private C02555_Xm qE;
    private final N06583_a rK;

    public C05224_fU(C02555_Xm c02555_Xm, N06583_a n06583_a) {
        super(C06391_a.TITLE_EVENT);
        this.qE = c02555_Xm;
        this.rK = n06583_a;
    }

    public C02555_Xm kE() {
        return this.qE;
    }

    public N06583_a lU() {
        return this.rK;
    }

    public void b(C02555_Xm c02555_Xm) {
        this.qE = c02555_Xm;
    }

    public static enum N06583_a {
        TITLE,
        SUBTITLE,
        ACTIONBAR,
        TIMES,
        CLEAR,
        RESET;

    }
}

