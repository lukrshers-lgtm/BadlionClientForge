/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02538_XV;
import net.badlion.a.C03317_aME;
import net.badlion.a.C03320_aMH;
import net.badlion.a.C03321_aMI;
import net.badlion.a.C03322_aMJ;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03351_aMm;
import net.badlion.a.C03352_aMn;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03357_aMs;
import net.badlion.a.C03359_aMu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;

public class C03319_aMG
extends C03343_aMe {
    private static final Function<Map<Integer, Set<String>>, Map<Integer, Set<String>>> cQW = new C03320_aMH();
    public final C03344_aMf<Map<Integer, C03349_aMk>> cQX = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03349_aMk>> cQY = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03359_aMu>> cMX = new C03344_aMf();
    public final C03344_aMf<Map<Integer, Set<String>>> cMN = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03349_aMk>> cMO = new C03344_aMf();
    private final C03344_aMf<Map<Integer, Integer>> cMP = new C03344_aMf();
    private final C03344_aMf<Map<Integer, Integer>> cMQ = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03351_aMm>> cQZ = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03357_aMs>> cRa = new C03344_aMf();
    public final C03344_aMf<Map<Integer, Set<C02538_XV>>> cRb = new C03344_aMf();
    private final C03344_aMf<Map<Integer, Set<C02538_XV>>> cOo = new C03344_aMf();
    public final C03344_aMf<Map<Integer, Boolean>> cRc = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03352_aMn>> cRd = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03349_aMk>> cRe = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03349_aMk>> cRf = new C03344_aMf();
    public final C03344_aMf<Map<Integer, Set<String>>> cRg = new C03344_aMf();
    public final C03344_aMf<Map<Integer, C03349_aMk>> cRh = new C03344_aMf();
    private int cRi = -1;
    private final Map<Integer, List<C02474_WK>> cRj = new HashMap<Integer, List<C02474_WK>>();

    @Override
    protected void bED() {
        this.a("textures.", this.cQX, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQv));
        this.a("skins.", this.cQY, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQv));
        this.a("weights.", this.cMX, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQE));
        this.a("biomes.", this.cMN, C03355_aMq.a(C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.b(C03355_aMq.cQs)), cQW));
        this.cMO.w(new C03321_aMI(this));
        this.a("heights.", this.cMO, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQv));
        this.a("minHeight.", this.cMP, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQp));
        this.a("maxHeight.", this.cMQ, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQp));
        this.a("name.", this.cQZ, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQz));
        this.a("professions.", this.cRa, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQC));
        this.cRb.w(new C03322_aMJ(this));
        this.a("colors.", this.cRb, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.b(C03355_aMq.q(C02538_XV.values()))));
        this.a("collarColors.", this.cOo, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.b(C03355_aMq.q(C02538_XV.values()))));
        this.a("baby.", this.cRc, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQo));
        this.a("health.", this.cRd, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQw));
        this.a("moonPhase.", this.cRe, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQv));
        this.a("dayTime.", this.cRf, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQv));
        this.a("weather.", this.cRg, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.b(C03355_aMq.cQs)));
        this.a("sizes.", this.cRh, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQv));
    }

    C02474_WK a(int n, C03317_aME c03317_aME) {
        C03349_aMk c03349_aMk;
        Object object;
        C02538_XV c02538_XV;
        List<C02474_WK> list = this.je(n);
        if (list.isEmpty()) {
            return null;
        }
        Set set = (Set)this.a(this.cMN, n);
        if (set != null && !set.contains(c03317_aME.cQO)) {
            return null;
        }
        C03349_aMk c03349_aMk2 = (C03349_aMk)this.a(this.cMO, n);
        if (c03349_aMk2 != null && !c03349_aMk2.aa(c03317_aME.y)) {
            return null;
        }
        C03351_aMm c03351_aMm = (C03351_aMm)this.a(this.cQZ, n);
        if (c03351_aMm != null && !c03351_aMm.matches(c03317_aME.qw.WR())) {
            return null;
        }
        C03357_aMs c03357_aMs = (C03357_aMs)this.a(this.cRa, n);
        if (c03357_aMs != null && !c03357_aMs.ap(c03317_aME.qw)) {
            return null;
        }
        Set set2 = (Set)this.a(this.cRb, n);
        if (set2 != null && ((c02538_XV = C05125_db.minecraft.e(c03317_aME.qw)) == null && !set2.isEmpty() || c02538_XV != null && !set2.contains((Object)c02538_XV))) {
            return null;
        }
        c02538_XV = c03317_aME.qw instanceof C02373_UP ? (C02373_UP)c03317_aME.qw : null;
        Boolean bl = (Boolean)this.a(this.cRc, n);
        if (bl != null && c02538_XV != null && bl.booleanValue() != c02538_XV.YG()) {
            return null;
        }
        C03352_aMn c03352_aMn = (C03352_aMn)this.a(this.cRd, n);
        if (c03352_aMn != null && c02538_XV != null && !c03352_aMn.ai(c02538_XV.Xw(), c02538_XV.YF())) {
            return null;
        }
        C03349_aMk c03349_aMk3 = (C03349_aMk)this.a(this.cRe, n);
        if (c03349_aMk3 != null && !c03349_aMk3.aa(c03317_aME.qw.kA().eo())) {
            return null;
        }
        C03349_aMk c03349_aMk4 = (C03349_aMk)this.a(this.cRf, n);
        if (c03349_aMk4 != null && !c03349_aMk4.aa((int)(c03317_aME.qw.kA().and() % 24000L))) {
            return null;
        }
        Set set3 = (Set)this.a(this.cRg, n);
        if (set3 != null) {
            int n2 = c03317_aME.qw.kA().ank();
            Object object2 = n2 == 2 ? "thunder" : (object = n2 == 1 ? "rain" : "clear");
            if (!set3.contains(object)) {
                return null;
            }
        }
        if ((c03349_aMk = (C03349_aMk)this.a(this.cRh, n)) != null && c03317_aME.qw.WT() != 0 && !c03349_aMk.aa(c03317_aME.qw.WT())) {
            return null;
        }
        object = (C03359_aMu)this.a(this.cMX, n);
        c03317_aME.cQR = n;
        return c03317_aME.a(list, (C03359_aMu)object);
    }

    private <V> V a(C03344_aMf<Map<Integer, V>> c03344_aMf, int n) {
        Map<Integer, V> map = c03344_aMf.get();
        if (map == null) {
            return null;
        }
        return map.get(n);
    }

    private List<C02474_WK> je(int n) {
        List<C02474_WK> list = this.cRj.get(n);
        if (list == null) {
            list = new ArrayList<C02474_WK>();
            this.cRj.put(n, list);
            C03349_aMk c03349_aMk = (C03349_aMk)this.a(this.cQX, n);
            if (c03349_aMk == null) {
                c03349_aMk = (C03349_aMk)this.a(this.cQY, n);
            }
            if (c03349_aMk == null) {
                return list;
            }
            for (Pair<Integer, Integer> pair : c03349_aMk.ranges) {
                int n2 = pair.getA();
                int n3 = pair.getB();
                for (int i = n2; i <= n3; ++i) {
                    C02474_WK c02474_WK = C03341_aMc.ak("minecraft/optifine", this.bGs().bGq() + this.bGs().getFileName() + i + ".png");
                    if (C05125_db.jT.D(c02474_WK)) {
                        list.add(c02474_WK);
                        continue;
                    }
                    list.add(null);
                }
            }
        }
        return list;
    }

    public int bGy() {
        int n = this.cRi;
        if (n == -1) {
            for (C03344_aMf<?> c03344_aMf : this.bGr().values()) {
                Object obj = c03344_aMf.get();
                if (!(obj instanceof Map)) continue;
                Map map = (Map)obj;
                for (Object k : map.keySet()) {
                    if (!(k instanceof Integer)) continue;
                    n = Math.max(n, (Integer)k);
                }
            }
            this.cRi = n;
        }
        if (n == -1) {
            this.cRi = 0;
            n = 0;
        }
        return n;
    }

    static /* synthetic */ C03344_aMf a(C03319_aMG c03319_aMG) {
        return c03319_aMG.cMP;
    }

    static /* synthetic */ C03344_aMf b(C03319_aMG c03319_aMG) {
        return c03319_aMG.cMQ;
    }

    static /* synthetic */ C03344_aMf c(C03319_aMG c03319_aMG) {
        return c03319_aMG.cOo;
    }
}

