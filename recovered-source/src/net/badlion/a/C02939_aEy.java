/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01917_Lk;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02889_aEA;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02931_aEq;
import net.badlion.a.C03378_aNM;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03386_aNU;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06936_aV;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector2i;
import org.joml.Vector4f;

public class C02939_aEy
extends C02889_aEA {
    private static final Vector4f[] cxN = new Vector4f[]{new Vector4f(1.0f, 0.6f, 0.3f, 1.0f), new Vector4f(0.8f, 0.8f, 0.8f, 1.0f), new Vector4f(1.0f, 1.0f, 1.0f, 1.0f), new Vector4f(1.0f, 1.0f, 0.5f, 1.0f), new Vector4f(0.0f, 1.0f, 1.0f, 1.0f), new Vector4f(0.7f, 0.2f, 1.0f, 1.0f)};
    private boolean cxO = false;

    public C02939_aEy(C03379_aNN c03379_aNN, C02874_aDm c02874_aDm) {
        super(c03379_aNN, c02874_aDm);
    }

    @Override
    protected void c(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        super.c(c02374_UQ, c02444_Vh, c06936_aV, bl);
        this.a(c02374_UQ, c02444_Vh, c06936_aV);
    }

    private void a(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV) {
        boolean bl;
        this.cxO = true;
        this.ar(c02444_Vh);
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig();
        C01917_Lk c01917_Lk = c06936_aV.isFirstPerson() ? C05125_db.jv : C05125_db.getInstance().eY().bsi();
        boolean bl2 = bl = c01917_Lk.isSupported() && betterFramesConfig.getShowCosmeticEffects().booleanValue();
        if (bl) {
            c01917_Lk.LK();
            c01917_Lk.LL();
        }
        C03378_aNM c03378_aNM = this.bvF().bHB().bIa();
        Vector4f vector4f = this.a(c02444_Vh, c03378_aNM);
        C05125_db.iW.color(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        C02839_aDD.cvA = vector4f;
        Vector2i vector2i = C06920_aF.cGe;
        C06920_aF.cGe = new Vector2i(240, 240);
        super.c(c02374_UQ, c02444_Vh, c06936_aV, false);
        C06920_aF.cGe = vector2i;
        C02839_aDD.cvA = null;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            c01917_Lk.LM();
            c01917_Lk.LN();
        }
        this.cxO = false;
    }

    private Vector4f a(C02444_Vh c02444_Vh, C03378_aNM c03378_aNM) {
        float f2 = c03378_aNM.bra();
        float f3 = c03378_aNM.brb();
        float f4 = c03378_aNM.brc();
        float f5 = c03378_aNM.getAlpha();
        if (f2 == 0.0f && f3 == 0.0f && f4 == 0.0f && f5 == 0.0f) {
            return this.ax(c02444_Vh);
        }
        return C07002_bi.G(f2, f3, f4, f5);
    }

    private Vector4f ax(C02444_Vh c02444_Vh) {
        if (c02444_Vh.m(C02931_aEq.cxC)) {
            return cxN[1];
        }
        if (c02444_Vh.m(C02931_aEq.bGu)) {
            return cxN[2];
        }
        if (c02444_Vh.m(C02931_aEq.cxD)) {
            return cxN[3];
        }
        if (c02444_Vh.m(C02931_aEq.cxE)) {
            return cxN[4];
        }
        if (c02444_Vh.m(C02931_aEq.cxF)) {
            return cxN[5];
        }
        return cxN[0];
    }

    @Override
    protected C02890_aEB c(C02444_Vh c02444_Vh, boolean bl) {
        C03379_aNN c03379_aNN = this.bvF();
        int n = c03379_aNN.brv();
        String string = this.bvC();
        if (!this.cxO) {
            return super.c(c02444_Vh, bl);
        }
        C02890_aEB c02890_aEB = new C02890_aEB(string + "-glow", "blc/textures/cosmetics/sword/" + n + "/glow");
        if (bl) {
            boolean bl2 = c03379_aNN.bHF() == C03386_aNU.LINEAR;
            C05125_db.jl.a(c02890_aEB.key, c02890_aEB.bvS(), bl2, bl2);
        }
        return c02890_aEB;
    }

    @Override
    public boolean aq(C02444_Vh c02444_Vh) {
        if (!this.cxO) {
            return super.aq(c02444_Vh);
        }
        return C05125_db.jl.md(this.bvC() + "-glow");
    }
}

