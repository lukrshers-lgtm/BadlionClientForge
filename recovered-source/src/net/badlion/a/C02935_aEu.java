/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02929_aEo;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03381_aNP;
import net.badlion.a.C03386_aNU;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06434_F;
import net.badlion.clientcommon.util.C06936_aV;

public abstract class C02935_aEu
extends C02929_aEo {
    public C02935_aEu(C03379_aNN c03379_aNN, C02874_aDm c02874_aDm) {
        super(c03379_aNN, c02874_aDm);
    }

    @Override
    protected C02890_aEB c(C02444_Vh c02444_Vh, boolean bl) {
        C02890_aEB c02890_aEB = new C02890_aEB(this.bvC(), "blc/textures/cosmetics/bow/" + this.bvF().brv() + "/bow");
        if (bl) {
            boolean bl2 = this.bvF().bHF() == C03386_aNU.LINEAR;
            C05125_db.jl.a(c02890_aEB.key, c02890_aEB.bvS(), bl2, bl2);
        }
        return c02890_aEB;
    }

    @Override
    protected C02890_aEB ap(C02444_Vh c02444_Vh) {
        return new C02890_aEB(this.bvC() + "-gui", "blc/textures/cosmetics/bow/" + this.bvF().brv() + "/bow-gui");
    }

    @Override
    public boolean aq(C02444_Vh c02444_Vh) {
        return C05125_db.jl.md(this.bvC());
    }

    @Override
    protected void a(C06936_aV c06936_aV) {
        super.a(c06936_aV);
        if (C05125_db.getInstance().fr() == C02749_aBT.v1_7 && c06936_aV != C06936_aV.GUI && c06936_aV != C06936_aV.PREVIEW && c06936_aV != C06936_aV.NONE) {
            C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.s(0.0f, 0.0f, c06936_aV.isFirstPerson() ? 0.5f : 0.375f);
        }
    }

    @Override
    protected void bvI() {
        C05125_db.iW.A(-40.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.A(90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.s(0.25f, 0.4f, 0.4f);
        C05125_db.iW.r(1.5f, 1.5f, 1.5f);
    }

    @Override
    protected void bvJ() {
        C05125_db.iW.A(90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(40.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.s(0.0f, 0.25f, 0.5f);
        C05125_db.iW.r(1.5f, 1.5f, 1.5f);
        C05125_db.iW.s(0.0f, 0.0f, C05125_db.getInstance().fr() == C02749_aBT.v1_7 ? 0.25f : -0.25f);
    }

    @Override
    protected void bvK() {
        C05125_db.iW.s(0.0f, 0.35f, 0.5f);
        C05125_db.iW.r(1.5f, 1.5f, 1.5f);
    }

    @Override
    protected void bvL() {
        C05125_db.iW.s(0.0f, 2.25f, 0.0f);
        C05125_db.iW.A(225.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.r(2.25f, 2.25f, 2.25f);
    }

    @Override
    protected void c(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        this.a(c02374_UQ, c02444_Vh, bl);
        if (C04083_ait.bho.shouldRenderGreenBow(c02444_Vh, c06936_aV, true)) {
            C02839_aDD.cvz = true;
            this.bvG().a(0, true, C06434_F.bnO);
            C02839_aDD.cvz = false;
        } else {
            super.c(c02374_UQ, c02444_Vh, c06936_aV, bl);
        }
    }

    protected void a(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, boolean bl) {
        int n = c02374_UQ != null ? this.a(c02374_UQ, c02444_Vh) : 0;
        float f2 = this.hW(n) + this.bvF().bHB().bHW();
        C02874_aDm c02874_aDm = this.bvG().ly("string");
        if (C05125_db.jl.lZ(this.bvC())) {
            c02874_aDm.hT(n);
            if (n != 0) {
                if (bl) {
                    C05125_db.iW.matrixMode(5888);
                }
                C05125_db.iW.aet();
                C05125_db.iW.s(0.0f, 0.0f, -f2);
                this.bvO();
                C05125_db.iW.aeu();
                if (bl) {
                    C05125_db.iW.matrixMode(5890);
                }
            }
        }
    }

    protected float hW(int n) {
        float f2 = 0.625f;
        if (n == 1) {
            f2 = 0.5f;
        } else if (n == 2) {
            f2 = 0.3125f;
        } else if (n == 3) {
            f2 = 0.125f;
        }
        return f2;
    }

    private int a(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh) {
        C04007_ahW c04007_ahW = C05125_db.getInstance().fC().wr();
        if (c04007_ahW != null && c04007_ahW.aBP() != null && c04007_ahW.aBP().aBI().dP()) {
            c02374_UQ = (C02374_UQ)C05125_db.minecraft.Vk();
        }
        if (c02374_UQ.YP() > 0) {
            int n = c02444_Vh.kC().a(c02444_Vh, c02374_UQ) - c02374_UQ.YP();
            if (n >= 18) {
                return 3;
            }
            if (n > 13) {
                return 2;
            }
            if (n > 0) {
                return 1;
            }
        }
        return 0;
    }

    public void bvP() {
        if (C05125_db.getInstance().eY().a(this.c(null, true))) {
            this.bvQ();
            this.bvO();
        }
    }

    protected abstract void bvO();

    protected void bvQ() {
        C03381_aNP c03381_aNP = this.bvF().bHB();
        float f2 = c03381_aNP.bHY();
        C05125_db.iW.A(-45.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.A(-90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.r(11.734834f * f2, 11.734834f * f2, 11.734834f * f2);
        C05125_db.iW.s(0.0f, 0.0f, c03381_aNP.bHX());
    }

    @Override
    public boolean bvE() {
        return super.bvE() && this.aq(null);
    }
}

