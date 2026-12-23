/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C04186_akq;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05249_ft;

public abstract class C04184_ako {
    private final C04186_akq bri;

    public C04184_ako(C04186_akq c04186_akq) {
        this.bri = c04186_akq;
    }

    public abstract void aIp();

    public abstract void aIq();

    public abstract void KO();

    public abstract void cM(float var1);

    public boolean x(C02367_UJ c02367_UJ) {
        return false;
    }

    public void a(C05249_ft c05249_ft) {
    }

    public void b(C05172_eV c05172_eV) {
    }

    public void a(C05162_eL c05162_eL) {
    }

    public abstract boolean isEnabled();

    public boolean a(C04186_akq c04186_akq) {
        return this.bri == c04186_akq;
    }
}

