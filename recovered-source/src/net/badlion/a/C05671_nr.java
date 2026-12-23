/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Iterator;
import net.badlion.a.C01554_Es;
import net.badlion.a.C05661_nh;
import net.badlion.a.C06108_wD;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05671_nr
extends C06108_wD {
    public C05671_nr() {
        this.aT(false);
        this.DP.setEnabled(false);
    }

    @Override
    protected C01554_Es<?> sM() {
        return new C05661_nh();
    }

    @Override
    protected C01554_Es<?> sN() {
        String string = "center-blcs-menu-container";
        C01554_Es<?> c01554_Es = this.sM();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.Ew = ((C06285_zV)new C06285_zV().bT("lite-settings-center-blcs-menu-container-search")).n((Collection<C06285_zV.N07683_a>)this.c(this.Rk));
        c06310_zuArray2[0] = this.Ew;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray2);
        return (C01554_Es)c01554_Es.d(c06310_zuArray);
    }

    @Override
    protected C06110_wF sO() {
        return C06110_wF.GENERAL;
    }

    public void rL() {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<C06310_zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            C06310_zu<?> c06310_zu = iterator.next();
            c06310_zu.rE();
            iterator.remove();
        }
    }

    @Override
    protected void sP() {
        this.rL();
        ((C05661_nh)this.FJ).a(this);
        ((C05661_nh)this.FJ).am(false);
        if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
        }
    }
}

