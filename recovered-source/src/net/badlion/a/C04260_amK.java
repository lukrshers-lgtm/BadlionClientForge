/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;

public class C04260_amK {
    private final String name;
    private final int count;

    public C04260_amK(String string, int n) {
        this.name = string;
        this.count = n;
    }

    public String getName() {
        return this.name;
    }

    public int getCount() {
        return this.count;
    }

    public boolean aNT() {
        switch (this.name) {
            case "Jack o' Lantern": 
            case "Golden Carrot": {
                return false;
            }
        }
        return true;
    }

    public int aNU() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return 0;
        }
        int n = 0;
        for (C02444_Vh c02444_Vh : c02374_UQ.YN().getContents()) {
            if (c02444_Vh.isEmpty() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).startsWith(this.getName())) continue;
            n += c02444_Vh.getStackSize();
        }
        if (n > this.getCount()) {
            return 0;
        }
        return this.getCount() - n;
    }
}

