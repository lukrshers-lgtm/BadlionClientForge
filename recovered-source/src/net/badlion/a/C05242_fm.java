/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05242_fm
extends Event {
    private final int slot;

    public C05242_fm(int n) {
        super(C06391_a.OFFHAND_SWAP);
        this.slot = n;
    }

    public int kW() {
        return this.slot;
    }
}

