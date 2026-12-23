/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C03364_aMz;

class C03313_aMA
extends C03364_aMz {
    private final boolean cQK;

    C03313_aMA(String string, boolean bl) {
        super(string);
        this.cQK = bl;
    }

    @Override
    protected boolean a(C02425_VO c02425_VO, String string) {
        return this.cQK == c02425_VO.ej(string);
    }

    @Override
    protected boolean b(C02426_VP c02426_VP, int n) {
        return this.cQK == (n >= 0 && n < c02426_VP.adB() && c02426_VP.get(n) != null);
    }
}

