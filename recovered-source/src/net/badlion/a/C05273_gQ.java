/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01308_AK;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01596_Fh;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05274_gR;
import net.badlion.a.C05275_gS;
import net.badlion.a.C05276_gT;
import net.badlion.a.C05277_gU;
import net.badlion.a.C05278_gV;
import net.badlion.a.C05279_gW;
import net.badlion.a.C05280_gX;
import net.badlion.a.C05281_gY;
import net.badlion.a.C05282_gZ;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05336_ha;
import net.badlion.a.C05337_hb;
import net.badlion.a.C05338_hc;
import net.badlion.a.C05339_hd;
import net.badlion.a.C05340_he;
import net.badlion.a.C05341_hf;
import net.badlion.a.C05342_hg;
import net.badlion.a.C05343_hh;
import net.badlion.a.C05345_hj;
import net.badlion.a.C05346_hk;
import net.badlion.a.C05347_hl;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05273_gQ
extends C06223_yM {
    @C02752_aBW
    public static final String Ab = C01883_LC.b("Controls", new Object[0]);
    @C02752_aBW
    public static final String RESET = C01883_LC.b("Reset Keys", new Object[0]);
    private C01331_Ah<?> Ac;
    private C01331_Ah<?> Ad;

    public C05273_gQ() {
        this((Class<? extends C06223_yM>)null);
    }

    public C05273_gQ(Class<? extends C06223_yM> clazz) {
        this.aN(true);
        this.aM(true);
        if (clazz != null) {
            this.g(clazz);
        }
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("controls-menu-container")).d(new C06310_zu[]{new C01324_Aa(Ab, new C06310_zu[0]).d(new C05274_gR(this, clazz)), ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("controls-menu-top-container")).N(C05125_db.getInstance().fr().is1_14AndUp() ? 192.0f : 92.0f)).l(this.oS()), ((C06309_zt)new C06309_zt().bT("controls-menu-main-container")).l(this.oR()), ((C01325_Ab)new C01325_Ab().bT("controls-menu-bottom-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(RESET).bT("controls-menu-bottom-button")).f(new C05338_hc(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Done", new Object[0])).bT("controls-menu-bottom-button")).f(new C05340_he(this))})});
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private Collection<C06310_zu<?>> oR() {
        ArrayList arrayList = new ArrayList();
        Map<String, ArrayList<C02468_WE>> map = C05125_db.minecraft.getGameSettings().ahE();
        for (Map.Entry<String, ArrayList<C02468_WE>> iterator : map.entrySet()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-button-category")).y((C06310_zu<?>)new C01331_Ah(C01883_LC.translate(iterator.getKey(), new Object[0])).bT("controls-menu-button-category-label")));
            for (Iterator iterator2 : iterator.getValue()) {
                arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-button-row")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("controls-menu-button-row-left-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.translate(iterator2.getDescription(), new Object[0])).bT("controls-menu-button-row-label")}), ((C06309_zt)new C06309_zt().bT("controls-menu-button-row-right-container")).d(new C06310_zu[]{new C01596_Fh((C02468_WE)((Object)iterator2)).bT("controls-menu-button-row-keybind"), new C01300_AC("controls-menu-button-row-reset", C05272_gP.vL).f(new C05341_hf(this, (C02468_WE)((Object)iterator2)))})}));
            }
        }
        TreeMap treeMap = new TreeMap(new C05342_hg(this));
        for (C05296_gn c05296_gn : C05125_db.jI.me()) {
            Iterator iterator2;
            iterator2 = c05296_gn.mq();
            Object object = (ArrayList<C05296_gn>)treeMap.get(iterator2);
            if (!c05296_gn.mt()) continue;
            if (object == null) {
                object = new ArrayList<C05296_gn>();
                treeMap.put((String)((Object)iterator2), object);
            }
            ((ArrayList)object).add(c05296_gn);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-button-category")).y((C06310_zu<?>)new C01331_Ah(((String)entry.getKey()).startsWith("Badlion") ? (String)entry.getKey() : C01883_LC.b("Badlion: {0}", entry.getKey())).bT("controls-menu-button-category-label")));
            for (Object object : (ArrayList)entry.getValue()) {
                arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-button-row")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("controls-menu-button-row-left-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b(((C05296_gn)object).getName(), new Object[0])).bT("controls-menu-button-row-label")}), ((C06309_zt)new C06309_zt().bT("controls-menu-button-row-right-container")).d(new C06310_zu[]{new C01593_Fe(((C05296_gn)object).mr(), ((C05296_gn)object).mq()).bT("controls-menu-button-row-keybind"), new C01300_AC("controls-menu-button-row-reset", C05272_gP.vL).f(new C05343_hh(this, (C05296_gn)object))})}));
            }
        }
        return arrayList;
    }

    private Collection<C06310_zu<?>> oS() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).y((C06310_zu<?>)new C01308_AK(C01883_LC.cW("Invert Mouse: {0}"), Boolean.valueOf(C05125_db.minecraft.getGameSettings().ahw()), new Boolean[]{true, false}, new C05345_hj(this), new C05346_hk(this)).bT("controls-menu-setting-button")));
        arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).y((C06310_zu<?>)new C01308_AK(C01883_LC.cW("Touchscreen Mode: {0}"), Boolean.valueOf(C05125_db.minecraft.getGameSettings().ahx()), new Boolean[]{true, false}, new C05347_hl(this), new C05275_gS(this)).bT("controls-menu-setting-button")));
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).y((C06310_zu<?>)new C01308_AK(C01883_LC.cW("Raw Input: {0}"), Boolean.valueOf(C05125_db.minecraft.getGameSettings().ahz()), new Boolean[]{true, false}, new C05276_gT(this), new C05277_gU(this)).bT("controls-menu-setting-button")));
        }
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).y((C06310_zu<?>)new C01308_AK(C01883_LC.cW("Auto Jump: {0}"), Boolean.valueOf(C05125_db.minecraft.getGameSettings().ahC()), new Boolean[]{true, false}, new C05278_gV(this), new C05279_gW(this)).bT("controls-menu-setting-button")));
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.Ac = (C01331_Ah)new C01331_Ah(C01883_LC.b("Sensitivity: {0}", this.ac(C05125_db.minecraft.getGameSettings().ahy()))).bT("controls-menu-setting-slider-label");
        c06310_zuArray[0] = this.Ac;
        c06310_zuArray[1] = ((C01770_Iw)((C01770_Iw)new C01770_Iw(new C05280_gX(this)).bT("controls-menu-setting-slider")).D(0.0f, 1.0f)).aN(C05125_db.minecraft.getGameSettings().ahy());
        arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).d(c06310_zuArray));
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
            this.Ad = (C01331_Ah)new C01331_Ah(C01883_LC.b("Scroll Sensitivity: {0}", this.g(C05125_db.minecraft.getGameSettings().ahB()))).bT("controls-menu-setting-slider-label");
            c06310_zuArray2[0] = this.Ad;
            c06310_zuArray2[1] = ((C01770_Iw)((C01770_Iw)new C01770_Iw(new C05281_gY(this)).bT("controls-menu-setting-slider")).D(0.0f, 1.0f)).aN((float)C05125_db.minecraft.getGameSettings().ahB());
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).d(c06310_zuArray2));
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).y((C06310_zu<?>)new C01308_AK(C01883_LC.cW("Discrete Scrolling: {0}"), Boolean.valueOf(C05125_db.minecraft.getGameSettings().ahA()), new Boolean[]{true, false}, new C05282_gZ(this), new C05336_ha(this)).bT("controls-menu-setting-button")));
        }
        if (C05125_db.getInstance().fr().is1_19_3AndUp()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("controls-menu-setting-container")).y((C06310_zu<?>)new C01308_AK(C01883_LC.cW("Operator Items Tab: {0}"), Boolean.valueOf(C05125_db.minecraft.getGameSettings().ahT()), new Boolean[]{true, false}, new C05337_hb(this), new C05339_hd(this)).bT("controls-menu-setting-button")));
        }
        return arrayList;
    }

    @Override
    public void close(boolean bl) {
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().getActiveModProfile().getKeyStroke().biS();
        super.close(bl);
    }

    private String W(boolean bl) {
        return bl ? C01883_LC.b("ON", new Object[0]) : C01883_LC.b("OFF", new Object[0]);
    }

    private String ac(float f2) {
        String string = "" + (int)(f2 * 200.0f) + "%";
        if (f2 == 0.0f) {
            string = "*yawn*";
        } else if (f2 == 1.0f) {
            string = "HYPERSPEED!!!";
        }
        return string;
    }

    private String g(double d2) {
        return String.format(Locale.ROOT, "%.2f", 0.01 * Math.pow(Math.E, Math.log(1000.0) * d2));
    }

    static /* synthetic */ String a(C05273_gQ c05273_gQ, boolean bl) {
        return c05273_gQ.W(bl);
    }

    static /* synthetic */ C01331_Ah a(C05273_gQ c05273_gQ) {
        return c05273_gQ.Ac;
    }

    static /* synthetic */ String a(C05273_gQ c05273_gQ, float f2) {
        return c05273_gQ.ac(f2);
    }

    static /* synthetic */ C01331_Ah b(C05273_gQ c05273_gQ) {
        return c05273_gQ.Ad;
    }

    static /* synthetic */ String a(C05273_gQ c05273_gQ, double d2) {
        return c05273_gQ.g(d2);
    }
}

