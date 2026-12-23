/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01310_AM;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01471_DO
extends C01310_AM<C01471_DO> {
    public C01471_DO(C02797_aCO c02797_aCO, String string, String string2) {
        ((C01471_DO)this.bT("tutorial-menu-step-2-selector")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("tutorial-menu-step-2-selector-line")).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("tutorial-menu-step-2-selector-icon")).a(c02797_aCO)).bj(true), new C01331_Ah(string).bT("tutorial-menu-step-2-selector-text"), new C06309_zt().bT("tutorial-menu-step-2-selector-icon")}), new C01328_Ae(string2).bT("tutorial-menu-step-2-selector-image")});
        this.c(C01856_Kc.MOUSE_CLICK);
    }
}

