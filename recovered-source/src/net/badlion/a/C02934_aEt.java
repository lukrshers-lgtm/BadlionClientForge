/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02935_aEu;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03386_aNU;
import net.badlion.a.C03447_aOc;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06434_F;
import net.badlion.clientcommon.util.C06936_aV;

public class C02934_aEt
extends C02935_aEu {
    protected C02890_aEB[] cxK = new C02890_aEB[this.bvF().bHI().btP()];
    protected C02890_aEB[] cxL = new C02890_aEB[this.bvF().bHI().btP()];
    protected C02806_aCX cxM;

    public C02934_aEt(C03379_aNN c03379_aNN, C02874_aDm c02874_aDm) {
        super(c03379_aNN, c02874_aDm);
        this.cxM = new C02806_aCX(c03379_aNN.brv(), c03379_aNN.buJ());
    }

    protected int ap(int n, int n2) {
        int n3 = n * 2 - 1;
        int n4 = (int)(this.ckr / (long)n2 % (long)(n3 - 1));
        if (n4 >= n) {
            n4 = n - 1 - (n4 - (n - 1));
        }
        return n4;
    }

    @Override
    protected C02890_aEB c(C02444_Vh c02444_Vh, boolean bl) {
        boolean bl2;
        HashSet<String> hashSet = new HashSet<String>();
        String string = this.bvC();
        String string2 = "blc/textures/cosmetics/bow/" + this.bvF().brv() + "/bow";
        boolean bl3 = bl2 = this.bvF().bHF() == C03386_aNU.LINEAR;
        if (bl) {
            C05125_db.jl.a(string, string2 + C02807_aCY.getExtension(), bl2, bl2);
        }
        hashSet.add(string);
        for (int i = 0; i < this.bvF().bHI().btP(); ++i) {
            C02890_aEB c02890_aEB = this.cxK[i];
            if (!C02807_aCY.csC) {
                boolean bl4 = false;
                if (c02890_aEB == null) {
                    string = this.bvC() + "-" + i;
                    this.cxK[i] = c02890_aEB = new C02890_aEB(string, string2 + "_" + i, i);
                    hashSet.add(string);
                    bl4 = true;
                } else {
                    hashSet.add(this.cxK[i].key);
                    if (!C05125_db.jl.md(c02890_aEB.key)) {
                        bl4 = true;
                    }
                }
                if (!bl || !bl4) continue;
                C05125_db.jl.a(c02890_aEB.key, c02890_aEB.path + ".png", bl2, bl2);
                continue;
            }
            string = this.bvC() + "-anim";
            hashSet.add(string);
            if (c02890_aEB == null) {
                this.cxK[i] = c02890_aEB = new C02890_aEB(string, string2 + "-anim", i);
            }
            if (!bl || C05125_db.jl.md(c02890_aEB.key)) continue;
            C05125_db.jl.a(c02890_aEB.key, c02890_aEB.bvS(), bl2, bl2);
        }
        C05125_db.getInstance().eY().a(this.cxM, hashSet);
        return super.c(c02444_Vh, true);
    }

    @Override
    protected C02890_aEB ap(C02444_Vh c02444_Vh) {
        if (!C02807_aCY.csC) {
            int n;
            for (n = 0; n < this.bvF().bHI().btP(); ++n) {
                if (this.cxL[n] != null) continue;
                String string = this.bvC() + "-" + n + "-gui";
                this.cxL[n] = new C02890_aEB(string, "blc/textures/cosmetics/bow/" + this.bvF().brv() + "/bow_" + n + "-gui", n);
            }
            n = this.ap(this.bvF().bHI().btP(), this.bvF().bHI().bHy());
            return this.cxL[n];
        }
        return new C02890_aEB(this.bvC() + "-gui", "blc/textures/cosmetics/bow/" + this.bvF().brv() + "/bow-gui");
    }

    @Override
    public boolean aq(C02444_Vh c02444_Vh) {
        boolean bl = true;
        boolean bl2 = false;
        for (C02890_aEB c02890_aEB : this.cxK) {
            if (c02890_aEB == null) {
                bl2 = true;
                break;
            }
            if (!C05125_db.getInstance().eY().a(this.cxM, c02890_aEB.key)) {
                bl2 = true;
                break;
            }
            if (C05125_db.jl.md(c02890_aEB.key)) continue;
            bl = false;
            break;
        }
        if (bl2) {
            bl = false;
            Arrays.fill(this.cxK, null);
            this.c(c02444_Vh, true);
        }
        return bl;
    }

    @Override
    protected void c(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        if (!bl) {
            C05125_db.iW.adX();
        }
        this.a(c02374_UQ, c02444_Vh, bl);
        int n = this.ap(this.bvF().bHI().btP(), this.bvF().bHI().bHy());
        if (C05125_db.getInstance().eY().a(this.cxK[n])) {
            C02874_aDm c02874_aDm = this.bvG();
            if (C04083_ait.bho.shouldRenderGreenBow(c02444_Vh, c06936_aV, true)) {
                C02839_aDD.cvz = true;
                c02874_aDm.a(n, C06434_F.bnO);
                if (C05125_db.getInstance().eY().lw(this.bvC())) {
                    c02874_aDm.a(0, false, C06434_F.bnO);
                }
                C02839_aDD.cvz = false;
            } else {
                c02874_aDm.hU(n);
                if (C05125_db.getInstance().eY().lw(this.bvC())) {
                    c02874_aDm.t(0, false);
                }
            }
        }
        if (!bl) {
            C05125_db.iW.adW();
        }
    }

    @Override
    protected void bvO() {
        C02874_aDm c02874_aDm = this.bvG().ly("arrow_tail");
        C03447_aOc c03447_aOc = c02874_aDm.buq().bIB();
        int n = this.ap(c03447_aOc.btP(), c03447_aOc.bHy());
        if (C05125_db.jl.lZ(this.cxK[n].key)) {
            c02874_aDm.hT(n);
            if (C05125_db.jl.lZ(this.bvC())) {
                this.bvG().ly("arrow").buo();
            }
        }
    }
}

