/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01600_Fl;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06249_ym
extends C06223_yM {
    public C06249_ym() {
        this.p((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("full-screen-anchor-center-top")).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("esc-menu-container")).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("esc-overlay-menu-header")).y(new C01600_Fl("esc-menu")))));
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

