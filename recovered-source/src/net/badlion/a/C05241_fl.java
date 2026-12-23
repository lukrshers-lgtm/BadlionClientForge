/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05241_fl
extends Event {
    private final int slot;

    public C05241_fl(int n) {
        super(C06391_a.ITEM_DROP);
        this.slot = n;
    }

    public int kW() {
        return this.slot;
    }
}

