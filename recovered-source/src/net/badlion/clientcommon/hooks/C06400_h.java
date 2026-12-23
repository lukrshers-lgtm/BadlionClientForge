/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.C02470_WG;
import net.badlion.a.C05125_db;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06297_zh;

public class C06400_h {
    public static boolean KT() {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        C06297_zh c06297_zh = c06227_yQ.zY();
        if (c06297_zh != null) {
            boolean bl;
            int n = 0;
            int n2 = 0;
            int n3 = C05125_db.minecraft.UI();
            int n4 = C05125_db.minecraft.UJ();
            float f2 = 2.0f;
            boolean bl2 = bl = C05125_db.minecraft.Vw().getId() == -1 || C02470_WG.aid() || C02470_WG.aif();
            if (c06297_zh.AD() && !bl) {
                c06297_zh.b(C05125_db.minecraft.Vw().getId(), n, n2, n3, n4);
                c06297_zh.an(f2);
                c06297_zh.c(C05125_db.minecraft.Vw().getId(), n, n2, n3, n4);
            } else {
                c06297_zh.a(f2, n, n2, n3, n4);
            }
            return true;
        }
        return false;
    }
}

