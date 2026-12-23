/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01597_Fi;
import net.badlion.a.C01598_Fj;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05612_ml;
import net.badlion.a.C05874_ri;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.hooks.C06397_e;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05611_mk
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05611_mk.class);
    protected final C06310_zu<?> EY;
    private C07040_co<Float> EZ;
    private C07040_co<Boolean> Fa;
    private C07049_cx<Boolean> Fb;
    private C07049_cx<Boolean> Fc;
    private final C01597_Fi Fd;
    private final C01331_Ah<?> Fe;
    private C01598_Fj<?> Ff;
    private final C01331_Ah<?> Fg;
    private boolean Fh = false;
    private boolean Fi = false;
    private boolean Fj = false;
    private boolean Fk = false;
    private long Fl;
    private final long startTime;
    private final boolean Fm;
    private final boolean Fn;
    private final boolean Fo;
    private boolean cancelled;
    protected final C05612_ml Fp;

    public C05611_mk(String string, boolean bl, C05612_ml c05612_ml) {
        this(string, bl, null, true, c05612_ml);
    }

    public C05611_mk(String string, boolean bl, Pair<String, C01343_At.N02094_a> pair, boolean bl2, C05612_ml c05612_ml) {
        Object object;
        this.aI(false);
        this.Fm = bl;
        this.Fn = bl2;
        this.Fo = pair != null;
        this.Fp = c05612_ml;
        C01325_Ab c01325_Ab = (C01325_Ab)new C01325_Ab().bT("loading-menu-container");
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.Fd = (C01597_Fi)((C01597_Fi)new C01597_Fi(false).bT("loading-menu-logo-icon")).aH(2);
        c06310_zuArray2[0] = this.Fd;
        this.Fe = (C01331_Ah)((C01331_Ah)new C01331_Ah("BADLION CLIENT").bT("loading-menu-logo-text")).aH(2);
        c06310_zuArray2[1] = this.Fe;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("loading-menu-logo-anchor")).d(c06310_zuArray2);
        if (bl) {
            this.Ff = (C01598_Fj)new C01598_Fj().bT("loading-menu-loading-bar");
            object = this.Ff;
        } else {
            object = new C06309_zt().bT("loading-menu-loading-bar");
        }
        c06310_zuArray[1] = object;
        this.Fg = (C01331_Ah)new C01331_Ah(string).bT("loading-menu-text");
        c06310_zuArray[2] = this.Fg;
        c06310_zuArray[3] = pair != null ? new C01312_AO("loading-menu", pair.getA()).f(pair.getB()) : null;
        this.EY = c01325_Ab.d(c06310_zuArray);
        this.p(this.EY);
        this.init();
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        int n3 = C05125_db.minecraft.UG();
        int n4 = C05125_db.minecraft.UH();
        if ((SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX) && C05125_db.getInstance().fr().is1_14AndUp() && C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getForceDisableRetina().isTrue() && (n != n3 || n2 != n4)) {
            n = n3;
            n2 = n4;
            C05125_db.minecraft.aQ(n, n2);
            C06397_e.MinecraftHandleDisplayResize(n, n2);
        }
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.startTime = System.nanoTime();
    }

    @Override
    public void render() {
        if (this.cancelled) {
            return;
        }
        if (!this.Fi && this.Fh && this.Fc != null) {
            this.Fc.update(true);
            this.Fi = true;
            LOGGER.info("[LOADING-SCREEN] Started loading screen!");
        }
        if (this.Fj) {
            long l = System.nanoTime();
            if (this.Fd.isDone()) {
                long l2 = l - this.Fl;
                float f2 = (float)l2 / 1.0E9f;
                float f3 = Math.max(0.0f, 1.0f - f2);
                this.Fd.setAlpha(f3);
                try {
                    C01813_Jm c01813_Jm = this.Fe.om() == null ? this.Fe.nv().om().Jm() : this.Fe.om().Jm();
                    c01813_Jm.p(c01813_Jm.getTextColor().dL(f3));
                    this.Fe.a(c01813_Jm);
                    this.Fe.nx();
                }
                catch (CloneNotSupportedException cloneNotSupportedException) {
                    LOGGER.error((Object)cloneNotSupportedException);
                }
                this.Fd.a(this.TW);
                this.Fe.a(this.TW);
                if (f3 == 0.0f) {
                    this.finish();
                }
            } else {
                super.render();
                this.Fl = l;
            }
            return;
        }
        super.render();
        if (this.EZ != null && this.Ff != null) {
            this.Ff.aG(this.EZ.get().floatValue());
        }
        if (this.Fa != null && this.Fa.get().booleanValue()) {
            if (this.Ff != null) {
                this.Ff.aG(1.0f);
            }
            if (this.Fb != null) {
                this.Fb.update(true);
            }
            if (!this.Fn) {
                this.finish();
                return;
            }
            this.rw();
        }
        this.Fh = true;
    }

    public void rw() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        C06397_e.MinecraftHandleDisplayResize(n, n2);
        this.Fd.aF(n);
        this.Fj = true;
        LOGGER.info("[LOADING-SCREEN] Started finishing sequence!");
    }

    public void finish() {
        long l = System.nanoTime();
        this.Fk = true;
        this.close();
        LOGGER.info("[LOADING-SCREEN] Loading screen took " + (int)((double)(l - this.startTime) / 1.0E9) + " seconds!");
    }

    @Override
    public void close(boolean bl) {
        if (this.Fk) {
            C05102_dE c05102_dE;
            super.close(bl);
            if (C05125_db.minecraft.kA() != null && (c05102_dE = C05125_db.getInstance().fu()).hX().isTrue()) {
                C05125_db.getInstance().fI().k(C05874_ri.class);
                c05102_dE.hX().setValue(false);
            }
        }
    }

    public void a(C07040_co<Float> c07040_co) {
        this.EZ = c07040_co;
    }

    public void b(C07040_co<Boolean> c07040_co) {
        this.Fa = c07040_co;
    }

    public void a(C07049_cx<Boolean> c07049_cx) {
        this.Fb = c07049_cx;
    }

    public void b(C07049_cx<Boolean> c07049_cx) {
        this.Fc = c07049_cx;
    }

    public void aP(String string) {
        this.Fg.ca(string);
    }

    public boolean rx() {
        return this.Fm;
    }

    public void ad(float f2) {
        this.Ff.aG(f2);
    }

    public boolean ry() {
        return this.Fo;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
        this.Fk = true;
        this.close();
    }

    public boolean rz() {
        return this.Fj;
    }

    public boolean rA() {
        return this.Fd.getAlpha() <= 0.8f;
    }

    @Override
    public boolean rB() {
        return false;
    }
}

