/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;

public class C04448_apn
implements Comparable<C04448_apn> {
    private String Nb;
    private String effect;
    private int bFu;

    public C04448_apn(String string, String string2) {
        this.effect = string;
        this.Nb = string2;
        String[] stringArray = string2.split(":");
        this.bFu = 0;
        for (int i = stringArray.length; i > 0; --i) {
            this.bFu = (int)((double)this.bFu + (double)Integer.parseInt(stringArray[i - 1]) * Math.pow(60.0, stringArray.length - i));
        }
    }

    public void iH(String string) {
        this.effect = string;
    }

    public String aSN() {
        return this.effect;
    }

    public String aSO() {
        return "\u00a7r" + this.Nb;
    }

    public int aSP() {
        return this.bFu;
    }

    public int a(C04448_apn c04448_apn) {
        int n = c04448_apn.aSP() - this.aSP();
        if (Math.abs(n) <= 1) {
            return C02489_WZ.getTextWithoutFormattingCodes(c04448_apn.aSN()).compareTo(C02489_WZ.getTextWithoutFormattingCodes(this.aSN()));
        }
        return n;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((C04448_apn)object);
    }
}

