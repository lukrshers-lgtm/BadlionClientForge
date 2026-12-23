/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05261_gE;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05304_gv;
import net.badlion.a.C05305_gw;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C05523_lB;
import net.badlion.a.C05524_lC;
import net.badlion.a.C05656_nc;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06647_aY;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06802_dq;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05302_gt {
    private static final Logger LOGGER = LogManager.getLogger(C05302_gt.class);
    private final Map<C05097_d, Float> sm = new HashMap<C05097_d, Float>();
    public final List<C05261_gE> sn = new ArrayList<C05261_gE>();
    private final Set<C05299_gq> so = new HashSet<C05299_gq>();
    private final C05304_gv kE;
    public C05305_gw sp;
    private boolean sq = false;
    private double sr = 0.0;
    private double ss = 0.0;
    private boolean st = false;
    private double su;
    private int sv;
    private int sw;

    public C05302_gt(C05304_gv c05304_gv) {
        this.kE = c05304_gv;
    }

    public void r(int n, int n2) {
        boolean bl = C05125_db.minecraft.cG(0);
        if (this.st && bl) {
            this.s(n, n2);
        } else if (!this.st && bl) {
            C05524_lC c05524_lC;
            if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isTrue() && (c05524_lC = (C05524_lC)((Object)C05125_db.getInstance().fI().r(C05523_lB.qS()))) != null && c05524_lC.qR() != null && c05524_lC.qR().H(n, n2)) {
                return;
            }
            this.st = true;
            this.u(n, n2);
        } else if (this.st && !bl) {
            this.st = false;
            this.t(n, n2);
        }
    }

    private void s(int n, int n2) {
        if (this.sn.size() > 0) {
            double d2 = (double)n - this.su;
            for (C05261_gE c05261_gE : this.sn) {
                double d3 = c05261_gE.ng() - d2;
                switch (this.sp) {
                    case TOP_RIGHT: 
                    case BOTTOM_RIGHT: {
                        d3 = c05261_gE.ng() + d2;
                    }
                }
                int n3 = C05125_db.minecraft.UI();
                if (d3 > (double)n3) {
                    d3 = n3;
                } else if (d3 < 25.0) {
                    d3 = 25.0;
                }
                double d4 = c05261_gE.nh() / c05261_gE.ng();
                double d5 = d3 * d4;
                int n4 = C05125_db.minecraft.UJ();
                if (d5 > (double)n4) {
                    d5 = n4;
                    d3 = d5 / d4;
                }
                int n5 = (int)Math.round(d3);
                int n6 = (int)Math.round(d5);
                if (c05261_gE.ng() == (double)n5 && c05261_gE.nh() == (double)n6 || n5 < 1 || n6 < 1) continue;
                double d6 = (double)n5 - c05261_gE.ng();
                double d7 = (double)n6 - c05261_gE.nh();
                double d8 = c05261_gE.ne();
                double d9 = c05261_gE.nf();
                switch (this.sp) {
                    case TOP_LEFT: {
                        d8 = c05261_gE.ne() - d6;
                        d9 = c05261_gE.nf() - d7;
                        break;
                    }
                    case BOTTOM_LEFT: {
                        d8 = c05261_gE.ne() - d6;
                        break;
                    }
                    case TOP_RIGHT: {
                        d9 = c05261_gE.nf() - d7;
                    }
                }
                if (c05261_gE.mz() instanceof C05097_d) {
                    C05097_d c05097_d2 = (C05097_d)c05261_gE.mz();
                    float f2 = this.sm.computeIfAbsent(c05097_d2, c05097_d -> Float.valueOf(c05097_d.getWidth() / c05097_d.getScale())).floatValue();
                    c05097_d2.setScale((float)n5 / f2);
                } else {
                    c05261_gE.mz().setSize(n5, n6);
                }
                this.a(c05261_gE.mz(), d8, d9);
            }
        } else if (this.mL()) {
            this.kE.y(n, n2);
        }
    }

    public void t(int n, int n2) {
        if (this.sn.size() > 0) {
            this.sn.clear();
        }
        this.sm.clear();
        if (this.sq) {
            LOGGER.info("Mouse drag selection box finished!");
            this.sq = false;
            double d2 = this.sr;
            double d3 = this.ss;
            double d4 = Math.min(d2, (double)n);
            double d5 = Math.max(d2, (double)n);
            double d6 = Math.max(d3, (double)n2);
            double d7 = Math.min(d3, (double)n2);
            for (C05203_f c05203_f : C05125_db.getInstance().getModProfileManager().aoo().cr()) {
                double d8 = c05203_f.getX();
                double d9 = c05203_f.getY();
                double d10 = c05203_f.getWidth();
                double d11 = c05203_f.getHeight();
                if (!(d8 > d4 && d8 < d5) && (!(d8 + d10 > d4) || !(d8 + d10 < d5)) || !(d9 > d7 && d9 < d6) && (!(d9 + d11 > d7) || !(d9 + d11 < d6))) continue;
                this.d(c05203_f);
            }
        }
    }

    private void u(int n, int n2) {
        double d2;
        double d3;
        double d4;
        double d5;
        int n3;
        boolean bl = false;
        this.sr = n;
        this.ss = n2;
        int n4 = this.mJ();
        if (this.v(n, n2) || this.x(n, n2) || this.w(n, n2)) {
            this.mM();
            return;
        }
        for (n3 = n4; n3 >= 0; --n3) {
            for (C05203_f object : C05125_db.getInstance().getModProfileManager().aoo().cr()) {
                boolean bl2;
                int n5;
                d5 = object.getX();
                d4 = object.getY();
                d3 = object.getWidth();
                d2 = object.getHeight();
                if ((double)n >= d5 && (double)n <= d5 + d3 && (double)n2 >= d4 && (double)n2 <= d4 + d2) {
                    this.su = -((double)n - d5);
                    if (C05125_db.minecraft.isKeyDown(C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LCONTROL)) || this.e(object)) {
                        for (C05299_gq c05299_gq : this.so) {
                            c05299_gq.q(n, n2);
                        }
                    } else {
                        this.mM();
                    }
                    this.a(new C05299_gq(object, -((double)n - d5), -((double)n2 - d4)));
                    this.sv = C07027_cb.kY();
                    this.sw = C07027_cb.kZ();
                    bl = true;
                }
                boolean bl3 = (double)n2 >= d4 + d2 - (double)(n5 = 8) && (double)n2 <= d4 + d2 + (double)n5;
                boolean bl4 = bl2 = (double)n2 >= d4 - (double)n5 && (double)n2 <= d4 + (double)n5;
                if ((double)n >= d5 - (double)n5 && (double)n <= d5 + (double)n5) {
                    if (bl2) {
                        this.a(object, C05305_gw.TOP_LEFT, n, n2);
                        bl = true;
                    }
                    if (bl3) {
                        this.a(object, C05305_gw.BOTTOM_LEFT, n, n2);
                        bl = true;
                    }
                }
                if (!((double)n >= d5 + d3 - (double)n5) || !((double)n <= d5 + d3 + (double)n5)) continue;
                if (bl2) {
                    this.a(object, C05305_gw.TOP_RIGHT, n, n2);
                    bl = true;
                }
                if (bl3) {
                    this.a(object, C05305_gw.BOTTOM_RIGHT, n, n2);
                    bl = true;
                }
                if (this.sn.size() <= 0) continue;
                return;
            }
        }
        if (this.mL() && !bl) {
            n3 = 1;
            for (C05299_gq c05299_gq : this.so) {
                d5 = c05299_gq.mz().getX();
                d4 = c05299_gq.mz().getY();
                d3 = c05299_gq.mz().getWidth();
                d2 = c05299_gq.mz().getHeight();
                if (!((double)n >= d5) || !((double)n <= d5 + d3) || !((double)n2 >= d4) || !((double)n2 <= d4 + d2)) continue;
                n3 = 0;
            }
            if (n3 != 0) {
                LOGGER.info("Clear selected mods! " + this.so.size());
                this.mM();
            }
        }
        if (!bl) {
            this.sq = true;
        }
    }

    public boolean v(int n, int n2) {
        if (!C05125_db.eX()) {
            return false;
        }
        for (C05203_f c05203_f : C05125_db.getInstance().getWrapper().getModProfileManager().aoo().cr()) {
            Object object;
            int n3 = this.kE.mZ();
            int n4 = this.kE.mY();
            float f2 = this.kE.j(c05203_f.getY(), c05203_f.getHeight());
            int n5 = (int)c05203_f.getX() + n3;
            int n6 = (int)c05203_f.getWidth();
            if (C06956_ap.b(n, n2, (double)n5, f2, (double)n4, n4)) {
                C02615_Yt c02615_Yt = (C02615_Yt)C05125_db.getInstance().getWrapper().getActiveModProfile().getModFromBox(c05203_f);
                Optional<C04055_aiR> optional = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().f(c05203_f);
                if (c02615_Yt != null || optional.isPresent()) {
                    C02615_Yt c02615_Yt2;
                    String string = optional.map(C04055_aiR::aDQ).orElse(null);
                    C02615_Yt c02615_Yt3 = c02615_Yt2 = c02615_Yt == null ? null : c02615_Yt.getParentMod();
                    if (c02615_Yt2 != null) {
                        if (c02615_Yt2 instanceof C04083_ait && c02615_Yt instanceof C04084_aiu) {
                            string = ((C04084_aiu)c02615_Yt).aDQ();
                        }
                        c02615_Yt = c02615_Yt2;
                    }
                    if (optional.isPresent()) {
                        c02615_Yt = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
                    }
                    C05125_db.getInstance().fI().o(C05523_lB.qS());
                    C05656_nc c05656_nc = (C05656_nc)C05125_db.getInstance().fI().k(C05656_nc.rb());
                    if (c05656_nc != null) {
                        c05656_nc.aY(true);
                        if (string != null) {
                            if (c02615_Yt2 != null) {
                                c02615_Yt2.setCurrentCategoryShown("");
                            }
                            c05656_nc.e(c02615_Yt, string);
                        } else {
                            c05656_nc.d(c02615_Yt);
                        }
                    }
                }
                return true;
            }
            if (!C06956_ap.b(n, n2, (double)(n5 += n6 - n4 - n3), f2, (double)n4, n4)) continue;
            Object object2 = (C02615_Yt)C05125_db.getInstance().getWrapper().getActiveModProfile().getModFromBox(c05203_f);
            Optional<C04055_aiR> optional = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().f(c05203_f);
            if (object2 != null) {
                object = ((C02615_Yt)object2).getParentMod();
                if (object != null && !(object instanceof C04083_ait) && !(object instanceof C06637_aO)) {
                    object2 = object;
                }
                ((C02615_Yt)object2).setDisabled();
            } else {
                optional.ifPresent(C04055_aiR::disable);
            }
            object = C05125_db.getInstance().fI().r(C05656_nc.rb());
            if (object != null) {
                ((C05656_nc)object).sf();
            }
            return true;
        }
        return false;
    }

    private boolean w(int n, int n2) {
        for (C05203_f c05203_f : C05125_db.getInstance().getModProfileManager().aoo().cr()) {
            C05309_h c05309_h;
            if (!(c05203_f instanceof C05309_h) || !(c05309_h = (C05309_h)c05203_f).isEditable()) continue;
            int n3 = (int)c05309_h.getX();
            int n4 = (int)c05309_h.getY();
            int n5 = (int)c05309_h.getWidth();
            int n6 = (int)c05309_h.getHeight();
            int n7 = n3 + n5 - 13;
            int n8 = n4 - 13;
            int n9 = 26;
            int n10 = 26;
            if (C06956_ap.l(n, n2, n7, n8, n9, n10)) {
                C05307_gy.b(c05309_h);
                return true;
            }
            if (c05309_h.getBoxes().size() <= 2) continue;
            for (C05362_i c05362_i : c05309_h.getBoxes()) {
                int n11;
                int n12;
                int n13;
                int n14;
                int n15 = (int)c05362_i.getX();
                int n16 = (int)c05362_i.getY();
                int n17 = (int)c05362_i.getWidth();
                int n18 = n15 + n17 / 2 - 10;
                if (!C06956_ap.l(n, n2, n18, n14 = n16 + (n13 = (int)c05362_i.getHeight()) / 2 - 10, n12 = 20, n11 = 20)) continue;
                C05307_gy.a(c05362_i);
                return true;
            }
        }
        return false;
    }

    private boolean x(int n, int n2) {
        Set<C05299_gq> set = this.mO();
        if (set.size() >= 2) {
            int n3 = Integer.MAX_VALUE;
            int n4 = Integer.MIN_VALUE;
            int n5 = Integer.MAX_VALUE;
            int n6 = Integer.MIN_VALUE;
            ArrayList<C05203_f> arrayList = new ArrayList<C05203_f>();
            for (C05299_gq c05299_gq : set) {
                C05203_f c05203_f = c05299_gq.mz();
                n3 = (int)Math.min((float)n3, c05203_f.getX());
                n4 = (int)Math.max((float)n4, c05203_f.getX() + c05203_f.getWidth());
                n5 = (int)Math.min((float)n5, c05203_f.getY());
                n6 = (int)Math.max((float)n6, c05203_f.getY() + c05203_f.getHeight());
                arrayList.add(c05203_f);
            }
            int n7 = n3 + (n4 - n3) / 2 - 13;
            int n8 = n5 + (n6 - n5) / 2 - 13;
            int n9 = 26;
            int n10 = 26;
            if (C06956_ap.l(n, n2, n7, n8, n9, n10)) {
                C05307_gy.g(arrayList);
                return true;
            }
        }
        return false;
    }

    public int mJ() {
        int n = 0;
        for (C02613_Yr c02613_Yr : C05125_db.getInstance().getActiveModProfile().getAllMods()) {
            if (c02613_Yr.getZIndex() <= n) continue;
            n = c02613_Yr.getZIndex();
        }
        return n;
    }

    public void a(C05203_f c05203_f, C05305_gw c05305_gw, int n, int n2) {
        if (!this.e(c05203_f)) {
            this.mM();
            this.d(c05203_f);
        }
        this.sp = c05305_gw;
        for (C05299_gq c05299_gq : this.so) {
            this.sn.add(new C05261_gE(c05299_gq.mz()));
        }
        this.su = n;
    }

    public List<C05261_gE> mK() {
        return this.sn;
    }

    public void a(C05299_gq c05299_gq) {
        this.so.add(c05299_gq);
        if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse()) {
            return;
        }
        C05524_lC c05524_lC = (C05524_lC)((Object)C05125_db.getInstance().fI().r(C05523_lB.qS()));
        if (c05524_lC != null && c05524_lC.qR() != null) {
            c05524_lC.af(false);
            boolean bl = false;
            C06647_aY c06647_aY = null;
            C06802_dq c06802_dq = null;
            block0: for (C05299_gq c05299_gq2 : this.mN()) {
                for (C02613_Yr c02613_Yr : C05125_db.getInstance().getActiveModProfile().getAllMods()) {
                    if (c02613_Yr == null || !c02613_Yr.isEnabled() || !(c02613_Yr instanceof C06681_bF)) continue;
                    C06681_bF c06681_bF = (C06681_bF)c02613_Yr;
                    if (c05299_gq2.mz() != c06681_bF.mz()) continue;
                    if (c06681_bF.bft() == null && c06681_bF.bfu() == null) {
                        c05524_lC.qR().b((C06647_aY)null, (C06802_dq)null);
                        return;
                    }
                    if (!bl) {
                        c06647_aY = c06681_bF.bft();
                        c06802_dq = c06681_bF.bfu();
                        bl = true;
                        continue block0;
                    }
                    if (c06681_bF.bft() == c06647_aY && c06681_bF.bfu() == c06802_dq) continue block0;
                    c05524_lC.qR().b((C06647_aY)null, (C06802_dq)null);
                    return;
                }
            }
            c05524_lC.qR().b(c06647_aY, c06802_dq);
        }
    }

    public void d(C05203_f c05203_f) {
        this.a(new C05299_gq(c05203_f, 0.0, 0.0));
    }

    public boolean mL() {
        return !this.so.isEmpty();
    }

    public void mM() {
        this.so.clear();
        if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse()) {
            return;
        }
        C05524_lC c05524_lC = (C05524_lC)((Object)C05125_db.getInstance().fI().r(C05523_lB.qS()));
        if (c05524_lC != null && c05524_lC.qR() != null) {
            c05524_lC.qR().b((C06647_aY)null, (C06802_dq)null);
            c05524_lC.af(true);
        }
    }

    protected boolean e(C05203_f c05203_f) {
        for (C05299_gq c05299_gq : this.so) {
            if (!c05299_gq.mz().equals(c05203_f)) continue;
            return true;
        }
        return false;
    }

    public Set<C05299_gq> mN() {
        return this.so;
    }

    public Set<C05299_gq> mO() {
        HashSet<C05299_gq> hashSet = new HashSet<C05299_gq>();
        for (C05299_gq c05299_gq : this.so) {
            C06681_bF c06681_bF;
            C05203_f c05203_f = c05299_gq.mz();
            if (c05203_f instanceof C05309_h) {
                if (!((C05309_h)c05203_f).isEditable()) continue;
                hashSet.add(c05299_gq);
                continue;
            }
            C02613_Yr c02613_Yr = C05125_db.getInstance().getActiveModProfile().getModFromBox(c05203_f);
            if (!(c02613_Yr instanceof C06681_bF) || !(c06681_bF = (C06681_bF)c02613_Yr).apJ()) continue;
            hashSet.add(c05299_gq);
        }
        return hashSet;
    }

    public boolean mP() {
        return this.sq;
    }

    public double mQ() {
        return this.sr;
    }

    public double mR() {
        return this.ss;
    }

    protected boolean mS() {
        return C07027_cb.kY() != this.sv || C07027_cb.kZ() != this.sw;
    }

    public boolean mT() {
        return this.st;
    }

    public void a(C05203_f c05203_f, double d2, double d3) {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        if (c05203_f instanceof C05362_i) {
            C05362_i c05362_i = (C05362_i)c05203_f;
            c05203_f = c05362_i.getParent();
            d2 = (double)c05203_f.getX() + d2 - (double)c05362_i.getX();
            d3 = (double)c05203_f.getY() + d3 - (double)c05362_i.getY();
        }
        if (d2 + (double)c05203_f.getWidth() > (double)n) {
            d2 -= d2 + (double)c05203_f.getWidth() - (double)n;
        } else if (d2 < 0.0) {
            d2 = 0.0;
        }
        if (d3 + (double)c05203_f.getHeight() > (double)n2) {
            d3 -= d3 + (double)c05203_f.getHeight() - (double)n2;
        } else if (d3 < 0.0) {
            d3 = 0.0;
        }
        double d4 = d2 + (double)c05203_f.getWidth() / 2.0;
        double d5 = d3 + (double)c05203_f.getHeight() / 2.0;
        C05521_l c05521_l = C05521_l.fromDisplay(d4, d5);
        float f2 = c05521_l.getRelativeX(d2, c05203_f.getWidth());
        float f3 = c05521_l.getRelativeY(d3, c05203_f.getHeight());
        try {
            c05203_f.setPosition(c05521_l, f2, f3);
        }
        catch (RuntimeException runtimeException) {
            LOGGER.debug("swidth: " + n);
            LOGGER.debug("sheight: " + n2);
            LOGGER.debug("center x: " + d4);
            LOGGER.debug("center y: " + d5);
            LOGGER.debug("x: " + d2);
            LOGGER.debug("y: " + d3);
            LOGGER.debug("width: " + c05203_f.getWidth());
            LOGGER.debug("height: " + c05203_f.getHeight());
            LOGGER.debug("quadrant: " + c05521_l.name());
            LOGGER.debug("xpercent: " + f2);
            LOGGER.debug("ypercent: " + f3);
            throw runtimeException;
        }
    }
}

