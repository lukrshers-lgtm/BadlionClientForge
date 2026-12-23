/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02487_WX;
import net.badlion.clientcommon.util.C06942_ab;

public final class C02522_XF
extends C02487_WX {
    public C02522_XF(C02487_WX c02487_WX) {
        super(c02487_WX);
    }

    @Override
    public void eD(String string) {
        if (string.indexOf(167) != -1) {
            super.r(C06942_ab.mr(string));
            return;
        }
        super.eD(string);
    }
}

