/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05220_fQ
extends Event {
    private boolean rB;

    public C05220_fQ(boolean bl) {
        super(C06391_a.SNEAK_EVENT);
        this.rB = bl;
    }

    public boolean lL() {
        return this.rB;
    }

    public void E(boolean bl) {
        this.rB = bl;
    }
}

