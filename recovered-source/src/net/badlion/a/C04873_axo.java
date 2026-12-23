/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02537_XU;
import net.badlion.a.C04865_axg;
import net.badlion.a.C04875_axq;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C04873_axo
extends C04875_axq {
    private final C02537_XU clI;

    public C04873_axo(C04865_axg c04865_axg, String string, C02537_XU c02537_XU) {
        super(c04865_axg, string, C06391_a.WORLD_SWITCH);
        this.clI = c02537_XU;
    }

    @Override
    protected void f(Event event) {
        C05244_fo c05244_fo = (C05244_fo)event;
        if (c05244_fo.kA().anj() == this.clI) {
            this.complete();
        }
    }
}

