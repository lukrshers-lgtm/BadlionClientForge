/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01636_GU;
import net.badlion.a.C01667_Gz;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02581_YL;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C03098_aHy;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05843_rD;
import net.badlion.a.C05853_rN;
import net.badlion.a.C05854_rO;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05852_rM
extends C05843_rD {
    @C02752_aBW
    public static final String My = C01883_LC.b("Search Online Profiles", new Object[0]);
    private C06310_zu<?> Mz;
    private C01523_EN<?> BI;
    private C01667_Gz HF;
    private C01331_Ah<?> MA;
    private List<C02572_YC> MB = new ArrayList<C02572_YC>();
    private final List<String> tags = new ArrayList<String>();
    private C03098_aHy.N04070_a sortOrder = C03098_aHy.N04070_a.MOST_POPULAR;

    public C05852_rM() {
        this.bp(My);
        this.bq("");
    }

    @Override
    public Collection<C06310_zu<?>> vR() {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        this.BI = (C01523_EN)new C01523_EN().B(this::bq).bT("profile-search-modal-search");
        c06310_zuArray3[0] = this.BI;
        c06310_zuArray3[1] = new C01508_Dz<C03098_aHy.N04070_a>(C03098_aHy.N04070_a.MOST_POPULAR, C03098_aHy.N04070_a.values(), n04070_a -> {
            this.sortOrder = n04070_a;
            this.bq(this.BI.Eg().DU());
        }, C03098_aHy.N04070_a::getNiceName).bT("profile-search-modal-dropdown");
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-line")).d(c06310_zuArray3);
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-button-container")).l(this.vX());
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-top-container")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        this.HF = this.ta();
        c06310_zuArray4[0] = this.HF;
        this.Mz = ((C06309_zt)new C06309_zt().bT("profile-search-modal-center-container")).d(c06310_zuArray4);
        c06310_zuArray[1] = this.Mz;
        return Arrays.asList(c06310_zuArray);
    }

    private Collection<C06310_zu<?>> vX() {
        ArrayList arrayList = new ArrayList();
        for (C02581_YL c02581_YL : C02581_YL.values()) {
            if (c02581_YL == C02581_YL.ALL) continue;
            arrayList.add((C06310_zu<?>)((C01729_IH)new C01729_IH(c02581_YL.getTagName()).s(new C05854_rO(this, c02581_YL)).f(new C05853_rN(this, c02581_YL))).bT("profile-search-modal-button"));
        }
        return arrayList;
    }

    private C01667_Gz ta() {
        ArrayList arrayList = new ArrayList();
        Object t = new C06309_zt().bT("profile-search-modal-page");
        if (this.MB != null) {
            for (int i = 0; i < this.MB.size(); ++i) {
                C02572_YC c02572_YC;
                if (i > 0 && i % 25 == 0) {
                    arrayList.add((C06310_zu<?>)t);
                    t = new C06309_zt().bT("profile-search-modal-page");
                }
                if ((c02572_YC = this.MB.get(i)).anS() == null) {
                    c02572_YC.fb(C05272_gP.wE.nz());
                }
                ((C06310_zu)t).y(new C01636_GU(this, c02572_YC, C05125_db.minecraft.lT().getPlayerUUID().equals(c02572_YC.anI())));
            }
        }
        arrayList.add((C06310_zu<?>)t);
        return ((C01667_Gz)new C01667_Gz(Math.min(5, arrayList.size())).bT("profile-search-modal-page-element")).q(arrayList);
    }

    public void qG() {
        if (this.HF != null) {
            this.HF.Fh();
            this.HF.rE();
            this.Mz.getChildren().remove(this.HF);
            this.HF = null;
        }
        if (this.MA != null) {
            this.MA.rE();
            this.Mz.getChildren().remove(this.MA);
            this.MA = null;
        }
        if (this.MB != null) {
            this.HF = this.ta();
            this.Mz.y(this.HF);
            this.HF.k(this);
            this.Mz.Bl();
        } else {
            this.br(C01883_LC.b("No profiles found", new Object[0]));
        }
    }

    public void vY() {
        this.bq(this.BI.Eg().DU());
    }

    private void bq(String string) {
        if (this.HF != null) {
            this.HF.rE();
            this.Mz.getChildren().remove(this.HF);
            this.HF = null;
        }
        if (this.MA == null) {
            this.br(C01883_LC.b("Loading...", new Object[0]));
        }
        C05125_db.getInstance().fU().a(string, this.tags, null, this.sortOrder, 0, 30);
    }

    private void br(String string) {
        this.MA = (C01331_Ah)new C01331_Ah(string).bT("profile-search-modal-text");
        this.Mz.y(this.MA);
        this.MA.k(this);
        this.Mz.Bl();
    }

    public List<C02572_YC> vZ() {
        return this.MB;
    }

    static /* synthetic */ List a(C05852_rM c05852_rM) {
        return c05852_rM.tags;
    }

    static /* synthetic */ C01523_EN b(C05852_rM c05852_rM) {
        return c05852_rM.BI;
    }

    static /* synthetic */ void a(C05852_rM c05852_rM, String string) {
        c05852_rM.bq(string);
    }
}

