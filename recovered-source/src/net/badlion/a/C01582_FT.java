/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01346_Aw;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C02612_Yq;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05658_ne;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07008_bo;

public abstract class C01582_FT<T extends C01582_FT<?>>
extends C01348_Ay<T> {
    protected C05656_nc GV;
    protected final C02613_Yr GR;
    private C07008_bo GS;
    protected final C06966_az enabled;
    protected C01346_Aw agY;

    public C01582_FT(C05656_nc c05656_nc, C02613_Yr c02613_Yr, C07008_bo c07008_bo, String string) {
        this.bT(string + "-mods-container-mod");
        this.GV = c05656_nc;
        this.GR = c02613_Yr;
        this.GS = c07008_bo;
        this.enabled = new C06966_az(c02613_Yr.isEnabled());
        if (c02613_Yr.isForceDisabled()) {
            this.enabled.Z(false);
        } else if (c02613_Yr.isForceEnabled()) {
            this.enabled.Z(true);
        }
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_CLICK});
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2) && (this.agY.isHidden() || !this.agY.H(n, n2))) {
            C06223_yM c06223_yM;
            if (this.GV == null && (c06223_yM = C05125_db.getInstance().fI().k(C05656_nc.rb())) instanceof C05656_nc) {
                this.GV = (C05656_nc)c06223_yM;
            }
            if (this.GR instanceof C02612_Yq && (c06223_yM = ((C02612_Yq)((Object)this.GR)).CU()) != null) {
                C05125_db.getInstance().fI().o(C05656_nc.rb());
                C05125_db.getInstance().fI().c(c06223_yM, true);
            } else {
                this.cQ();
            }
            this.qa();
            C05125_db.getInstance().fI().o(C05658_ne.class);
            return true;
        }
        return super.m(n, n2, n3);
    }

    private void qa() {
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_INSIDE_MODS_OPEN, new C02028_Np().d("openedModName", this.GR.getName()).Qr());
    }

    protected void cQ() {
        this.GV.e(this.GR, "");
    }

    public C02613_Yr sy() {
        return this.GR;
    }

    public C07008_bo getCategory() {
        return this.GS;
    }

    public void e(C07008_bo c07008_bo) {
        this.GS = c07008_bo;
    }
}

