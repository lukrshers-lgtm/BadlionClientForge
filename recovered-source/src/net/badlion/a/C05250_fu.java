/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05250_fu
extends Event {
    private final C02367_UJ rh;

    public C05250_fu(C02367_UJ c02367_UJ) {
        super(C06391_a.PICK_ITEM);
        this.rh = c02367_UJ;
    }

    public C02367_UJ kw() {
        return this.rh;
    }

    public int lr() {
        return this.rh.WC();
    }
}

