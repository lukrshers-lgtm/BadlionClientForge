/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02554_Xl;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03288_aLc;
import net.badlion.a.C03306_aLu;

public class C03299_aLn
extends C03288_aLc {
    @Override
    public int e(C03228_aKV c03228_aKV) {
        C02554_Xl c02554_Xl = c03228_aKV.qx;
        int n = 0;
        int n2 = 0;
        switch (c03228_aKV.cMa) {
            case DOWN: {
                n = c02554_Xl.getX();
                n2 = c02554_Xl.getZ();
                break;
            }
            case UP: {
                n = c02554_Xl.getX();
                n2 = -c02554_Xl.getZ();
                break;
            }
            case NORTH: {
                n = -c02554_Xl.getX();
                n2 = c02554_Xl.getY();
                break;
            }
            case SOUTH: {
                n = c02554_Xl.getX();
                n2 = c02554_Xl.getY();
                break;
            }
            case WEST: {
                n = c02554_Xl.getZ();
                n2 = c02554_Xl.getY();
                break;
            }
            case EAST: {
                n = -c02554_Xl.getZ();
                n2 = c02554_Xl.getY();
            }
        }
        int n3 = c03228_aKV.getWidth();
        int n4 = c03228_aKV.getHeight();
        int n5 = n % n3;
        int n6 = n2 % n4;
        if (c03228_aKV.bFf() == C03306_aLu.OPPOSITE) {
            if (n5 < 0) {
                n5 = n3 - Math.abs(n5);
            }
            if (n6 < 0) {
                n6 = n4 - Math.abs(n6);
            }
        } else {
            n5 = Math.abs(n5);
            n6 = Math.abs(n6);
        }
        return n5 + n6 * n3;
    }
}

