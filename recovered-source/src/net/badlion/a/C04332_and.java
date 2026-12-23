/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import java.util.Optional;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04330_anb;
import net.badlion.a.C04333_ane;
import net.badlion.a.C04334_anf;
import net.badlion.a.C04576_asI;
import net.badlion.a.C04577_asJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06738_cJ;
import net.badlion.clientcommon.util.C07034_ci;

public class C04332_and {
    private final C02554_Xl bAv;
    private int bAw;
    private int bAx;
    private boolean bAy;
    private int bAz;

    public C04332_and(C02554_Xl c02554_Xl) {
        this.bAw = -C04330_anb.aPo().miningDelay.intValue();
        this.bAv = c02554_Xl;
    }

    public void aPr() {
        if (this.bAy) {
            this.bAy = false;
            this.bAw = 0;
        }
        ++this.bAw;
        this.bAx = 0;
        this.aPu();
    }

    private int fS(int n) {
        int n2 = this.getBlockStrength();
        if (n2 <= 0) {
            return 0;
        }
        int n3 = C04332_and.a(n2, n, false, false);
        return C02524_XH.O((int)((float)this.bAw * 9.0f / (float)n3), 0, 9);
    }

    public boolean aPs() {
        ++this.bAx;
        if (this.bAx > 1) {
            this.bAy = true;
        }
        return (double)this.bAx >= (double)(C06738_cJ.bgp() * 2 + 100) / 1000.0 * 20.0;
    }

    public boolean aPt() {
        return this.bAy && this.bAz != 9;
    }

    public void cM(float f2) {
        C07034_ci.a((double)this.bAv.getX() + 0.5, (double)this.bAv.getY() + 0.5, (double)this.bAv.getZ() + 0.5, String.valueOf(this.bAw), false, true, false, f2);
    }

    public C02554_Xl ZC() {
        return this.bAv;
    }

    public int fT(int n) {
        int n2;
        int n3;
        int n4;
        int n5;
        if (n >= 0 && (n5 = (n4 = n * (n3 = C04332_and.a(n2 = this.getBlockStrength(), C04330_anb.bAr, false, false)) / 9) + C06738_cJ.bgp() / 50 - 2) > this.bAw) {
            this.bAw = n5;
            this.aPu();
        }
        return this.bAz;
    }

    private void aPu() {
        int n = this.bAz;
        this.bAz = this.fS(C04330_anb.bAr);
        if (C04330_anb.aPo().clientSideSound.isTrue() && this.bAz == 9 && n < 9) {
            C04334_anf c04334_anf = null;
            if (C04330_anb.aPo().customSound.isTrue()) {
                c04334_anf = new C04334_anf(C04577_asJ.bbo().stream().filter(c04576_asI -> Objects.equals(c04576_asI.bbl(), C04330_anb.aPo().customSoundSound)).findFirst().map(C04576_asI::getResourceLocation).orElse(null), C04330_anb.aPo().customSoundVolume.getValue().floatValue(), 1.0f);
            } else if (C05125_db.minecraft.kA() != null) {
                C02541_XY c02541_XY = C05125_db.minecraft.kA().k(this.ZC());
                c04334_anf = c02541_XY.amE();
            }
            if (c04334_anf != null && c04334_anf.WC != null) {
                C05125_db.minecraft.a(c04334_anf.WC, (c04334_anf.bAA + 1.0f) / 2.0f, c04334_anf.pitch * 0.8f, (float)this.ZC().getX() + 0.5f, (float)this.ZC().getY() + 0.5f, (float)this.ZC().getZ() + 0.5f);
            }
        }
    }

    private Optional<C04333_ane> h(C02541_XY c02541_XY) {
        return C04333_ane.getType(c02541_XY);
    }

    private int getBlockStrength() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return 0;
        }
        C02541_XY c02541_XY = c02599_Yd.k(this.ZC());
        return this.h(c02541_XY).map(C04333_ane::getBlockStrength).orElseGet(() -> c02541_XY.alX().akF() ? (int)(c02541_XY.b(c02599_Yd, this.ZC()) * 10.0f) : 0);
    }

    private static int a(int n, float f2, boolean bl, boolean bl2) {
        int n2;
        if (bl) {
            f2 *= 1.3f;
        }
        if (bl2) {
            f2 /= 5.0f;
        }
        if ((n2 = (int)Math.ceil((float)n * 30.0f / f2)) <= 4 && n2 >= 1) {
            return 4;
        }
        return n2;
    }

    public boolean aPv() {
        return !this.aPt() && this.getBlockStrength() > 0;
    }

    public boolean aPw() {
        return this.bAz == 9;
    }
}

