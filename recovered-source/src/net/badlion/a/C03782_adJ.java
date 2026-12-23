/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C03783_adK;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C03782_adJ {
    public static void f(String string, String string2, String string3) {
        C03782_adJ.f(C03782_adJ.g(string, string2, string3));
    }

    public static void f(C02555_Xm c02555_Xm) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C05125_db.minecraft.q(new C03783_adK(c02374_UQ, c02555_Xm));
    }

    private static C02555_Xm g(String string, String string2, String string3) {
        C02555_Xm c02555_Xm = C06942_ab.mp(string);
        C02564_Xv c02564_Xv = c02555_Xm.ajx();
        if (string2 != null && !string2.isEmpty()) {
            c02564_Xv = c02564_Xv.c(C02380_UW.N03246_a.OPEN_URL, string2);
        }
        if (string3 != null && !string3.isEmpty()) {
            c02564_Xv = c02564_Xv.c(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(string3));
        }
        c02555_Xm.c(c02564_Xv);
        return c02555_Xm;
    }
}

