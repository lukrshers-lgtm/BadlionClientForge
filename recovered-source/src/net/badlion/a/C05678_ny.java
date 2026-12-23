/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01778_JD;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C03838_aeM;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C03841_aeP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05679_nz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06273_zJ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05678_ny
extends C06223_yM {
    private static int GZ = 0;
    private static int Ha = -1;
    private final C06309_zt Hb;
    private final C06273_zJ Hc;
    private final List<C03840_aeO> Hd;

    public C05678_ny(List<C03840_aeO> list) {
        if (Ha != list.size()) {
            GZ = 0;
            Ha = list.size();
        }
        C03840_aeO c03840_aeO = list.get(GZ);
        this.Hd = list;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01324_Aa("jei", c03840_aeO.BB().getDisplayName() + C01883_LC.b(" Recipe", new Object[0]), new C06310_zu[0]);
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        this.Hb = (C06309_zt)((C06309_zt)new C06309_zt().bT("jei-crafting-grid")).l(this.d(c03840_aeO));
        c06310_zuArray2[0] = this.Hb;
        c06310_zuArray2[1] = ((C06310_zu)new C01328_Ae(C05272_gP.xs).bx(true)).bT("jei-crafting-arrow");
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.Hc = new C06273_zJ(c03840_aeO);
        c06310_zuArray3[0] = this.Hc;
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("jei-crafting-result")).d(c06310_zuArray3);
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("jei-crafting-content-container")).d(c06310_zuArray2);
        Object t = ((C06309_zt)new C06309_zt().bT("jei-crafting-main-container")).d(c06310_zuArray);
        this.aM(true);
        this.zy().v((C06310_zu<?>)t);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.qr();
        C05125_db.getInstance().fI().k(C05679_nz.class);
    }

    public C05678_ny(C03840_aeO c03840_aeO) {
        this(C05678_ny.c(c03840_aeO));
    }

    private static List<C03840_aeO> c(C03840_aeO c03840_aeO) {
        ArrayList<C03840_aeO> arrayList = new ArrayList<C03840_aeO>();
        arrayList.add(c03840_aeO);
        if (c03840_aeO.awa() != null) {
            arrayList.addAll(c03840_aeO.awa());
        }
        return arrayList;
    }

    @Override
    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        if (this.sR().awf().mh() != C02565_Xw.N03455_a.KEY_UNKNOWN && this.sR().awf().aa(n)) {
            C01778_JD c01778_JD = C05125_db.getInstance().fI().Ae();
            if (this.Hc == null || !this.Hc.Q(c01778_JD.getX(), c01778_JD.getY())) {
                for (C06310_zu<?> c06310_zu : this.Hb.getChildren()) {
                    for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
                        if (((C06273_zJ)c06310_zu2).Q(c01778_JD.getX(), c01778_JD.getY())) break;
                    }
                }
            }
        }
        return super.a(c2, n, bl, bl2);
    }

    public C06273_zJ sQ() {
        return this.Hc;
    }

    private Collection<C06310_zu<?>> d(C03840_aeO c03840_aeO) {
        ArrayList arrayList = new ArrayList();
        int n = 0;
        for (int i = 0; i < 3; ++i) {
            C03838_aeM c03838_aeM = c03840_aeO.avZ();
            for (int j = 0; j < 3; ++j) {
                Object object;
                Object t = new C01325_Ab().bT("jei-crafting-grid-slot");
                if (n < c03838_aeM.avU().length && j < c03838_aeM.avV()) {
                    object = c03838_aeM.avU()[n];
                    if (object == null) {
                        ((C06310_zu)t).y(new C06273_zJ(null));
                    } else {
                        String string = object.kC().aaq() + "_" + object.aaJ();
                        C03840_aeO c03840_aeO2 = this.sR().fI(string);
                        Object t2 = new C06273_zJ(c03840_aeO2 == null ? new C03840_aeO((C02444_Vh)object, null) : c03840_aeO2).bT("jei-crafting-item");
                        ((C06310_zu)t).y((C06310_zu<?>)t2);
                    }
                    ++n;
                } else {
                    object = new C06273_zJ(null).bT("jei-crafting-item");
                    ((C06310_zu)t).y((C06310_zu<?>)object);
                }
                arrayList.add((C06310_zu<?>)t);
            }
        }
        return arrayList;
    }

    @Override
    public void render() {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled()) {
            C05125_db.iW.s(0.0f, 0.0f, -100.0f);
            C05265_gI.a(0.0f, 0.0f, (float)C05125_db.minecraft.UI(), (float)C05125_db.minecraft.UJ(), this.TW.HJ());
            C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        }
        super.render();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Hd.size() > 1 && this.zO() >= 30) {
            ++GZ;
            GZ %= this.Hd.size();
            C05125_db.getInstance().fI().o(C05678_ny.class);
            C05125_db.getInstance().fI().f(new C05678_ny(this.Hd));
        }
    }

    private C03841_aeP sR() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getJustEnoughItems();
    }
}

