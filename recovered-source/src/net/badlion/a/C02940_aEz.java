/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02869_aDh;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C02949_aFH;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03451_aOg;
import net.badlion.a.C03452_aOh;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C06936_aV;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class C02940_aEz
extends C02933_aEs {
    private String key;
    private final C03379_aNN aAQ;
    private final C02874_aDm cxy;
    private C02890_aEB[] cxK;

    public C02940_aEz(C03379_aNN c03379_aNN, C02874_aDm c02874_aDm) {
        this.aAQ = c03379_aNN;
        this.cxy = c02874_aDm;
        if (this.aAQ.bHI() != null) {
            this.cxK = new C02890_aEB[this.aAQ.bHI().btP()];
        }
    }

    private C02890_aEB bvR() {
        if (this.aAQ.bHI() != null) {
            int n;
            int n2;
            for (n2 = 0; n2 < this.aAQ.bHI().btP(); ++n2) {
                if (this.cxK[n2] != null) continue;
                String string = this.bvC() + "-" + n2 + "_gui";
                this.cxK[n2] = C02807_aCY.csC ? new C02890_aEB(this.bvC() + "_gui", "blc/textures/cosmetics/shield/" + this.aAQ.brv() + "/gui/shield_" + this.aAQ.brv(), n2) : new C02890_aEB(string, "blc/textures/cosmetics/shield/" + this.aAQ.brv() + "/gui/shield_" + this.aAQ.brv() + "-" + n2, n2);
            }
            n2 = 1;
            if (this.aAQ.bHI().btO()) {
                switch (this.aAQ.brv()) {
                    case 1: 
                    case 6: {
                        n2 = 100;
                        break;
                    }
                    case 2: {
                        n2 = 200;
                    }
                }
            }
            if ((n = this.ap(this.aAQ.bHI().btP(), this.aAQ.bHI().bHy() * n2)) < 0 || n >= this.cxK.length) {
                n = 0;
            }
            return this.cxK[n];
        }
        return new C02890_aEB(this.bvC() + "_gui", "blc/textures/cosmetics/shield/shield_" + this.aAQ.brv() + "_gui");
    }

    protected String bvC() {
        if (this.key == null) {
            this.key = C05125_db.getInstance().eY().a(this.aAQ);
        }
        return this.key;
    }

    protected int ap(int n, int n2) {
        long l = this.ckr / (long)n2;
        int n3 = n - 1;
        if (n3 == 0) {
            return 0;
        }
        int n4 = (int)((l % (long)n3 + (long)n3) % (long)n3);
        if (n4 >= n) {
            n4 = n - 1 - (n4 - (n - 1));
        }
        return n4;
    }

    @Override
    public boolean a(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl, C02804_aCV c02804_aCV) {
        if (!this.cxy.bun()) {
            return false;
        }
        C02869_aDh c02869_aDh = C02869_aDh.fromGlobalData(c02804_aCV.brz());
        if (c02869_aDh == C02869_aDh.BACK) {
            return false;
        }
        this.a(c06936_aV);
        if (c06936_aV != C06936_aV.GUI) {
            if (this.aAQ.bHS() && C05125_db.getInstance().fr().is1_17AndUp()) {
                C05125_db.jc.adC();
            }
            if (!bl && !C05125_db.getInstance().eY().Q(c02804_aCV)) {
                return false;
            }
            C05125_db.iW.adZ();
            C05125_db.iW.adX();
            C05125_db.iW.aea();
            C05125_db.iW.aet();
            C05125_db.iW.aej();
            C03452_aOh c03452_aOh = this.cxy.buq().bIx();
            if (c03452_aOh != null) {
                double d2 = c02869_aDh == C02869_aDh.ARM ? c03452_aOh.bIL() * 2.0 : c03452_aOh.bIM() * 2.0;
                C05125_db.iW.y(d2, d2, d2);
            }
            if (c06936_aV == C06936_aV.THIRD_PERSON_LEFT_HAND) {
                C05125_db.iW.r(-1.0f, 1.0f, 1.0f);
            }
            boolean bl2 = this.aAQ.bHP();
            int n = this.aAQ.bHQ();
            if (bl2 && n != 0) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            C02839_aDD.cvz = true;
            this.cxy.a(0, true, c02804_aCV);
            if (bl2) {
                C02949_aFH.c(c02804_aCV, n);
                this.cxy.a(0, true, c02804_aCV);
                C02949_aFH.bvg();
            }
            C02839_aDD.cvz = false;
            C02862_aDa c02862_aDa = c02374_UQ.WB();
            C05125_db.getInstance().eY().bsp().a(c02862_aDa, c02804_aCV, this.aAQ.bHz(), C02869_aDh.ARM, c06936_aV, c02374_UQ.YP() > 0);
            C05125_db.iW.aeu();
        } else if (C05125_db.getInstance().eY().a(this.bvR())) {
            C05125_db.iW.aea();
            C05125_db.iW.adU();
            C05265_gI.b(-1.0f, -1.0f, 0.0f, 0.0f, 2.0f, 2.0f);
        } else {
            return false;
        }
        return true;
    }

    @Override
    public boolean b(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl, C02804_aCV c02804_aCV) {
        if (!this.cxy.bun()) {
            return false;
        }
        C02869_aDh c02869_aDh = C02869_aDh.fromGlobalData(c02804_aCV.brz());
        if (c02869_aDh == C02869_aDh.BACK) {
            return false;
        }
        if (c06936_aV != C06936_aV.GUI) {
            if (!bl) {
                return C05125_db.getInstance().eY().Q(c02804_aCV);
            }
        } else {
            return C05125_db.getInstance().eY().a(this.bvR());
        }
        return true;
    }

    @Override
    protected void a(C06936_aV c06936_aV) {
        C03452_aOh c03452_aOh = this.cxy.buq().bIx();
        C03451_aOg c03451_aOg = null;
        if (c06936_aV.isFirstPerson()) {
            C05125_db.iW.s(c06936_aV == C06936_aV.FIRST_PERSON_RIGHT_HAND ? -2.0f : -1.33f, -2.0f, -1.0f);
            c03451_aOg = c03452_aOh.bIN();
        } else if (c06936_aV.isThirdPerson()) {
            c03451_aOg = c03452_aOh.bIO();
        }
        if (c03452_aOh.bIS()) {
            C05125_db.iW.z(0.0, 0.0, -0.025);
        }
        if (c03451_aOg != null) {
            Vector3f vector3f;
            Vector4f vector4f;
            Vector3f vector3f2;
            if (C05125_db.getInstance().fr() == C02749_aBT.v1_12) {
                C05125_db.iW.z(0.0, 0.0, -0.05);
            }
            if ((vector3f2 = c03451_aOg.bII()) != null) {
                C05125_db.iW.s(vector3f2.x, vector3f2.y, vector3f2.z);
            }
            if ((vector4f = c03451_aOg.bIJ()) != null && vector4f.w != 0.0f) {
                C05125_db.iW.A(vector4f.w, vector4f.x, vector4f.y, vector4f.z);
            }
            if ((vector3f = c03451_aOg.bIK()) != null) {
                C05125_db.iW.r(vector3f.x, vector3f.y, vector3f.z);
            }
        }
        if (c06936_aV.isThirdPerson()) {
            if (C05125_db.getInstance().fr().is1_12AndUp()) {
                C05125_db.iW.s(0.0f, 0.0f, c03452_aOh.bIQ());
                if (!c03452_aOh.bIS()) {
                    C05125_db.iW.A(c03452_aOh.bIP(), 0.0f, 5.0f, 0.0f);
                }
            }
        } else if (c06936_aV.isFirstPerson()) {
            C05125_db.iW.r(1.5f, 1.5f, 1.5f);
        } else if (c06936_aV == C06936_aV.NONE) {
            C05125_db.iW.s(0.0f, 1.0f, 0.0f);
        } else if (c06936_aV == C06936_aV.GUI) {
            if (C05125_db.getInstance().fr().is1_12AndUp()) {
                C05125_db.iW.r(2.0f, 2.0f, 1.0f);
            }
            C05125_db.iW.A(180.0f, 1.0f, 0.0f, 0.0f);
        }
    }

    @Override
    public void bvN() {
        C02890_aEB c02890_aEB = this.bvR();
        if (this.aAQ.bHI() != null) {
            for (C02890_aEB c02890_aEB2 : this.cxK) {
                C05125_db.jl.ad(c02890_aEB2.key, c02890_aEB2.bvS());
            }
        } else {
            C05125_db.jl.ad(c02890_aEB.key, c02890_aEB.bvS());
        }
    }
}

