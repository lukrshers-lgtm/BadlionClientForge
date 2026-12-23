/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.C02400_Uq;
import net.badlion.a.C02401_Ur;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07040_co;

public abstract class C02399_Up {
    private final boolean aKZ;

    public C02399_Up(boolean bl) {
        this.aKZ = bl;
    }

    public abstract String[] Ty();

    public boolean UC() {
        return this.aKZ;
    }

    public static C02399_Up t(C07040_co<String> c07040_co) {
        return new C02400_Uq(true, c07040_co);
    }

    public static C02399_Up dF(String string) {
        List<String> list = C05125_db.minecraft.UP().l(string, 170);
        String[] stringArray = list.toArray(new String[0]);
        return new C02401_Ur(true, stringArray);
    }

    public void a(C02508_Ws c02508_Ws, int n, int n2) {
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(0.0f, 0.0f, 400.0f);
        if (this.aKZ) {
            this.b(c02508_Ws, n, n2);
        } else {
            this.c(c02508_Ws, n, n2);
        }
        C06920_aF.glPopMatrix();
    }

    private void b(C02508_Ws c02508_Ws, int n, int n2) {
        int n3;
        String[] stringArray = this.Ty();
        if (stringArray == null || stringArray.length == 0) {
            return;
        }
        int n4 = 0;
        for (String string : stringArray) {
            n3 = C05125_db.minecraft.UP().cq(string);
            if (n3 <= n4) continue;
            n4 = n3;
        }
        int n5 = n + 12;
        int n6 = n2 - 12;
        int n7 = 5;
        if (stringArray.length > 1) {
            n7 += 2 + (stringArray.length - 1) * 10;
        }
        if (n5 + n4 > c02508_Ws.getWidth()) {
            n5 -= 28 + n4;
        }
        if (n6 + n7 + 6 > c02508_Ws.getHeight()) {
            n6 = c02508_Ws.getHeight() - n7 - 6;
        }
        int n8 = -267386864;
        C05125_db.iY.h(n5 - 3, n6 - 4, n5 + n4 + 3, n6 - 3, n8, n8);
        C05125_db.iY.h(n5 - 3, n6 + n7 + 3, n5 + n4 + 3, n6 + n7 + 4, n8, n8);
        C05125_db.iY.h(n5 - 3, n6 - 3, n5 + n4 + 3, n6 + n7 + 3, n8, n8);
        C05125_db.iY.h(n5 - 4, n6 - 3, n5 - 3, n6 + n7 + 3, n8, n8);
        C05125_db.iY.h(n5 + n4 + 3, n6 - 3, n5 + n4 + 4, n6 + n7 + 3, n8, n8);
        n3 = 0x505000FF;
        int n9 = (n3 & 0xFEFEFE) >> 1 | n3 & 0xFF000000;
        C05125_db.iY.h(n5 - 3, n6 - 3 + 1, n5 - 3 + 1, n6 + n7 + 3 - 1, n3, n9);
        C05125_db.iY.h(n5 + n4 + 2, n6 - 3 + 1, n5 + n4 + 3, n6 + n7 + 3 - 1, n3, n9);
        C05125_db.iY.h(n5 - 3, n6 - 3, n5 + n4 + 3, n6 - 3 + 1, n3, n3);
        C05125_db.iY.h(n5 - 3, n6 + n7 + 2, n5 + n4 + 3, n6 + n7 + 3, n9, n9);
        for (String string : stringArray) {
            C05125_db.minecraft.UP().c(string, n5, n6, -1, true);
            n6 += 10;
        }
    }

    private void c(C02508_Ws c02508_Ws, int n, int n2) {
        String[] stringArray = this.Ty();
        if (stringArray == null || stringArray.length == 0) {
            return;
        }
        int n3 = c02508_Ws.getWidth() / 2;
        int n4 = c02508_Ws.getHeight() / 6 - 5;
        if (n2 <= n4 + 100) {
            n4 += 105;
        }
        if (stringArray.length > 8) {
            stringArray = Arrays.copyOf(stringArray, 8);
            stringArray[stringArray.length - 1] = stringArray[stringArray.length - 1] + "...";
        }
        int n5 = 320;
        C05125_db.iY.f(n3 -= 160, n4, n3 + 320, n4 + 100, -301989888);
        int n6 = n4 + 5;
        for (String string : stringArray) {
            int n7 = string.endsWith("!") ? -65536 : -1;
            List<String> list = C05125_db.minecraft.UP().l(string, 319);
            for (String string2 : list) {
                C05125_db.minecraft.UP().c(string2, n3 + 5, n6, n7, true);
                n6 += 11;
            }
        }
    }
}

