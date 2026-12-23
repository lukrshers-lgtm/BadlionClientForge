/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03847_aeV;
import net.badlion.a.C05125_db;

public class C03845_aeT
extends C03847_aeV {
    @Override
    public String get() {
        C02464_WA c02464_WA = C05125_db.minecraft.UQ().Zd();
        if (c02464_WA == null) {
            return null;
        }
        String string = c02464_WA.bd(C05125_db.minecraft.UQ().getName());
        if (string == null) {
            return null;
        }
        try {
            String string2 = string.split(" ")[0];
            C02489_WZ c02489_WZ = C02489_WZ.fromFormattingCode(string2.charAt(1));
            if (c02489_WZ == null) {
                return null;
            }
            return c02489_WZ.name();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

