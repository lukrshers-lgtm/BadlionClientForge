/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01760_Im;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04267_amR;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05687_oG;
import net.badlion.a.C05693_oM;
import net.badlion.a.C05694_oN;
import net.badlion.a.C05695_oO;
import net.badlion.a.C05697_oQ;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05692_oL
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05692_oL.class);
    private final List<C01325_Ab<?>> Jj = new ArrayList();
    private final C01325_Ab<?> Jk;
    private final C01325_Ab<C01325_Ab<?>> Jl = new C01325_Ab();
    private final C01325_Ab<C01325_Ab<?>> Jm = new C01325_Ab();
    private final AtomicInteger Jn = new AtomicInteger();
    private final AtomicInteger Jo = new AtomicInteger();
    private final List<C01760_Im> Jp = new ArrayList<C01760_Im>();

    public C05692_oL() {
        this.aM(true);
        String string = (Object)((Object)C02489_WZ.GRAY) + "" + (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("Storage", new Object[0]) + (Object)((Object)C02489_WZ.RESET);
        String string2 = (Object)((Object)C02489_WZ.DARK_PURPLE) + "" + (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("Ender Chest", new Object[0]) + (Object)((Object)C02489_WZ.RESET);
        String string3 = (Object)((Object)C02489_WZ.YELLOW) + "" + (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("Backpack", new Object[0]) + (Object)((Object)C02489_WZ.RESET);
        String string4 = (Object)((Object)C02489_WZ.GRAY) + "" + (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("Inventory", new Object[0]) + (Object)((Object)C02489_WZ.RESET);
        String string5 = (Object)((Object)C02489_WZ.GRAY) + "" + (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("Other", new Object[0]) + (Object)((Object)C02489_WZ.RESET);
        C05693_oM c05693_oM = new C05693_oM(this);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.Jk = (C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-1");
        c06310_zuArray[0] = this.Jk;
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-2")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-2-column")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string).bT("skyblock-pages-menu-row-column-title")).d(new C06310_zu[]{((C01300_AC)new C01300_AC(C05272_gP.vs).f(new C05694_oN(this))).bT("skyblock-pages-menu-row-column-button")}), new C01331_Ah(string2).bT("skyblock-pages-menu-row-column-title-small"), this.Jl.bT("skyblock-pages-menu-row-2-column-container-small"), new C01331_Ah(string3).bT("skyblock-pages-menu-row-column-title-small"), this.Jm.bT("skyblock-pages-menu-row-2-column-container-normal")}), ((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-2-column")).d(new C06310_zu[]{new C01331_Ah(string4).bT("skyblock-pages-menu-row-column-title"), ((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-2-column-container")).l(this.tG())}), ((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-2-column")).d(new C06310_zu[]{new C01331_Ah(string5).bT("skyblock-pages-menu-row-column-title"), ((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-2-column-container")).d(new C06310_zu[]{new C01523_EN(c05693_oM).bT("skyblock-pages-menu-search")})})});
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-root")).d(c06310_zuArray);
        C04083_ait.bhc.a(new C05695_oO(this), C04267_amR.BACKPACK, C04267_amR.ENDERCHEST, C04267_amR.BACKPACK_ICONS);
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private static boolean a(C03119_aIS.N04114_l n04114_l) {
        return n04114_l.bzD().ej("i");
    }

    private List<C06309_zt> a(C04267_amR c04267_amR, List<C02444_Vh> list) {
        boolean bl = c04267_amR == C04267_amR.ENDERCHEST;
        int n = bl ? 9 : 18;
        int n2 = bl ? this.Jn.get() : this.Jo.get();
        ArrayList<C06309_zt> arrayList = new ArrayList<C06309_zt>(n);
        boolean bl2 = C05125_db.getInstance().fr().is1_14AndUp();
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().a(bl2 ? C02382_UY.PURPLE_STAINED_GLASS_PANE : C02382_UY.STAINED_GLASS_PANE, 1, 10);
        C02444_Vh c02444_Vh2 = C05125_db.minecraft.UX().a(bl2 ? C02382_UY.RED_STAINED_GLASS_PANE : C02382_UY.STAINED_GLASS_PANE, 1, 14);
        boolean bl3 = c04267_amR == C04267_amR.BACKPACK && list.size() > 0 && list.size() <= n2;
        for (int i = 0; i < n; ++i) {
            if (i < n2) {
                C06310_zu c06310_zu = new C06272_zI(c02444_Vh);
                if (bl3) {
                    c06310_zu = new C01760_Im(list.get(i), "skyblock-pages-player-inventory-item");
                }
                arrayList.add((C06309_zt)((C06309_zt)new C06309_zt().bT("skyblock-pages-inventory-item-container-" + (bl ? "echest" : "backpack"))).d(new C06310_zu[]{c06310_zu.bT("skyblock-pages-player-inventory-item")}));
                continue;
            }
            arrayList.add((C06309_zt)((C06309_zt)new C06309_zt().bT("skyblock-pages-inventory-item-container-" + (bl ? "echest" : "backpack"))).d(new C06310_zu[]{new C06272_zI(c02444_Vh2).bT("skyblock-pages-player-inventory-item")}));
        }
        return arrayList;
    }

    private List<C06309_zt> tG() {
        C01760_Im c01760_Im;
        int n;
        C02446_Vj c02446_Vj = C05125_db.minecraft.UQ().YN();
        List<C02444_Vh> list = c02446_Vj.getContents();
        ArrayList<C06309_zt> arrayList = new ArrayList<C06309_zt>(list.size());
        for (n = 9; n < list.size(); ++n) {
            c01760_Im = (C01760_Im)new C01760_Im(list.get(n), "skyblock-pages-player-inventory-item").bT("skyblock-pages-player-inventory-item");
            this.Jp.add(c01760_Im);
            arrayList.add((C06309_zt)((C06309_zt)new C06309_zt().bT("skyblock-pages-inventory-item-container")).d(c01760_Im));
        }
        for (n = 0; n < 9; ++n) {
            c01760_Im = (C01760_Im)new C01760_Im(list.get(n), "skyblock-pages-player-inventory-item").bT("skyblock-pages-player-inventory-item");
            this.Jp.add(c01760_Im);
            arrayList.add((C06309_zt)((C06309_zt)new C06309_zt().bT("skyblock-pages-inventory-item-container")).d(c01760_Im));
        }
        return arrayList;
    }

    private List<C02444_Vh> f(Map<C04267_amR, C03119_aIS.N04122_t> map) {
        C03119_aIS.N04122_t n04122_t = map.get((Object)C04267_amR.BACKPACK_ICONS);
        if (n04122_t == null) {
            return Collections.emptyList();
        }
        int n = n04122_t.inventories.size();
        ArrayList<C02444_Vh> arrayList = new ArrayList<C02444_Vh>();
        for (int i = 0; i < n; ++i) {
            C03119_aIS.N04114_l n04114_l = n04122_t.inventories.get(i);
            if (n04114_l == null || !C05692_oL.a(n04114_l)) continue;
            C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
            for (int j = 0; j < c02426_VP.adB(); ++j) {
                C02425_VO c02425_VO = c02426_VP.cY(j);
                C02444_Vh c02444_Vh = C05687_oG.a(c02425_VO);
                arrayList.add(c02444_Vh);
            }
        }
        return arrayList;
    }

    private List<N07072_b> a(Map<C04267_amR, C03119_aIS.N04122_t> map, C04267_amR c04267_amR) {
        C03119_aIS.N04122_t n04122_t = map.get((Object)c04267_amR);
        if (n04122_t == null) {
            return Collections.emptyList();
        }
        int n = n04122_t.inventories.size();
        if (c04267_amR == C04267_amR.BACKPACK) {
            this.Jo.set(n);
        }
        int n2 = 45;
        ArrayList<N07072_b> arrayList = new ArrayList<N07072_b>();
        for (int i = 0; i < n; ++i) {
            C03119_aIS.N04114_l n04114_l = n04122_t.inventories.get(i);
            if (n04114_l == null || !C05692_oL.a(n04114_l)) continue;
            C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
            n2 = c02426_VP.adB();
            N07071_a n07071_a = null;
            int n3 = c04267_amR == C04267_amR.BACKPACK ? i : 0;
            for (int j = 0; j < c02426_VP.adB(); ++j) {
                Object object;
                if (c04267_amR == C04267_amR.ENDERCHEST && j % 45 == 0 || c04267_amR == C04267_amR.BACKPACK && j % c02426_VP.adB() == 0) {
                    object = (Object)((Object)C02489_WZ.GRAY) + "" + (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("{0} Page {1}", c04267_amR.getName(), n3 + 1) + (Object)((Object)C02489_WZ.RESET);
                    n07071_a = new N07071_a((String)object, c04267_amR);
                    arrayList.add(new N07072_b(n3 + 1, n07071_a));
                    ++n3;
                }
                object = c02426_VP.cY(j);
                C02444_Vh c02444_Vh = C05687_oG.a((C02425_VO)object);
                if (n07071_a == null) continue;
                n07071_a.Jw.add(c02444_Vh);
            }
        }
        if (c04267_amR == C04267_amR.ENDERCHEST) {
            this.Jn.set(n2 / 45);
        }
        return arrayList;
    }

    public void j(List<N07072_b> list) {
        for (N07072_b n07072_b : list) {
            ArrayList arrayList = new ArrayList();
            N07071_a n07071_a = n07072_b.Jx;
            for (C02444_Vh c02444_Vh : n07071_a.Jw) {
                C01760_Im c01760_Im = (C01760_Im)new C01760_Im(c02444_Vh, "skyblock-pages-inventory-item").bT("skyblock-pages-inventory-item");
                this.Jp.add(c01760_Im);
                arrayList.add(((C06309_zt)new C06309_zt().bT("skyblock-pages-inventory-item-container-pages")).d(c01760_Im));
            }
            this.Jj.add((C01325_Ab<?>)((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-1-column")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(n07071_a.title).bT("skyblock-pages-menu-row-column-title")).d(new C06310_zu[]{n07071_a.Jv == C04267_amR.ENDERCHEST ? ((C01300_AC)new C01300_AC(C05272_gP.vs).f(new C05697_oQ(this))).bT("skyblock-pages-menu-row-column-button") : null}), ((C01325_Ab)new C01325_Ab().bT("skyblock-pages-menu-row-1-column-container")).l(arrayList)}));
        }
    }

    static /* synthetic */ List a(C05692_oL c05692_oL) {
        return c05692_oL.Jp;
    }

    static /* synthetic */ List a(C05692_oL c05692_oL, Map map, C04267_amR c04267_amR) {
        return c05692_oL.a(map, c04267_amR);
    }

    static /* synthetic */ List a(C05692_oL c05692_oL, Map map) {
        return c05692_oL.f(map);
    }

    static /* synthetic */ C01325_Ab b(C05692_oL c05692_oL) {
        return c05692_oL.Jk;
    }

    static /* synthetic */ List c(C05692_oL c05692_oL) {
        return c05692_oL.Jj;
    }

    static /* synthetic */ List a(C05692_oL c05692_oL, C04267_amR c04267_amR, List list) {
        return c05692_oL.a(c04267_amR, list);
    }

    static /* synthetic */ C01325_Ab d(C05692_oL c05692_oL) {
        return c05692_oL.Jl;
    }

    static /* synthetic */ C01325_Ab e(C05692_oL c05692_oL) {
        return c05692_oL.Jm;
    }

    private static class N07072_b {
        final int index;
        final N07071_a Jx;

        public N07072_b(int n, N07071_a n07071_a) {
            this.index = n;
            this.Jx = n07071_a;
        }
    }

    private static class N07071_a {
        final String title;
        final C04267_amR Jv;
        final List<C02444_Vh> Jw = new ArrayList<C02444_Vh>();

        N07071_a(String string, C04267_amR c04267_amR) {
            this.title = string;
            this.Jv = c04267_amR;
        }
    }
}

