/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C03364_aMz;

class C03316_aMD
extends C03364_aMz {
    private final String value;

    C03316_aMD(String string, String string2) {
        super(string);
        this.value = string2;
    }

    @Override
    protected boolean a(C02425_VO c02425_VO, String string) {
        String string2 = c02425_VO.get(string).toString();
        return this.value.equals(string2);
    }

    @Override
    protected boolean b(C02426_VP c02426_VP, int n) {
        String string = c02426_VP.get(n).toString();
        return this.value.equals(string);
    }
}

