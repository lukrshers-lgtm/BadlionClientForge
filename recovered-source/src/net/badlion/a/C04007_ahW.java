/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03958_aga;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04008_ahX;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04010_ahZ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05893_sA;

public abstract class C04007_ahW {
    protected boolean bgb = false;
    protected boolean bgc = false;
    protected C03897_afS jC;
    private C04009_ahY bgd;
    private C04006_ahV bge;
    private C02367_UJ bgf;
    protected Set<UUID> bgg = new HashSet<UUID>();

    public abstract void dQ();

    public abstract void dR();

    public abstract void dS();

    public abstract void b(C03958_aga var1);

    public abstract void p(float var1);

    public C04009_ahY aBM() {
        return this.bgd;
    }

    public void a(C04009_ahY c04009_ahY) {
        this.bgd = c04009_ahY;
        if (c04009_ahY == null) {
            this.a((C04006_ahV)null);
            C05125_db.getInstance().fI().o(C05893_sA.class);
            C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
            c05131_dh.getActiveModProfile().getReplay().azs();
        } else {
            this.aBN();
        }
    }

    public void aBN() {
        if (this.bgd != null) {
            this.a(new C04008_ahX(this.bgd));
        } else {
            this.a((C04006_ahV)null);
        }
    }

    public void q(C02367_UJ c02367_UJ) {
        if (!(c02367_UJ instanceof C02374_UQ)) {
            return;
        }
        if (this.bgd == null && !this.jC.ayw()) {
            return;
        }
        this.a(new C04010_ahZ(this.bgd));
        this.bgf = c02367_UJ;
        if (c02367_UJ.equals(C05125_db.minecraft.Vk())) {
            return;
        }
        C05125_db.minecraft.d(c02367_UJ);
        C05125_db.minecraft.Vh();
    }

    public void eX(int n) {
        this.q(this.bgd.F(n));
    }

    public void aBO() {
        if (this.bgd != null) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            C05125_db.minecraft.d(c02374_UQ);
            this.aBN();
            this.bgf = null;
        }
    }

    public C04006_ahV aBP() {
        return this.bge;
    }

    public void a(C04006_ahV c04006_ahV) {
        if (c04006_ahV == null && this.bge != null || this.bge != null && !c04006_ahV.equals(this.bge)) {
            this.bge.disable();
        }
        this.bge = c04006_ahV;
    }

    public boolean aBQ() {
        return this.bgb;
    }

    public void a(UUID uUID, boolean bl) {
        if (bl) {
            this.bgg.add(uUID);
        } else {
            this.bgg.remove(uUID);
        }
    }

    public boolean w(UUID uUID) {
        return this.bgg.contains(uUID);
    }

    public Set<UUID> aBR() {
        return this.bgg;
    }

    public C02367_UJ aBS() {
        return this.bgf;
    }

    public static boolean aBT() {
        return C05125_db.getInstance().fC().ayw();
    }

    public void fa(boolean bl) {
        this.bgc = bl;
    }
}

