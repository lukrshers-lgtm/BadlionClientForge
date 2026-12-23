/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;

public class C06518_aF {
    private static final long bLT = 250L;
    private transient long bLU = -1L;

    public void gv(int n) {
        if (!this.aVd()) {
            return;
        }
        long l = System.currentTimeMillis() - this.bLU;
        if (l <= 250L) {
            return;
        }
        C02468_WE[] c02468_WEArray = C05125_db.minecraft.getGameSettings().agO();
        for (int i = 0; i < c02468_WEArray.length; ++i) {
            if (c02468_WEArray[i].getKeyCode() != n) continue;
            int n2 = 36 + i;
            C05125_db.minecraft.UT().L(n2, 0, 0);
            this.bLU = System.currentTimeMillis();
            return;
        }
    }

    public boolean gw(int n) {
        return n == 2 && this.aVd();
    }

    private boolean aVd() {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().enableWardrobeKeybinds.isFalse()) {
            return false;
        }
        C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
        if (!(c02438_Vb instanceof C02437_Va)) {
            return false;
        }
        C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        return string.startsWith("Wardrobe (");
    }
}

