/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03964_agg;
import net.badlion.a.C03979_agv;
import net.badlion.a.C03981_agx;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03991_ahG;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C04016_ahf;
import net.badlion.a.C04021_ahk;
import net.badlion.a.C04023_ahm;
import net.badlion.a.C04024_ahn;
import net.badlion.a.C04030_aht;
import net.badlion.a.C04036_ahz;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class C03935_agD
extends C04030_aht {
    public C03990_ahF aAo() {
        return this.getPaths().get(0);
    }

    public C03990_ahF aAp() {
        return this.getPaths().get(1);
    }

    public C03989_ahE a(C03990_ahF c03990_ahF, int n) {
        int n2 = 0;
        for (C03989_ahE c03989_ahE : c03990_ahF.aAY()) {
            if (n2 == n) {
                return c03989_ahE;
            }
            ++n2;
        }
        return null;
    }

    public C03992_ahH a(C03990_ahF c03990_ahF, C03989_ahE c03989_ahE) {
        for (C03992_ahH c03992_ahH : c03990_ahF.aAZ()) {
            if (c03992_ahH.aBc() != c03989_ahE) continue;
            return c03992_ahH;
        }
        return null;
    }

    public int a(C03990_ahF c03990_ahF, long l) {
        int n = 0;
        for (C03989_ahE c03989_ahE : c03990_ahF.aAY()) {
            if (c03989_ahE.getTime() == l) {
                return n;
            }
            ++n;
        }
        return -1;
    }

    public C03989_ahE b(C03990_ahF c03990_ahF, long l) {
        C03991_ahG c03991_ahG = null;
        for (C03989_ahE c03989_ahE : c03990_ahF.aAY()) {
            if (c03991_ahG != null && l < c03989_ahE.getTime() && l >= c03991_ahG.getTime()) {
                return c03991_ahG;
            }
            c03991_ahG = c03989_ahE;
        }
        if (c03991_ahG != null && l >= c03991_ahG.getTime()) {
            return c03991_ahG;
        }
        return null;
    }

    public long aAq() {
        long l = Long.MAX_VALUE;
        for (C03990_ahF c03990_ahF : this.getPaths()) {
            for (C03989_ahE c03989_ahE : c03990_ahF.aAY()) {
                l = Math.min(l, c03989_ahE.getTime());
            }
        }
        return l;
    }

    public long getEndTime() {
        long l = Long.MIN_VALUE;
        for (C03990_ahF c03990_ahF : this.getPaths()) {
            for (C03989_ahE c03989_ahE : c03990_ahF.aAY()) {
                l = Math.max(l, c03989_ahE.getTime());
            }
        }
        return l;
    }

    public boolean a(C03989_ahE c03989_ahE) {
        return c03989_ahE.aAW().contains(C03936_agE.bdZ);
    }

    public boolean a(C03992_ahH c03992_ahH) {
        return c03992_ahH.aBe().aBo().contains(C03936_agE.bdZ);
    }

    public void c(C03990_ahF c03990_ahF, long l) {
        this.a(c03990_ahF, l, false);
    }

    public void a(C03990_ahF c03990_ahF, long l, boolean bl) {
        if (c03990_ahF.B(l) != null) {
            return;
        }
        C04016_ahf c04016_ahf = C04016_ahf.d(c03990_ahF, l);
        c04016_ahf.a(this);
        if (c03990_ahF.aAZ().size() == 1) {
            C04036_ahz c04036_ahz = c03990_ahF == this.aAo() ? C03964_agg.bdA.aAu() : (bl ? C03964_agg.bdA.aAt() : C03964_agg.bdA.aAs());
            this.a(c03990_ahF.aAZ().iterator().next(), c04036_ahz);
        }
    }

    public void a(long l, C03981_agx c03981_agx, int n, int n2) {
        C03990_ahF c03990_ahF = this.aAp();
        this.a(c03990_ahF, l, n != -1);
        C04024_ahn.N05144_a n05144_a = C04024_ahn.d(c03990_ahF, c03990_ahF.B(l));
        n05144_a.a(C03936_agE.bdW, new Vector3d((Vector3dc)c03981_agx.bdJ));
        n05144_a.a(C03936_agE.bdX, new C03979_agv((Vector3fc)c03981_agx.bdK));
        n05144_a.a(C03936_agE.bea, n2);
        if (n != -1) {
            n05144_a.a(C03936_agE.bdZ, n);
        }
        n05144_a.aAV().a(this);
        this.a(c03990_ahF);
        c03990_ahF.aBb();
        c03990_ahF.update();
    }

    public void c(long l, int n) {
        C03990_ahF c03990_ahF = this.aAo();
        this.c(c03990_ahF, l);
        C04024_ahn.N05144_a n05144_a = C04024_ahn.d(c03990_ahF, c03990_ahF.B(l));
        n05144_a.a(C03936_agE.bdY, n);
        n05144_a.aAV().a(this);
        c03990_ahF.aBb();
        c03990_ahF.update();
    }

    public void a(C03990_ahF c03990_ahF) {
        if (c03990_ahF != this.aAp()) {
            return;
        }
        C03992_ahH c03992_ahH = null;
        ArrayList<C04036_ahz> arrayList = new ArrayList<C04036_ahz>();
        for (C03992_ahH c03992_ahH2 : c03990_ahF.aAZ()) {
            boolean bl = this.a(c03992_ahH2.aBc());
            boolean bl2 = this.a(c03992_ahH2.aBd());
            if (c03992_ahH != null) {
                if (bl && bl2 && !this.a(c03992_ahH.aBc())) {
                    c03992_ahH2.b(C03964_agg.bdA.aAt());
                } else if (bl && !bl2) {
                    C03992_ahH c03992_ahH3 = this.a(c03990_ahF, c03992_ahH2.aBd());
                    if (c03992_ahH3 != null && this.a(c03992_ahH3)) {
                        c03992_ahH2.b(c03992_ahH3.aBe().aBr());
                    } else if (this.a(c03992_ahH2)) {
                        c03992_ahH2.b(C03964_agg.bdA.aAs());
                    } else {
                        c03992_ahH2.b(c03992_ahH2.aBe().aBr());
                    }
                } else if (c03992_ahH2.aBe() != c03992_ahH.aBe()) {
                    if (c03992_ahH2.aBe().equals(c03992_ahH.aBe())) {
                        c03992_ahH2.b(c03992_ahH.aBe());
                    } else {
                        for (C04036_ahz c04036_ahz : arrayList) {
                            if (c04036_ahz != c03992_ahH2.aBe()) continue;
                            c03992_ahH2.b(c03992_ahH2.aBe().aBr());
                            break;
                        }
                    }
                }
            } else if (bl && bl2) {
                c03992_ahH2.b(C03964_agg.bdA.aAt());
            }
            if (c03992_ahH != null && c03992_ahH2.aBe() == c03992_ahH.aBe() && (this.b(c03992_ahH2) || this.b(c03992_ahH))) {
                c03992_ahH2.b(c03992_ahH2.aBe().aBr());
            }
            boolean bl3 = false;
            for (C04036_ahz c04036_ahz : arrayList) {
                if (c04036_ahz != c03992_ahH2.aBe()) continue;
                bl3 = true;
            }
            if (!bl3) {
                arrayList.add(c03992_ahH2.aBe());
            }
            c03992_ahH = c03992_ahH2;
        }
    }

    public void a(C03992_ahH c03992_ahH, C04036_ahz c04036_ahz) {
        C04023_ahm c04023_ahm = C04023_ahm.b(c03992_ahH, c04036_ahz);
        c04023_ahm.a(this);
    }

    public C03989_ahE a(C03990_ahF c03990_ahF, C03989_ahE c03989_ahE, long l) {
        C03992_ahH c03992_ahH;
        if (c03990_ahF.B(l) != null) {
            return null;
        }
        C04036_ahz c04036_ahz = null;
        for (C03992_ahH object2 : c03990_ahF.aAZ()) {
            if (object2.aBc() != c03989_ahE) continue;
            c04036_ahz = object2.aBe();
            break;
        }
        this.b(c03990_ahF, c03989_ahE);
        this.c(c03990_ahF, l);
        C03989_ahE c03989_ahE2 = c03990_ahF.B(l);
        for (C03997_ahM c03997_ahM : c03989_ahE.aAW()) {
            c03989_ahE2.b(c03997_ahM, c03989_ahE.d(c03997_ahM).get());
        }
        if (c04036_ahz != null && (c03992_ahH = this.a(c03990_ahF, c03989_ahE)) != null) {
            this.a(c03992_ahH, c04036_ahz);
        }
        this.a(c03990_ahF);
        c03990_ahF.aBa();
        return c03989_ahE2;
    }

    public void b(C03990_ahF c03990_ahF, C03989_ahE c03989_ahE) {
        C04021_ahk c04021_ahk = C04021_ahk.c(c03990_ahF, c03989_ahE);
        if (c04021_ahk.getIndex() == -1) {
            return;
        }
        c04021_ahk.a(this);
        this.a(c03990_ahF);
        c03990_ahF.aBb();
        c03990_ahF.update();
    }

    public N05044_a aAr() {
        long l = 0L;
        if (this.aAo().aAZ().isEmpty()) {
            return N05044_a.NO_TIMEFRAMES;
        }
        for (C03989_ahE c03989_ahE : this.aAo().aAY()) {
            long l2 = c03989_ahE.d(C03936_agE.bdY).get().intValue();
            if (l2 < l) {
                return N05044_a.ILLEGAL_BACKWARD;
            }
            l = l2;
        }
        if (this.aAp().aAZ().isEmpty()) {
            return N05044_a.NO_CAMERA;
        }
        return N05044_a.OK;
    }

    private boolean b(C03992_ahH c03992_ahH) {
        int n;
        C03989_ahE c03989_ahE = c03992_ahH.aBc();
        C03989_ahE c03989_ahE2 = c03992_ahH.aBd();
        int n2 = c03989_ahE.d(C03936_agE.bea).orElse(0);
        return n2 != (n = c03989_ahE2.d(C03936_agE.bea).orElse(0).intValue());
    }

    public static enum N05044_a {
        OK,
        ILLEGAL_BACKWARD,
        NO_CAMERA,
        NO_TIMEFRAMES,
        NO_FRAMEBUFFER;

    }
}

