/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03847_aeV;
import net.badlion.a.C05125_db;

public class C03846_aeU
extends C03847_aeV {
    @Override
    public String get() {
        C02555_Xm c02555_Xm = C05125_db.minecraft.UQ().Zb();
        if (c02555_Xm == null) {
            return null;
        }
        try {
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp().split(" ")[0]);
            string = string.replaceAll("/\\[.*?]", "");
            return string;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

