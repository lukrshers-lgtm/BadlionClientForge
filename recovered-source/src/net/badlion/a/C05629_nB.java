/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05630_nC;
import net.badlion.a.C05631_nD;
import net.badlion.a.C05632_nE;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C05629_nB
extends C05794_qH {
    private static final DateFormat Hf = new SimpleDateFormat("MMM dd, yyyy HH:mm:ss");
    private final C06310_zu<?> Hg;
    private String Hh;

    public C05629_nB(Class<? extends C06223_yM> clazz) {
        this.g(clazz);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Name History", new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(new C05630_nC(this))});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Profile Name:", new Object[0])).bT("popup-menu-label"), ((C06310_zu)new C01518_EI(C01883_LC.b("Name", new Object[0]), (C07049_cx<String>)new C05631_nD(this)).bk(16)).bT("popup-menu-input-field")});
        this.Hg = new C06309_zt().bT("popup-namehistory-menu-anchor");
        c06310_zuArray[2] = this.Hg;
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-namehistory-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void aY(String string) {
        C05125_db.jp.l(new C05632_nE(this, string));
        this.Hh = string;
    }

    static /* synthetic */ String a(C05629_nB c05629_nB) {
        return c05629_nB.Hh;
    }

    static /* synthetic */ void a(C05629_nB c05629_nB, String string) {
        c05629_nB.aY(string);
    }

    static /* synthetic */ C06310_zu b(C05629_nB c05629_nB) {
        return c05629_nB.Hg;
    }

    static /* synthetic */ DateFormat sS() {
        return Hf;
    }
}

