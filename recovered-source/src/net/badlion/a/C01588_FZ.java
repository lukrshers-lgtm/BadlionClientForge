/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06310_zu;

public class C01588_FZ<T extends C01588_FZ<?>>
extends C01348_Ay<T> {
    private final C05656_nc ahc;
    private final C02615_Yt agJ;
    private final C01576_FN ahd;

    public C01588_FZ(C02615_Yt c02615_Yt, C05656_nc c05656_nc, C01576_FN c01576_FN, boolean bl) {
        this.bT("settings-container-settingscategory");
        this.agJ = c02615_Yt;
        this.ahc = c05656_nc;
        this.ahd = c01576_FN;
        this.d(new C06310_zu[]{new C01331_Ah(c01576_FN.mq()).bT("mods-container-mod-text settings-container-text"), bl ? ((C01325_Ab)new C01325_Ab().bT("mods-container-mod-text-new-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("New Features", new Object[0])).bT("mods-container-mod-text-new")}) : null, ((C01328_Ae)((C01328_Ae)new C01328_Ae(c01576_FN.getTextureKey()).bT("mods-container-mod-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH)});
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_CLICK});
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            this.agJ.setCurrentCategoryShown(this.ahd.mq());
            this.ahc.d(this.agJ);
            return true;
        }
        return super.m(n, n2, n3);
    }

    public C01576_FN EN() {
        return this.ahd;
    }
}

