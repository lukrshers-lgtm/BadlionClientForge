/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05169_eS
extends Event {
    private final int qI;

    public C05169_eS(int n) {
        super(C06391_a.CLICK_MOUSE);
        this.qI = n;
    }

    public int kI() {
        return this.qI;
    }
}

