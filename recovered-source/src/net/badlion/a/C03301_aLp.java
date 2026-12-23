/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03228_aKV;
import net.badlion.a.C03288_aLc;
import net.badlion.a.RenderDirection;

public class C03301_aLp
extends C03288_aLc {
    @Override
    public int e(C03228_aKV c03228_aKV) {
        if (c03228_aKV.cMa != RenderDirection.DOWN && c03228_aKV.cMa != RenderDirection.UP && c03228_aKV.d(c03228_aKV.qx, RenderDirection.UP)) {
            return 0;
        }
        return -1;
    }
}

