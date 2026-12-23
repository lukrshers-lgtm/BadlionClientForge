/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01608_Ft;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06681_bF;

public class C01607_Fs
extends C01348_Ay<C01607_Fs> {
    public C01607_Fs(C06681_bF c06681_bF) {
        this.bT("mod-options-custom-text");
        this.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("mod-options-custom-text-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.vN).bT("mod-options-custom-text-icon"), new C01331_Ah(C01883_LC.b("Customize Text", new Object[0])).bT("mod-options-custom-text-text")}), new C01328_Ae(C05272_gP.wo).bT("mod-options-custom-text-icon")});
        this.f(new C01608_Ft(this, c06681_bF));
    }
}

