/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01698_Hd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C05125_db;
import net.badlion.a.C05809_qW;
import net.badlion.a.C05840_rA;
import net.badlion.a.C05841_rB;
import net.badlion.a.C05842_rC;
import net.badlion.a.C05843_rD;
import net.badlion.a.C05891_rz;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05890_ry
extends C05843_rD {
    @C02752_aBW
    public static final String Mq = C01883_LC.b("Profile Presets", new Object[0]);
    private C02572_YC Mr;

    public C05890_ry() {
        this.bp(Mq);
    }

    @Override
    public Collection<C06310_zu<?>> vR() {
        return Arrays.asList(((C06309_zt)new C06309_zt().bT("profile-preset-modal-center-container")).l(this.vW()), ((C01325_Ab)new C01325_Ab().bT("profile-preset-modal-bottom-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Add Profile", new Object[0])).f(new C05891_rz(this))).bT("profile-preset-modal-button")}));
    }

    private Collection<C06310_zu<?>> vW() {
        ArrayList arrayList = new ArrayList();
        List<C02572_YC> list = C05125_db.getInstance().getModProfileManager().aoq();
        Collections.sort(list, new C05840_rA(this));
        for (C02572_YC c02572_YC : list) {
            arrayList.add((C06310_zu<?>)((C01698_Hd)new C01698_Hd(c02572_YC).j(new C05842_rC(this, c02572_YC))).f(new C05841_rB(this, c02572_YC)));
        }
        return arrayList;
    }

    private void f(C02572_YC c02572_YC) {
        C05125_db.getInstance().getModProfileManager().b(c02572_YC, (C02608_Ym)null);
        this.close();
        C05809_qW c05809_qW = C05125_db.getInstance().fI().r(C05809_qW.rb());
        if (c05809_qW != null) {
            c05809_qW.sF();
        }
    }

    static /* synthetic */ C02572_YC a(C05890_ry c05890_ry) {
        return c05890_ry.Mr;
    }

    static /* synthetic */ void a(C05890_ry c05890_ry, C02572_YC c02572_YC) {
        c05890_ry.f(c02572_YC);
    }

    static /* synthetic */ C02572_YC b(C05890_ry c05890_ry, C02572_YC c02572_YC) {
        c05890_ry.Mr = c02572_YC;
        return c05890_ry.Mr;
    }
}

