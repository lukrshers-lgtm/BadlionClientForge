/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01697_Hc;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02581_YL;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C05125_db;
import net.badlion.a.C05843_rD;
import net.badlion.a.C05883_rr;
import net.badlion.a.C05884_rs;
import net.badlion.a.C05885_rt;
import net.badlion.a.C05886_ru;
import net.badlion.a.C05887_rv;
import net.badlion.a.C05888_rw;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05882_rq
extends C05843_rD {
    private static final Logger LOGGER = LogManager.getLogger(C05882_rq.class);
    @C02752_aBW
    public static final String Mf = C01883_LC.b("Edit Profile", new Object[0]);
    private static final ExecutorService Mg = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Badlion-Icon-Browse-Thread-%d").build());
    private final C01697_Hc<?> Mh;
    private final C02572_YC Mi;
    private C01328_Ae<?> Mj;
    private C01518_EI<?> Mk;
    private C01518_EI<?> Ml;
    private final List<String> tags = new ArrayList<String>();

    public C05882_rq(C01697_Hc<?> c01697_Hc, C02572_YC c02572_YC) {
        this.Mh = c01697_Hc;
        this.Mi = c02572_YC;
        this.tags.addAll(this.Mi.anG());
        this.bp(Mf);
    }

    @Override
    public Collection<C06310_zu<?>> vR() {
        C06310_zu[] c06310_zuArray = new C06310_zu[5];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Profile Name", new Object[0])).bT("profile-edit-modal-text");
        this.Mk = (C01518_EI)new C01518_EI("", this.Mi.getName()).bT("profile-edit-modal-input");
        c06310_zuArray2[1] = this.Mk;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("profile-edit-modal-line")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Profile Icon", new Object[0])).bT("profile-edit-modal-text");
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.Mj = (C01328_Ae)new C01328_Ae(this.Mi.kr()).bT("profile-edit-modal-icon");
        c06310_zuArray4[0] = this.Mj;
        c06310_zuArray4[1] = ((C01312_AO)new C01312_AO(C01883_LC.b("Select File", new Object[0])).f(new C05883_rr(this))).bT("profile-edit-modal-button");
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("profile-edit-modal-icon-container")).d(c06310_zuArray4);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("profile-edit-modal-icon-line")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = new C01331_Ah(C01883_LC.b("Profile Description", new Object[0])).bT("profile-edit-modal-text");
        this.Ml = (C01518_EI)new C01518_EI("", this.Mi.getDescription()).bT("profile-edit-modal-input");
        c06310_zuArray5[1] = this.Ml;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("profile-edit-modal-line")).d(c06310_zuArray5);
        c06310_zuArray[3] = ((C06309_zt)new C06309_zt().bT("profile-edit-modal-tag-button-container")).l(this.vS());
        c06310_zuArray[4] = ((C06309_zt)new C06309_zt().bT("profile-edit-modal-bottom-button-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).f(new C05884_rs(this))).bT("profile-edit-modal-bottom-button"), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Update", new Object[0])).f(new C05885_rt(this))).bT("profile-edit-modal-bottom-button")).bT("profile-edit-modal-update-button")});
        return Arrays.asList(c06310_zuArray);
    }

    private Collection<C06310_zu<?>> vS() {
        ArrayList arrayList = new ArrayList();
        for (C02581_YL c02581_YL : C02581_YL.values()) {
            if (c02581_YL == C02581_YL.ALL) continue;
            arrayList.add((C06310_zu<?>)((C01729_IH)new C01729_IH(c02581_YL.getTagName()).s(new C05887_rv(this, c02581_YL)).f(new C05886_ru(this, c02581_YL))).bT("profile-edit-modal-tag-button"));
        }
        return arrayList;
    }

    private void vT() {
        Mg.execute(new C05888_rw(this));
    }

    private void vU() {
        if (!this.Mk.Eg().DU().isEmpty()) {
            if (this.Mi.getName().equals(this.Mk.Eg().DU())) {
                C05125_db.getInstance().getModProfileManager().c(this.Mi, null);
            } else {
                C05125_db.getInstance().getModProfileManager().b(this.Mi, this.Mk.Eg().DU());
            }
        }
        this.Mi.setDescription(this.Ml.Eg().DU());
        this.Mi.I(this.tags);
    }

    static /* synthetic */ void a(C05882_rq c05882_rq) {
        c05882_rq.vT();
    }

    static /* synthetic */ void b(C05882_rq c05882_rq) {
        c05882_rq.vU();
    }

    static /* synthetic */ List c(C05882_rq c05882_rq) {
        return c05882_rq.tags;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }

    static /* synthetic */ C02572_YC d(C05882_rq c05882_rq) {
        return c05882_rq.Mi;
    }

    static /* synthetic */ C01328_Ae e(C05882_rq c05882_rq) {
        return c05882_rq.Mj;
    }

    static /* synthetic */ C01697_Hc f(C05882_rq c05882_rq) {
        return c05882_rq.Mh;
    }
}

