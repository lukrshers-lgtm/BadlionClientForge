/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02555_Xm;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05159_eI
extends Event {
    private C02555_Xm qu;

    public C05159_eI(C02555_Xm c02555_Xm) {
        super(C06391_a.ACTIONBAR_RECIEVED);
        this.qu = c02555_Xm;
    }

    public C02555_Xm kt() {
        return this.qu;
    }

    public void a(C02555_Xm c02555_Xm) {
        this.qu = c02555_Xm;
    }

    public boolean ku() {
        return this.isCancelled() || this.qu == null;
    }
}

