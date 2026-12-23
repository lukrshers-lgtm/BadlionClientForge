/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.C02366_UI;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02500_Wk;
import net.badlion.a.C02680_aAD;
import net.badlion.a.C02682_aAF;
import net.badlion.a.C02683_aAG;
import net.badlion.a.C02685_aAI;
import net.badlion.a.C02724_aAv;
import net.badlion.a.C02726_aAx;
import net.badlion.a.C05125_db;
import org.joml.Vector3i;

public class C02759_aBd {
    public static final C02500_Wk cri = new C02500_Wk().dQ(true).dN(true).q(770, 771, 1, 0).dP(true);

    public void a(C02366_UI c02366_UI, C02724_aAv c02724_aAv, C02726_aAx c02726_aAx, int n, int n2, boolean bl) {
        this.a(c02366_UI, c02724_aAv, c02726_aAx, n, n2, bl, false);
    }

    public void a(C02366_UI c02366_UI, C02724_aAv c02724_aAv, C02726_aAx c02726_aAx, int n, int n2, boolean bl, boolean bl2) {
        cri.setup();
        C05125_db.iW.aej();
        C05125_db.iW.aet();
        if (!bl && !C05125_db.getInstance().fr().is1_15AndUp() && c02366_UI.lL()) {
            C05125_db.iW.s(0.0f, 0.2f, 0.0f);
        }
        float f2 = 0.0625f;
        C02491_Wb c02491_Wb = c02366_UI.Wz();
        c02491_Wb.a(c02726_aAx.bpt(), f2);
        C02685_aAI c02685_aAI = c02724_aAv.d(c02726_aAx.bpt());
        if (c02685_aAI != null) {
            C05125_db.iW.r(f2, f2, f2);
            C05125_db.iW.s(c02726_aAx.bpp(), c02726_aAx.bpq(), c02726_aAx.bpr());
            C05125_db.iW.r(c02726_aAx.bim(), c02726_aAx.bin(), c02726_aAx.bps());
            C05125_db.minecraft.UN().q(c02366_UI.WA());
            if (C05125_db.getInstance().fr().is1_17AndUp() && bl2) {
                C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
            } else {
                C05125_db.ja.a(7, C02496_Wg.N03373_a.ENTITY);
            }
            this.a(C02682_aAF.SOLID, c02685_aAI, n, n2);
            this.a(C02682_aAF.TRANSPARENT, c02685_aAI, n, n2);
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                C05125_db.minecraft.Vb().dK(true);
            }
            C05125_db.ja.RI();
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                C05125_db.minecraft.Vb().dK(false);
            }
        }
        C05125_db.iW.aeu();
        cri.clear();
    }

    private void a(C02682_aAF c02682_aAF, C02685_aAI c02685_aAI, int n, int n2) {
        for (C02683_aAG c02683_aAG : c02685_aAI.a(c02682_aAF)) {
            for (C02680_aAD c02680_aAD : C02680_aAD.SKIN_FACE_TYPES) {
                if (!c02683_aAG.d(c02680_aAD)) continue;
                this.a(c02683_aAG, c02680_aAD, n, n2);
            }
        }
    }

    private void a(C02683_aAG c02683_aAG, C02680_aAD c02680_aAD, int n, int n2) {
        Vector3i vector3i = c02680_aAD.getNormal();
        switch (c02680_aAD) {
            case UP: {
                this.f(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqU, c02683_aAG.cqV, vector3i.x, vector3i.y, vector3i.z, n, n2);
                break;
            }
            case DOWN: {
                this.e(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqU, c02683_aAG.cqV, vector3i.x, vector3i.y, vector3i.z, n, n2);
                break;
            }
            case NORTH: {
                this.d(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqU, c02683_aAG.cqV, vector3i.x, vector3i.y, vector3i.z, n, n2);
                break;
            }
            case SOUTH: {
                this.c(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqU, c02683_aAG.cqV, vector3i.x, vector3i.y, vector3i.z, n, n2);
                break;
            }
            case WEST: {
                this.a(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqU, c02683_aAG.cqV, vector3i.x, vector3i.y, vector3i.z, n, n2);
                break;
            }
            case EAST: {
                this.b(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqU, c02683_aAG.cqV, vector3i.x, vector3i.y, vector3i.z, n, n2);
            }
        }
    }

    private void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n, int n2) {
        this.G(f2, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3 + 1.0f, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
    }

    private void b(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n, int n2) {
        this.G(f2 + 1.0f, f3, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3 + 1.0f, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
    }

    private void c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n, int n2) {
        this.G(f2, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
    }

    private void d(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n, int n2) {
        this.G(f2 + 1.0f, f3 + 1.0f, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3 + 1.0f, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
    }

    private void e(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n, int n2) {
        this.G(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3 + 1.0f, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3 + 1.0f, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
    }

    private void f(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n, int n2) {
        this.G(f2, f3, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2, f3, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3, f4).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
        this.G(f2 + 1.0f, f3, f4 + 1.0f).X(f5, f6).hD(n).hE(n2).H(f7, f8, f9).bpF();
    }

    private C02759_aBd G(float f2, float f3, float f4) {
        C05125_db.ja.A(f2, f3, f4);
        return this;
    }

    private C02759_aBd X(float f2, float f3) {
        if (C05125_db.getInstance().fr().is1_15AndUp()) {
            C05125_db.ja.B(1.0f, 1.0f, 1.0f, 1.0f);
        }
        C05125_db.ja.b(f2, f3);
        return this;
    }

    private C02759_aBd hD(int n) {
        C05125_db.ja.di(n);
        return this;
    }

    private C02759_aBd hE(int n) {
        if (C05125_db.getInstance().fr().is1_15AndUp()) {
            C05125_db.ja.dk(n);
        }
        return this;
    }

    private C02759_aBd H(float f2, float f3, float f4) {
        C05125_db.ja.u(f2, f3, f4);
        return this;
    }

    private C02759_aBd bpF() {
        C05125_db.ja.endVertex();
        return this;
    }
}

