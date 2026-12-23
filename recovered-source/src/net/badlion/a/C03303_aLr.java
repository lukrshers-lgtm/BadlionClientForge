/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03228_aKV;
import net.badlion.a.C03288_aLc;

public class C03303_aLr
extends C03288_aLc {
    @Override
    public int e(C03228_aKV c03228_aKV) {
        boolean bl = c03228_aKV.bET();
        boolean bl2 = c03228_aKV.bEU();
        int n = 3;
        if (bl && !bl2) {
            n = 0;
        } else if (bl && bl2) {
            n = 1;
        } else if (!bl && bl2) {
            n = 2;
        } else if (!bl && !bl2) {
            n = 3;
        }
        return n;
    }
}

