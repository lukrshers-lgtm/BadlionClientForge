/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02889_aEA;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02931_aEq;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03386_aNU;
import net.badlion.a.C03447_aOc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06936_aV;

public class C02938_aEx
extends C02889_aEA {
    protected int frames;
    protected int delay;
    protected C02806_aCX cxM;

    public C02938_aEx(C03379_aNN c03379_aNN, C02874_aDm c02874_aDm) {
        super(c03379_aNN, c02874_aDm);
        this.frames = c03379_aNN.bHI().btP();
        this.delay = c03379_aNN.bHI().bHy();
        this.cxM = new C02806_aCX(c03379_aNN.brv(), c03379_aNN.buJ());
    }

    private boolean lE(String string) {
        boolean bl = true;
        if (!C02807_aCY.csC) {
            for (int i = 0; i < this.frames; ++i) {
                String string2 = this.bvC() + "-" + string + "-" + i;
                if (C05125_db.jl.md(string2)) continue;
                bl = false;
                break;
            }
        } else {
            bl = C05125_db.jl.md(this.bvC() + "-" + string);
        }
        return bl;
    }

    protected int ap(int n, int n2) {
        return (int)(this.ckr / (long)n2 % (long)n);
    }

    @Override
    public boolean aq(C02444_Vh c02444_Vh) {
        if (c02444_Vh.m(C02931_aEq.cxC)) {
            return this.lE("stone");
        }
        if (c02444_Vh.m(C02931_aEq.bGu)) {
            return this.lE("iron");
        }
        if (c02444_Vh.m(C02931_aEq.cxD)) {
            return this.lE("gold");
        }
        if (c02444_Vh.m(C02931_aEq.cxE)) {
            return this.lE("diamond");
        }
        if (c02444_Vh.m(C02931_aEq.cxF)) {
            return this.lE("netherite");
        }
        return this.lE("wood");
    }

    @Override
    protected C02890_aEB c(C02444_Vh c02444_Vh, boolean bl) {
        HashSet<String> hashSet = new HashSet<String>();
        int n = this.ap(this.frames, this.delay);
        C02890_aEB c02890_aEB = super.c(c02444_Vh, false);
        hashSet.add(c02890_aEB.key);
        c02890_aEB = !C02807_aCY.csC ? new C02890_aEB(c02890_aEB.key + "-" + n, c02890_aEB.path + "_" + n) : new C02890_aEB(c02890_aEB.key, c02890_aEB.path, n);
        hashSet.add(c02890_aEB.key);
        if (bl) {
            boolean bl2 = this.bvF().bHF() == C03386_aNU.LINEAR;
            C05125_db.jl.a(c02890_aEB.key, c02890_aEB.bvS(), bl2, bl2);
        }
        C05125_db.getInstance().eY().a(this.cxM, hashSet);
        return c02890_aEB;
    }

    @Override
    protected C02890_aEB ap(C02444_Vh c02444_Vh) {
        int n = this.ap(this.frames, this.delay);
        C02890_aEB c02890_aEB = super.ap(c02444_Vh);
        if (!C02807_aCY.csC) {
            return new C02890_aEB(c02890_aEB.key, c02890_aEB.path + "_" + n);
        }
        return new C02890_aEB(c02890_aEB.key, c02890_aEB.path, n);
    }

    @Override
    protected void c(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        C03447_aOc c03447_aOc;
        if (!bl) {
            C05125_db.iW.adX();
        }
        if ((c03447_aOc = this.bvG().buq().bIB()) != null) {
            this.bvG().hT(this.ap(c03447_aOc.btP(), c03447_aOc.bHy()));
        } else {
            this.bvG().buo();
        }
        if (!bl) {
            C05125_db.iW.adW();
        }
    }

    @Override
    protected void bvI() {
        C05125_db.iW.A(-60.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.A(-90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.s(0.0f, 0.25f, -0.25f);
    }

    @Override
    protected void bvJ() {
        C05125_db.iW.A(-90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(-45.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.s(0.0f, 0.25f, 0.0f);
    }

    @Override
    protected void bvK() {
        C05125_db.iW.s(0.0f, 1.0f, 0.0f);
    }

    @Override
    protected void bvL() {
        C05125_db.iW.s(0.0f, 2.35f, 0.0f);
        C05125_db.iW.A(225.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.y(2.5, 2.5, 2.5);
    }

    @Override
    public boolean bvE() {
        return this.bvG().bun();
    }
}

