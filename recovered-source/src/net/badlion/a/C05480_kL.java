/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01306_AI;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01660_Gs;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05470_kB;
import net.badlion.a.C05481_kM;
import net.badlion.a.C05482_kN;
import net.badlion.a.C05485_kQ;
import net.badlion.a.C05486_kR;
import net.badlion.a.C05489_kU;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05480_kL
extends C06223_yM {
    private final C01312_AO<?> Dg;
    private final C01331_Ah<?> Dh;
    private final C01331_Ah<?> Di;
    private final C01312_AO<?> Dj;
    private C01312_AO<?> Dk;

    public C05480_kL(C02961_aFT c02961_aFT, C05470_kB c05470_kB) {
        String string2;
        this.aN(true);
        this.aM(true);
        this.b(c05470_kB);
        C01306_AI c01306_AI = null;
        C01312_AO c01312_AO = null;
        boolean bl = C05125_db.getInstance().fT().d(c02961_aFT);
        boolean bl2 = C05125_db.getInstance().fT().e(c02961_aFT);
        if (c02961_aFT.bxb() != null && !c02961_aFT.bxb().isEmpty()) {
            c01306_AI = (C01306_AI)((C01306_AI)new C01306_AI("data-pack-view-menu-preview", C05272_gP.yX, C01883_LC.b("View Preview", new Object[0])).bT("data-pack-view-menu-download data-pack-youtube")).f(new C05481_kM(this, c02961_aFT));
        }
        if (c02961_aFT.bxd() != null && !c02961_aFT.bxd().isEmpty()) {
            this.Dk = c01312_AO = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Download Resource Pack", new Object[0])).bT("data-pack-view-menu-download")).f(new C05482_kN(this, c02961_aFT));
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        int n = 0;
        for (String string2 : c02961_aFT.Fe()) {
            String string3 = c02961_aFT.bxk().get(string2);
            if (string3 == null && !string2.isEmpty()) {
                string3 = "datapack-" + c02961_aFT.getId() + "-image-" + n;
                C05125_db.jl.d(string3, string2, true);
                c02961_aFT.bxk().put(string2, string3);
            }
            arrayList.add(string3);
            ++n;
        }
        C01660_Gs c01660_Gs = (C01660_Gs)new C01660_Gs().bT("data-pack-view-menu-images");
        c01660_Gs.p(arrayList);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("data-pack-view-menu-title-container")).d(new C06310_zu[]{new C01331_Ah(c02961_aFT.getName()).bT("data-pack-view-menu-title"), new C01299_AB("data-pack-view-menu").f(new C05485_kQ(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[5];
        c06310_zuArray2[0] = c01660_Gs;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[6];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("Published By {0}", c02961_aFT.amZ())).bT("data-pack-view-menu-stat");
        c06310_zuArray4[1] = new C01331_Ah(C01883_LC.b("Created On {0}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(c02961_aFT.bxh())))).bT("data-pack-view-menu-stat");
        c06310_zuArray4[2] = new C01331_Ah(C01883_LC.b("Updated On {0}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(c02961_aFT.bxi())))).bT("data-pack-view-menu-stat");
        c06310_zuArray4[3] = ((C06309_zt)new C06309_zt().bT("data-pack-view-menu-stat-anchor")).d(new C06310_zu[]{((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.yU).bT("data-pack-view-menu-stat-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH), new C01331_Ah(C01883_LC.b("{0} views", c02961_aFT.bxg() + (bl ? 1 : 0))).bT("data-pack-view-menu-stat")});
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = ((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.yV).bT("data-pack-view-menu-stat-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
        this.Dh = (C01331_Ah)new C01331_Ah(C01883_LC.b("{0} downloads", c02961_aFT.anO() + (bl2 ? 1 : 0))).bT("data-pack-view-menu-stat");
        c06310_zuArray5[1] = this.Dh;
        c06310_zuArray4[4] = ((C06309_zt)new C06309_zt().bT("data-pack-view-menu-stat-anchor")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = ((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.yW).bT("data-pack-view-menu-stat-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
        this.Di = (C01331_Ah)new C01331_Ah(C01883_LC.b("{0} likes", c02961_aFT.bxf())).bT("data-pack-view-menu-stat");
        c06310_zuArray6[1] = this.Di;
        c06310_zuArray4[5] = ((C06309_zt)new C06309_zt().bT("data-pack-view-menu-stat-anchor")).d(c06310_zuArray6);
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("data-pack-view-menu-stats-side")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[4];
        c06310_zuArray7[0] = c01306_AI;
        this.Dj = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Download Pack", new Object[0])).bT("data-pack-view-menu-download")).f(new C05486_kR(this, c02961_aFT));
        c06310_zuArray7[1] = this.Dj;
        c06310_zuArray7[2] = c01312_AO;
        this.Dg = (C01312_AO)((C01312_AO)new C01312_AO(c02961_aFT.bxj() ? C01883_LC.b("Unlike Pack", new Object[0]) : C01883_LC.b("Like Pack", new Object[0])).bT("data-pack-view-menu-download")).f(new C05489_kU(this, c02961_aFT));
        c06310_zuArray7[3] = this.Dg;
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("data-pack-view-menu-stats-side")).d(c06310_zuArray7);
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("data-pack-view-menu-stats")).d(c06310_zuArray3);
        c06310_zuArray2[2] = new C01427_CX().bT("data-pack-view-menu-divider");
        c06310_zuArray2[3] = new C01331_Ah(C01883_LC.b("Description", new Object[0])).bT("data-pack-view-menu-description-title");
        c06310_zuArray2[4] = new C01331_Ah(c02961_aFT.getDescription()).bT("data-pack-view-menu-description");
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("data-pack-view-menu-content")).d(c06310_zuArray2);
        string2 = ((C01325_Ab)new C01325_Ab().bT("data-pack-view-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)((Object)string2));
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    static /* synthetic */ C01312_AO a(C05480_kL c05480_kL) {
        return c05480_kL.Dk;
    }

    static /* synthetic */ C01312_AO b(C05480_kL c05480_kL) {
        return c05480_kL.Dj;
    }

    static /* synthetic */ C01331_Ah c(C05480_kL c05480_kL) {
        return c05480_kL.Dh;
    }

    static /* synthetic */ C01331_Ah d(C05480_kL c05480_kL) {
        return c05480_kL.Di;
    }

    static /* synthetic */ C01312_AO e(C05480_kL c05480_kL) {
        return c05480_kL.Dg;
    }
}

