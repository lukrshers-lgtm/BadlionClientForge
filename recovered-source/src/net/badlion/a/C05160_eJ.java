/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05160_eJ
extends Event {
    private final C02474_WK qv;

    public C05160_eJ(C02474_WK c02474_WK) {
        super(C06391_a.ADVANCEMENT_COMPLETE);
        this.qv = c02474_WK;
    }

    public C02474_WK kv() {
        return this.qv;
    }
}

