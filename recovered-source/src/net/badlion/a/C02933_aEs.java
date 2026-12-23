/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02804_aCV;
import net.badlion.clientcommon.util.C06936_aV;

public abstract class C02933_aEs {
    protected long ckr = System.currentTimeMillis();

    protected boolean a(List<C02804_aCV> list, C02804_aCV c02804_aCV) {
        for (C02804_aCV c02804_aCV2 : list) {
            if (c02804_aCV2.brv() != c02804_aCV.brv() || c02804_aCV2.brw() != c02804_aCV.brw()) continue;
            return true;
        }
        return false;
    }

    public boolean a(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl, C02804_aCV c02804_aCV) {
        this.a(c06936_aV);
        return this.a(c02374_UQ, c02444_Vh, c06936_aV, bl);
    }

    public boolean b(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl, C02804_aCV c02804_aCV) {
        return this.b(c02374_UQ, c02444_Vh, c06936_aV, bl);
    }

    protected void a(C06936_aV c06936_aV) {
        if (c06936_aV.isThirdPerson()) {
            this.bvI();
        } else if (c06936_aV.isFirstPerson()) {
            this.bvJ();
        } else if (c06936_aV == C06936_aV.NONE) {
            this.bvK();
        } else if (c06936_aV == C06936_aV.GUI) {
            this.bvD();
        } else if (c06936_aV == C06936_aV.PREVIEW) {
            this.bvL();
        }
    }

    protected void bvI() {
    }

    protected void bvJ() {
    }

    protected void bvK() {
    }

    protected void bvD() {
    }

    protected void bvL() {
    }

    public boolean a(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        return false;
    }

    public boolean b(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        return false;
    }

    public String getName() {
        return "unknown_renderer";
    }

    public boolean bvE() {
        return true;
    }

    public void bvM() {
        this.ckr = System.currentTimeMillis();
    }

    public void bvN() {
    }
}

