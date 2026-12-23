/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import java.util.List;
import net.badlion.a.C02404_Uu;
import net.badlion.clientcommon.util.C06910_W;

public class C03868_aeq {
    public static Color a(C02404_Uu c02404_Uu, int n) {
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        for (int i = 0; i < c02404_Uu.getWidth(); ++i) {
            for (int j = 0; j < c02404_Uu.getHeight(); ++j) {
                int n7 = c02404_Uu.bN(i, j);
                int n8 = C06910_W.getRed(n7);
                int n9 = C06910_W.getGreen(n7);
                int n10 = C06910_W.getBlue(n7);
                int n11 = C06910_W.getAlpha(n7);
                if (n11 <= n) continue;
                n2 += n8;
                n3 += n9;
                n4 += n10;
                n5 += n11;
                ++n6;
            }
        }
        if (n6 == 0) {
            return null;
        }
        return new Color(n2 / n6, n3 / n6, n4 / n6, n5 / n6);
    }

    public static Color K(List<Color> list) {
        if (list.isEmpty()) {
            return Color.BLACK;
        }
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (Color color : list) {
            n += color.getRed();
            n2 += color.getGreen();
            n3 += color.getBlue();
            n4 += color.getAlpha();
        }
        return new Color(n / list.size(), n2 / list.size(), n3 / list.size(), n4 / list.size());
    }
}

