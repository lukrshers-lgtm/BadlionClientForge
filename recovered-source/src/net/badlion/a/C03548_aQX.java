/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03542_aQR;
import net.badlion.a.C03544_aQT;
import net.badlion.a.C03580_aRb;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03586_aRh;
import net.badlion.a.C03587_aRi;

public class C03548_aQX {
    private final C03542_aQR cXR;
    private final C03544_aQT cXK;

    public C03548_aQX(C03542_aQR c03542_aQR) {
        this.cXR = c03542_aQR;
        this.cXK = c03542_aQR.bJR();
    }

    public C03587_aRi b(String string, int n, C03584_aRf c03584_aRf) {
        C03587_aRi c03587_aRi = new C03587_aRi(string, false, c03584_aRf);
        if (string.startsWith("RUNE_") && !C03580_aRb.cYG.contains(string)) {
            return c03587_aRi;
        }
        c03587_aRi.a(this.cXK.getPrice(string) * (double)n, C03586_aRh.BASE_PRICE, n, string);
        return c03587_aRi;
    }
}

