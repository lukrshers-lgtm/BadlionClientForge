/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.mods.render.C06738_cJ;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04470_aqI
extends C04054_aiQ {
    private static final long bPE = 3750L;
    private static final long bPF = 1850L;
    private final ArrayList<N05668_a> bPG = new ArrayList();
    private int bPH = -1;
    private int bPI = -1;
    private int bBv = -1;
    private int bPJ = -1;

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        int n = this.gD((int)c02374_UQ.lO());
        int n2 = this.gD((int)c02374_UQ.lQ());
        if (n2 != this.bPJ || n != this.bBv) {
            this.bPJ = n2;
            this.bBv = n;
            this.bPG.clear();
            this.bPH = -1;
            this.bPI = -1;
            for (C02367_UJ object : C05125_db.minecraft.kA().getEntities()) {
                if (this.bPH != -1 || !(object instanceof C02373_UP)) continue;
                C02373_UP c02373_UP = (C02373_UP)object;
                if (!object.WP() || !this.d(c02373_UP)) continue;
                this.c(c02373_UP);
            }
        }
        for (N05668_a n05668_a : this.bPG) {
            n05668_a.tick();
        }
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.enableBloodCampAssist.isFalse()) {
            return;
        }
        float f2 = C05125_db.minecraft.US().akf();
        for (N05668_a n05668_a : this.bPG) {
            n05668_a.cM(f2);
        }
    }

    @C04045_aiH
    private void b(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        this.bPG.clear();
        this.bPH = -1;
        this.bPI = -1;
    }

    private void c(C02373_UP c02373_UP) {
        if (this.bPH != -1) {
            if (!c02373_UP.cI(4).kC().aae()) {
                return;
            }
            int n = this.gD((int)c02373_UP.lO());
            int n2 = this.gD((int)c02373_UP.lQ());
            if (n != this.bPH || n2 != this.bPI) {
                return;
            }
        } else {
            String string = C04569_asB.aj(c02373_UP.cI(4));
            if (string != null && string.equals(C05125_db.minecraft.UQ().getName())) {
                this.bPH = this.gD((int)c02373_UP.lO());
                this.bPI = this.gD((int)c02373_UP.lQ());
                this.bPG.clear();
                for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
                    if (!(c02367_UJ instanceof C02373_UP)) continue;
                    C02373_UP c02373_UP2 = (C02373_UP)c02367_UJ;
                    if (!c02367_UJ.WP() || !this.d(c02373_UP2)) continue;
                    this.c(c02373_UP2);
                }
            }
            return;
        }
        for (N05668_a n05668_a : this.bPG) {
            if (!n05668_a.equals(c02373_UP)) continue;
            return;
        }
        this.bPG.add(new N05668_a(c02373_UP));
    }

    private boolean d(C02373_UP c02373_UP) {
        return !c02373_UP.WQ() && c02373_UP.cI(4) != null && !c02373_UP.cI(4).isEmpty() && c02373_UP.lP() > 71.0 && C02524_XH.F(c02373_UP.lO(), c02373_UP.Xy(), 0.001) && C02524_XH.F(c02373_UP.lP(), c02373_UP.Xz(), 0.001) && C02524_XH.F(c02373_UP.lQ(), c02373_UP.XA(), 0.001);
    }

    private int gD(int n) {
        return (int)Math.floor((n + 8) / 32) * 32 - 8;
    }

    private static class N05668_a {
        private final C02367_UJ qw;
        private final Vector3d bPK;
        private Vector3d bPL;
        private Vector3d bPM;
        private boolean bPN = false;
        private long bPO = -1L;
        private long bPP = 0L;
        private long bPQ = 0L;

        public N05668_a(C02367_UJ c02367_UJ) {
            this.qw = c02367_UJ;
            this.bPK = this.aXf();
            this.bPL = this.aXf();
            this.bPM = this.aXf();
        }

        public void tick() {
            int n;
            long l;
            if (this.qw.isDead()) {
                return;
            }
            Vector3d vector3d = this.aXf();
            if (this.bPO == -1L && this.bPK.distanceSquared((Vector3dc)vector3d) > 0.2) {
                this.bPO = System.currentTimeMillis();
            }
            if (this.bPO == -1L) {
                return;
            }
            long l2 = System.currentTimeMillis() - this.bPO;
            Vector3d vector3d2 = vector3d.sub((Vector3dc)this.bPK, new Vector3d()).div((double)l2);
            long l3 = 3750L;
            double d2 = vector3d2.lengthSquared();
            if (d2 > 3.0E-5) {
                l3 = 1850L;
            }
            this.bPM = this.bPL;
            this.bPL = this.bPK.add((Vector3dc)vector3d2.mul((double)l3), new Vector3d());
            if (this.bPM == null) {
                this.bPM = this.bPL;
            }
            if ((l = l3 - l2) < (long)(n = C06738_cJ.bgp() + 50)) {
                this.bPN = true;
                this.bPP = 0L;
            } else {
                this.bPP = l - (long)n;
            }
        }

        private Vector3d aXf() {
            return new Vector3d(this.qw.lO(), this.qw.lP() + 1.2, this.qw.lQ());
        }

        public void cM(float f2) {
            if (this.bPO == -1L) {
                return;
            }
            if (this.qw.isDead()) {
                if (this.bPQ == 0L) {
                    this.bPQ = System.currentTimeMillis();
                }
                if (System.currentTimeMillis() - this.bPQ > 500L) {
                    return;
                }
            }
            Vector3d vector3d = this.dk(f2);
            Vector3d vector3d2 = this.aXf();
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            String string = String.format("%.2f", (double)this.bPP / 1000.0);
            C07034_ci.a(vector3d.get(0), vector3d.get(1) + 1.2, vector3d.get(2), string, false, true, true, false, f2);
            if (c04083_ait.bloodCampAssistShowLine.isTrue()) {
                C07034_ci.a((Vector3dc)vector3d2, (Vector3dc)vector3d, new C02797_aCO(-65536), 1.0f, true, f2);
            }
            if (this.bPN) {
                C07034_ci.a(vector3d.get(0) - 0.5, vector3d.get(1), vector3d.get(2) - 0.5, 1.0, 1.0, 1.0, new C02797_aCO(-16776961), false, true, f2);
                return;
            }
            C07034_ci.a(vector3d.get(0) - 0.5, vector3d.get(1), vector3d.get(2) - 0.5, 1.0, 1.0, 1.0, new C02797_aCO(-65536), false, true, f2);
            if (c04083_ait.bloodCampAssistShowPingBox.isTrue()) {
                int n = C06738_cJ.bgp() + 50;
                if (n == -1) {
                    return;
                }
                Vector3d vector3d3 = this.aXg();
                C07034_ci.a(vector3d3.get(0) - 0.5, vector3d3.get(1), vector3d3.get(2) - 0.5, 1.0, 1.0, 1.0, new C02797_aCO(-16711936), false, true, f2);
            }
        }

        public Vector3d dk(float f2) {
            return new Vector3d((Vector3dc)this.bPL).mul((double)f2).add((Vector3dc)new Vector3d((Vector3dc)this.bPM).mul((double)(1.0f - f2)));
        }

        public Vector3d aXg() {
            int n = C06738_cJ.bgp() + 50;
            long l = System.currentTimeMillis() - this.bPO;
            Vector3d vector3d = this.aXf().sub((Vector3dc)this.bPK, new Vector3d()).div((double)l);
            return this.bPK.add((Vector3dc)vector3d.mul((double)(l + (long)n)), new Vector3d());
        }

        public boolean equals(Object object) {
            if (object == null) {
                return false;
            }
            if (object instanceof N05668_a) {
                return ((N05668_a)object).qw.equals(this.qw);
            }
            return this.qw.equals(object);
        }
    }
}

