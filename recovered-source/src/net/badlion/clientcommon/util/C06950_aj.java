/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06908_U;

public class C06950_aj
extends C02797_aCO {
    private transient C02797_aCO cEP;
    @C02746_aBQ
    private boolean set = false;

    public C06950_aj(int n) {
        super(n);
    }

    public C06950_aj(int n, boolean bl) {
        super(n);
        this.enabled = bl;
    }

    public void P(C02797_aCO c02797_aCO) {
        this.cEP = c02797_aCO;
    }

    public C02797_aCO bBf() {
        return this.cEP;
    }

    public void bBg() {
        this.set = false;
    }

    @Override
    public C02797_aCO.N03726_a bqV() {
        return !this.set && this.cEP != null ? this.cEP.bqV() : super.bqV();
    }

    @Override
    public C06908_U Ay() {
        return !this.set && this.cEP != null ? this.cEP.Ay() : super.Ay();
    }

    @Override
    public int brd() {
        return !this.set && this.cEP != null ? this.cEP.brd() : super.brd();
    }

    @Override
    public void setColor(int n) {
        super.setColor(n);
        this.set = true;
    }

    @Override
    public void b(C06908_U c06908_U) {
        super.b(c06908_U);
        this.set = true;
    }

    @Override
    public void d(C02797_aCO.N03726_a n03726_a) {
        super.d(n03726_a);
        this.set = true;
    }

    @Override
    public boolean isEnabled() {
        return !this.set && this.cEP != null ? this.cEP.isEnabled() : super.isEnabled();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.set = true;
    }

    public C06950_aj Q(C02797_aCO c02797_aCO) {
        super.K(c02797_aCO);
        this.set = true;
        return this;
    }

    @Override
    public /* synthetic */ C02797_aCO K(C02797_aCO c02797_aCO) {
        return this.Q(c02797_aCO);
    }
}

