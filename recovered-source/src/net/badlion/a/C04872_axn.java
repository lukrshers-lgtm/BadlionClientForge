/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04865_axg;
import net.badlion.a.C04875_axq;
import net.badlion.a.C05160_eJ;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C04872_axn
extends C04875_axq {
    private final String clH;

    public C04872_axn(C04865_axg c04865_axg, String string, String string2) {
        super(c04865_axg, string, C06391_a.ADVANCEMENT_COMPLETE);
        this.clH = string2;
    }

    @Override
    protected void f(Event event) {
        C05160_eJ c05160_eJ = (C05160_eJ)event;
        if (c05160_eJ.kv().ait().equals(this.clH)) {
            this.complete();
        }
    }
}

