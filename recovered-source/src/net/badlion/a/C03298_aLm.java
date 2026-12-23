/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02540_XX;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03288_aLc;
import net.badlion.a.C03359_aMu;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;

public class C03298_aLm
extends C03288_aLc {
    @Override
    public int e(C03228_aKV c03228_aKV) {
        Object object;
        C02554_Xl c02554_Xl = c03228_aKV.qx;
        Object object2 = c03228_aKV.bVK;
        if (c03228_aKV.bFi()) {
            C02540_XX c02540_XX = c03228_aKV.bVK.alX();
            C02553_Xk c02553_Xk = c03228_aKV.cLV;
            C02554_Xl c02554_Xl2 = c03228_aKV.qx.a(RenderDirection.DOWN, 1);
            object = c02553_Xk.d(c02554_Xl2);
            while (c02554_Xl2.getY() >= 0 && object.alX().equals(c02540_XX)) {
                c02554_Xl = c02554_Xl2;
                object2 = object;
                c02554_Xl2 = c02554_Xl2.a(RenderDirection.DOWN, 1);
                object = c02553_Xk.d(c02554_Xl2);
            }
        }
        int n = c03228_aKV.bFf().getOrdinalFacing(c03228_aKV.cMa);
        long l = object2.i(c02554_Xl);
        if (n != 0) {
            l *= 31L * (long)n;
        }
        if ((object = c03228_aKV.cMj) == null) {
            c03228_aKV.cMj = C05125_db.jd.abU();
            object = c03228_aKV.cMj;
        }
        object.setSeed(l);
        int n2 = object.nextInt(Integer.MAX_VALUE);
        int n3 = c03228_aKV.bFh();
        for (int i = 0; i < n3; ++i) {
            n2 = object.nextInt(Integer.MAX_VALUE);
        }
        C03359_aMu c03359_aMu = c03228_aKV.bFg();
        if (c03359_aMu != null) {
            return c03359_aMu.jd(n2);
        }
        return n2 % c03228_aKV.bFb().size();
    }
}

