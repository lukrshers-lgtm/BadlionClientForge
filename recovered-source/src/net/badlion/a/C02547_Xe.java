/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.IndexColorModel;
import net.badlion.a.C02489_WZ;

public class C02547_Xe {
    private static final IndexColorModel aNC;

    public static byte dH(int n) {
        return ((byte[])aNC.getDataElements(n, null))[0];
    }

    static {
        int[] nArray = new int[16];
        int n = 0;
        for (C02489_WZ c02489_WZ : C02489_WZ.values) {
            if (!c02489_WZ.isColor()) continue;
            nArray[n++] = c02489_WZ.getColor();
        }
        int n2 = (int)Math.ceil(Math.log(nArray.length) / Math.log(2.0));
        aNC = new IndexColorModel(n2, nArray.length, nArray, 0, false, -1, 0);
    }
}

