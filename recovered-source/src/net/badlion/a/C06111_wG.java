/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01330_Ag;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01558_Ew;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06112_wH;
import net.badlion.a.C06113_wI;
import net.badlion.a.C06114_wJ;
import net.badlion.a.C06115_wK;
import net.badlion.a.C06116_wL;
import net.badlion.a.C06117_wM;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C06111_wG
extends C06154_wx {
    private final C06309_zt Rw;
    private final C01558_Ew<?> FO;
    private C06310_zu<?> Ro;

    public C06111_wG() {
        super("left-blcs-menu");
        this.xy();
        this.Rw = (C06309_zt)((C06309_zt)new C06309_zt().bT("left-blcs-menu-container")).y(this.b(false, this.Rk));
        this.FO = (C01558_Ew)new C01558_Ew(C01883_LC.b("Category", new Object[0]), (C01488_Df)C06110_wF.NONE, (C01488_Df[])C06110_wF.settings(), (C07049_cx)new C06112_wH(this), (Function)new C06113_wI(this)).y(this.Rw);
        this.FO.a(C03084_aHk.SETTINGS);
        this.BI = this.FO.sk();
        this.BI.B(new C06114_wJ(this));
        this.BI.a(new C01860_Kg());
        this.p(this.FO);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.RIGHT, 100L));
        this.bQ("settings-menu");
        this.a(1, new C01797_JW(C01883_LC.b("New Emote Settings", new Object[0]), C01883_LC.b("We added new options for emotes for you to use", new Object[0]), this.Ro));
    }

    public C01558_Ew<?> xH() {
        return this.FO;
    }

    public void aA(boolean bl) {
        this.a(bl, null);
    }

    @Override
    protected C06110_wF sO() {
        return C06110_wF.NONE;
    }

    @Override
    public void b(C06110_wF c06110_wF) {
        this.a(false, c06110_wF);
    }

    public void a(boolean bl, C06110_wF c06110_wF) {
        c06110_wF = c06110_wF == null ? this.Rk : c06110_wF;
        for (C06310_zu<?> c06310_zu : this.Rw.getChildren()) {
            c06310_zu.rE();
        }
        this.Rw.getChildren().clear();
        this.Rw.y(this.b(bl, c06110_wF));
        for (C06310_zu<?> c06310_zu : this.Rw.getChildren()) {
            c06310_zu.k(this);
        }
        this.Rw.Bl();
        this.FO.a(C01883_LC.b("Category", new Object[0]), c06110_wF, C06110_wF.settings(), new C06115_wK(this), new C06116_wL(this));
        super.b(c06110_wF);
    }

    private C06310_zu<?> b(boolean bl, C06110_wF c06110_wF) {
        if (!bl && c06110_wF == C06110_wF.NONE) {
            return ((C06309_zt)new C06309_zt().bT("smm-mods-container-main")).l(this.xI());
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("smm-mod-options-header")).d(new C06310_zu[]{new C01331_Ah(c06110_wF.getName()).bT("smm-mod-options-header-title"), new C01299_AB("mod-options").f(new C06117_wM(this))});
        c06310_zuArray[1] = new C01427_CX().bT("smm-mod-options-div");
        this.Ew = (C06285_zV)new C06285_zV().bT("left-blcs-menu-container-search");
        c06310_zuArray[2] = this.Ew;
        return ((C06309_zt)new C06309_zt().bT("left-blcs-menu-container")).d(c06310_zuArray);
    }

    private Collection<C06310_zu<?>> xI() {
        ArrayList arrayList = new ArrayList();
        for (C06110_wF c06110_wF : C06110_wF.settings()) {
            if (c06110_wF == C06110_wF.NONE) continue;
            C01330_Ag c01330_Ag = new C01330_Ag(this, c06110_wF);
            arrayList.add(c01330_Ag);
            if (c06110_wF != C06110_wF.EMOTES) continue;
            this.Ro = c01330_Ag;
        }
        return arrayList;
    }
}

