/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;
import java.util.List;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C03326_aMN;
import net.badlion.a.C03330_aMR;

class C02331_Ta
extends C02391_Uh {
    final /* synthetic */ C03330_aMR aJK;
    final /* synthetic */ C02277_SZ aJL;

    C02331_Ta(C02277_SZ c02277_SZ, List list, C03330_aMR c03330_aMR) {
        this.aJL = c02277_SZ;
        this.aJK = c03330_aMR;
        super(list);
    }

    @Override
    protected InputStream j(String string, String string2) {
        C03326_aMN c03326_aMN = this.aJK.bGE();
        if (!c03326_aMN.ne(string + string2)) {
            string2 = "en_US.lang";
        }
        if (c03326_aMN.ne(string + string2)) {
            return c03326_aMN.nd(string + string2);
        }
        return null;
    }
}

