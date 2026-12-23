/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03228_aKV;
import net.badlion.a.C03260_aLA;
import net.badlion.a.C03288_aLc;

public class C03302_aLq
extends C03288_aLc {
    @Override
    public int e(C03228_aKV c03228_aKV) {
        int n = ((C03288_aLc)C03260_aLA.VERTICAL.strategyInstance).e(c03228_aKV);
        if (n != 3) {
            return n;
        }
        n = ((C03288_aLc)C03260_aLA.HORIZONTAL.strategyInstance).e(c03228_aKV);
        int n2 = c03228_aKV.bFb().size();
        if (n == 3 && n2 == 7) {
            return 3;
        }
        return (n + 4) % 8;
    }
}

