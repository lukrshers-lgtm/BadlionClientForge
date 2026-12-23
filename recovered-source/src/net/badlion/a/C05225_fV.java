/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02555_Xm;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05225_fV
extends Event {
    private final C02444_Vh stack;
    private final List<C02555_Xm> rL;

    public C05225_fV(C02444_Vh c02444_Vh, List<C02555_Xm> list) {
        super(C06391_a.TOOLTIP_RENDER);
        this.stack = c02444_Vh;
        this.rL = list;
    }

    public C02444_Vh la() {
        return this.stack;
    }

    public List<C02555_Xm> lV() {
        return this.rL;
    }
}

