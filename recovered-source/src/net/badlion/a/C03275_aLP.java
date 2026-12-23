/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02478_WO;
import net.badlion.a.C02483_WT;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03212_aKF;
import net.badlion.a.C03276_aLQ;
import net.badlion.a.C03277_aLR;
import net.badlion.a.C03279_aLT;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03347_aMi;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03351_aMm;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03357_aMs;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C03275_aLP
extends C03343_aMe {
    private final C03344_aMf<C03279_aLT.N04317_a> cPo = new C03344_aMf();
    private final C03344_aMf<Map<C02474_WK, C02474_WK>> cPp = new C03344_aMf();
    private final C03344_aMf<C03351_aMm> cPq = new C03344_aMf();
    private final C03344_aMf<List<String>> cMN = new C03344_aMf();
    private final C03344_aMf<C03349_aMk> cMO = new C03344_aMf();
    private final C03344_aMf<Boolean> cPr = new C03344_aMf();
    private final C03344_aMf<Boolean> cPs = new C03344_aMf();
    private final C03344_aMf<Boolean> cPt = new C03344_aMf();
    private final C03344_aMf<Boolean> cPu = new C03344_aMf();
    private final C03344_aMf<C03349_aMk> cPv = new C03344_aMf();
    private final C03344_aMf<List<C03279_aLT.N04318_b>> cPw = new C03344_aMf();
    private final C03344_aMf<List<C02538_XV>> cPx = new C03344_aMf();
    private final C03344_aMf<C03357_aMs> cPy = new C03344_aMf();
    private final C03344_aMf<C03347_aMi> cPz = new C03344_aMf();
    private String cPA;

    private Map<C02474_WK, C02474_WK> b(C03341_aMc.N04384_a n04384_a) {
        Object object;
        Object object2;
        HashMap<C02474_WK, C02474_WK> hashMap = new HashMap<C02474_WK, C02474_WK>();
        Map<String, String> map = n04384_a.getProperties();
        String string = map.get("texture");
        if (string != null) {
            object2 = this.bGb();
            object = this.mS(string);
            if (object2 != null && object != null) {
                hashMap.put((C02474_WK)object2, (C02474_WK)object);
            }
        }
        object2 = "texture.";
        object = map.keySet();
        Iterator<String> iterator = object.iterator();
        while (iterator.hasNext()) {
            String string2 = iterator.next();
            if (!string2.startsWith((String)object2)) continue;
            String string3 = string2.substring(((String)object2).length());
            if ((string3 = string3.replace('\\', '/')).startsWith("/")) {
                string3 = string3.substring(1);
            }
            if (string3.endsWith(".png")) {
                string3 = string3.substring(0, string3.length() - 4);
            }
            String string4 = "textures/gui/" + string3 + ".png";
            String string5 = map.get(string2);
            C02474_WK c02474_WK = C05125_db.jd.dY(string4);
            C02474_WK c02474_WK2 = this.mS(string5);
            hashMap.put(c02474_WK, c02474_WK2);
        }
        return hashMap;
    }

    private C02474_WK mS(@NotNull String string) {
        String string2 = string.trim();
        String string3 = this.bGc();
        assert (string3 != null);
        String string4 = C03212_aKF.ai(string2, string3);
        if (!string4.endsWith(".png")) {
            string4 = string4 + ".png";
        }
        return C05125_db.jd.dY(string3 + "/" + string4);
    }

    @Nullable
    private C02474_WK bGb() {
        C03279_aLT.N04317_a n04317_a = this.cPo.get();
        if (n04317_a == null) {
            return null;
        }
        switch (n04317_a) {
            case ANVIL: {
                return C02478_WO.aMB;
            }
            case BEACON: {
                return C02478_WO.aMC;
            }
            case BREWING_STAND: {
                return C02478_WO.aMD;
            }
            case CHEST: {
                return C02478_WO.aME;
            }
            case CRAFTING: {
                return C02478_WO.aMF;
            }
            case HORSE: {
                return C02478_WO.aMG;
            }
            case DISPENSER: {
                return C02478_WO.aMH;
            }
            case ENCHANTMENT: {
                return C02478_WO.aMI;
            }
            case FURNACE: {
                return C02478_WO.aMJ;
            }
            case HOPPER: {
                return C02478_WO.aMK;
            }
            case INVENTORY: {
                return C02478_WO.aML;
            }
            case SHULKER_BOX: {
                return C02478_WO.aMM;
            }
            case VILLAGER: {
                return C02478_WO.aMN;
            }
        }
        return null;
    }

    public boolean a(C03279_aLT.N04317_a n04317_a, C02554_Xl c02554_Xl, C02599_Yd c02599_Yd, C02508_Ws c02508_Ws) {
        if (!this.a(n04317_a, c02554_Xl, c02599_Yd)) {
            return false;
        }
        C03351_aMm c03351_aMm = this.cPq.get();
        if (c03351_aMm != null) {
            String string = c02508_Ws.afY();
            return c03351_aMm.matches(string);
        }
        switch (n04317_a) {
            case BEACON: {
                return this.f(c02599_Yd, c02554_Xl);
            }
            case CHEST: {
                return this.e(c02599_Yd, c02554_Xl);
            }
            case DISPENSER: {
                return this.d(c02599_Yd, c02554_Xl);
            }
            case SHULKER_BOX: {
                return this.c(c02599_Yd, c02554_Xl);
            }
        }
        return true;
    }

    public boolean a(C03279_aLT.N04317_a n04317_a, C02367_UJ c02367_UJ, C02599_Yd c02599_Yd) {
        if (!this.a(n04317_a, new C02525_XI((int)c02367_UJ.lO(), (int)c02367_UJ.lP(), (int)c02367_UJ.lQ()), c02599_Yd)) {
            return false;
        }
        C03351_aMm c03351_aMm = this.cPq.get();
        if (c03351_aMm != null) {
            String string = c02367_UJ.WM().toString();
            return c03351_aMm.matches(string);
        }
        switch (n04317_a) {
            case HORSE: {
                return this.an(c02367_UJ);
            }
            case VILLAGER: {
                return this.am(c02367_UJ);
            }
        }
        return true;
    }

    private boolean am(C02367_UJ c02367_UJ) {
        C03357_aMs c03357_aMs = this.cPy.get();
        if (c03357_aMs != null) {
            return c03357_aMs.ap(c02367_UJ);
        }
        return false;
    }

    private boolean an(C02367_UJ c02367_UJ) {
        C03347_aMi c03347_aMi = this.cPz.get();
        if (c03347_aMi != null) {
            return c03347_aMi.ap(c02367_UJ);
        }
        return false;
    }

    private boolean a(C03279_aLT.N04317_a n04317_a, C02554_Xl c02554_Xl, C02599_Yd c02599_Yd) {
        if (this.cPo.get() != n04317_a) {
            return false;
        }
        String string = c02599_Yd.S(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        List<String> list = this.cMN.get();
        if (list != null && !list.contains(string)) {
            return false;
        }
        C03349_aMk c03349_aMk = this.cMO.get();
        return c03349_aMk == null || c03349_aMk.aa(c02554_Xl.getY());
    }

    private boolean c(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        if (!c02541_XY.amv()) {
            return false;
        }
        List<C02538_XV> list = this.cPx.get();
        if (list != null) {
            C02538_XV c02538_XV = c02541_XY.amw();
            return list.contains((Object)c02538_XV);
        }
        return true;
    }

    private boolean d(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        if (!c02541_XY.amu()) {
            return false;
        }
        List<C03279_aLT.N04318_b> list = this.cPw.get();
        if (list != null) {
            C03279_aLT.N04318_b n04318_b = c02541_XY.aat() ? C03279_aLT.N04318_b.DROPPER : C03279_aLT.N04318_b.DISPENSER;
            return list.contains((Object)n04318_b);
        }
        return true;
    }

    private boolean e(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        if (c02541_XY.amy()) {
            C02483_WT c02483_WT = c02541_XY.amA();
            boolean bl = c02483_WT != C02483_WT.SINGLE;
            boolean bl2 = c02541_XY.amz();
            boolean bl3 = C03279_aLT.cPE;
            boolean bl4 = false;
            return this.d(bl, bl2, bl3, bl4);
        }
        if (c02541_XY.amx()) {
            return this.d(false, false, false, true);
        }
        return false;
    }

    private boolean d(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        Boolean bl5 = this.cPr.get();
        Boolean bl6 = this.cPs.get();
        Boolean bl7 = this.cPt.get();
        Boolean bl8 = this.cPu.get();
        if (bl5 != null && bl5 != bl) {
            return false;
        }
        if (bl6 != null && bl6 != bl2) {
            return false;
        }
        if (bl7 != null && bl7 != bl3) {
            return false;
        }
        return bl8 == null || bl8 == bl4;
    }

    private boolean f(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        C02540_XX c02540_XX = c02541_XY.alX();
        if (c02541_XY.alX() == null || !c02540_XX.aay()) {
            return false;
        }
        C03349_aMk c03349_aMk = this.cPv.get();
        if (c03349_aMk != null) {
            return c03349_aMk.aa(c02541_XY.h(c02554_Xl));
        }
        return true;
    }

    public C02474_WK C(C02474_WK c02474_WK) {
        Map<C02474_WK, C02474_WK> map = this.cPp.get();
        if (map == null) {
            return c02474_WK;
        }
        C02474_WK c02474_WK2 = map.get(c02474_WK);
        return c02474_WK2 == null ? c02474_WK : c02474_WK2;
    }

    @Override
    protected void bED() {
        this.a("container", this.cPo, C03355_aMq.q(C03279_aLT.N04317_a.values()));
        this.a("biomes", this.cMN, C03355_aMq.a(C03355_aMq.cQs));
        this.a("heights", this.cMO, C03355_aMq.cQv);
        this.a("levels", this.cPv, C03355_aMq.cQv);
        this.a("nbtName", this.cPq, C03355_aMq.cQz);
        this.a("variants", this.cPw, new C03276_aLQ(this));
        this.a("texture", this.cPp, new C03277_aLR(this));
        this.a("large", this.cPr, C03355_aMq.cQo);
        this.a("trapped", this.cPs, C03355_aMq.cQo);
        this.a("christmas", this.cPt, C03355_aMq.cQo);
        this.a("ender", this.cPu, C03355_aMq.cQo);
        this.a("colors", this.cPx, C03355_aMq.a(C03355_aMq.q(C02538_XV.values())));
        this.a("professions", this.cPy, C03355_aMq.cQC);
        this.a("variants", this.cPz, C03355_aMq.cQD);
    }

    private C03279_aLT.N04318_b[] a(C03279_aLT.N04317_a n04317_a) {
        C03279_aLT.N04318_b[] n04318_bArray;
        C03279_aLT.N04317_a n04317_a2 = this.cPo.get();
        if (n04317_a2 == C03279_aLT.N04317_a.HORSE) {
            return new C03279_aLT.N04318_b[]{C03279_aLT.N04318_b.HORSE, C03279_aLT.N04318_b.DONKEY, C03279_aLT.N04318_b.MULE, C03279_aLT.N04318_b.LLAMA};
        }
        if (n04317_a == C03279_aLT.N04317_a.DISPENSER) {
            C03279_aLT.N04318_b[] n04318_bArray2 = new C03279_aLT.N04318_b[2];
            n04318_bArray2[0] = C03279_aLT.N04318_b.DISPENSER;
            n04318_bArray = n04318_bArray2;
            n04318_bArray2[1] = C03279_aLT.N04318_b.DROPPER;
        } else {
            n04318_bArray = new C03279_aLT.N04318_b[]{};
        }
        return n04318_bArray;
    }

    private String bGc() {
        if (this.cPA == null) {
            String string = "optifine/" + this.bGs().bGq();
            int n = string.lastIndexOf(47);
            this.cPA = n < 0 ? "" : string.substring(0, n);
        }
        return this.cPA;
    }

    static /* synthetic */ C03344_aMf a(C03275_aLP c03275_aLP) {
        return c03275_aLP.cPo;
    }

    static /* synthetic */ C03279_aLT.N04318_b[] a(C03275_aLP c03275_aLP, C03279_aLT.N04317_a n04317_a) {
        return c03275_aLP.a(n04317_a);
    }

    static /* synthetic */ Map a(C03275_aLP c03275_aLP, C03341_aMc.N04384_a n04384_a) {
        return c03275_aLP.b(n04384_a);
    }
}

