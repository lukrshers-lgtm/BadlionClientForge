/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05230_fa
extends Event {
    private int qN;

    public C05230_fa(int n) {
        super(C06391_a.GUI_CLICK_MOUSE);
        this.qN = n;
    }

    public int kM() {
        return this.qN;
    }
}

