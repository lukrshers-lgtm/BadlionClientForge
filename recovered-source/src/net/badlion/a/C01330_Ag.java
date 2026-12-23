/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06111_wG;
import net.badlion.a.C06310_zu;

public class C01330_Ag<T extends C01330_Ag<?>>
extends C01348_Ay<T> {
    private final C06111_wG XE;
    private C06110_wF Ek;

    public C01330_Ag(C06111_wG c06111_wG, C06110_wF c06110_wF) {
        this.bT("settings-container-settingscategory");
        this.XE = c06111_wG;
        this.Ek = c06110_wF;
        this.d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(c06110_wF.getName()).bT("mods-container-mod-text")).bT("smm-mods-container-mod-text"), ((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(c06110_wF.getTexture()).bT("mods-container-mod-icon")).bT("smm-mods-container-mod-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH)});
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_CLICK});
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            this.XE.a(false, this.Ek);
            return true;
        }
        return super.m(n, n2, n3);
    }

    public C06110_wF BW() {
        return this.Ek;
    }
}

