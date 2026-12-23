/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02555_Xm;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05251_fv
extends Event {
    private final C02374_UQ ri;
    private final C02555_Xm rj;

    public C05251_fv(C02374_UQ c02374_UQ, C02555_Xm c02555_Xm) {
        super(C06391_a.PLAYER_DEATH);
        this.ri = c02374_UQ;
        this.rj = c02555_Xm;
    }

    public C02374_UQ ls() {
        return this.ri;
    }

    public C02555_Xm lt() {
        return this.rj;
    }
}

