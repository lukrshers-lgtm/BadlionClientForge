/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C05154_eD;

public class C05202_ez {
    public ArrayList<C05154_eD> pD = new ArrayList();

    public int ke() {
        int n = 0;
        for (C05154_eD c05154_eD : this.pD) {
            n = Math.max(n, c05154_eD.ke());
        }
        return n;
    }
}

