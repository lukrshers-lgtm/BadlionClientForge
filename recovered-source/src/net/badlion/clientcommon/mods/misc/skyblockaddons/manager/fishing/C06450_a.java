/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06452_c;
import net.badlion.clientcommon.util.C06942_ab;

public class C06450_a {
    public void da(float f2) {
        String string = this.aNV();
        if (string == null) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02367_UJ c02367_UJ = c02374_UQ.Zk();
        C02797_aCO c02797_aCO = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fishBobTimerTextColor;
        if (C05125_db.kG != null && C05125_db.kG.a(null) && !C05125_db.getInstance().fr().is1_17AndUp()) {
            double d2 = C05125_db.minecraft.getRenderManager().act();
            double d3 = C05125_db.minecraft.getRenderManager().acu();
            double d4 = C05125_db.minecraft.getRenderManager().acv();
            double d5 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f2;
            double d6 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f2;
            double d7 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f2;
            if (C05125_db.getInstance().fr() != C02749_aBT.v1_7) {
                d6 += 0.5;
            }
            C05125_db.kG.a(c02367_UJ.WM(), c02367_UJ.XJ().aBu, C06942_ab.mp(string), d5 - d2, d6 - d3 + (double)c02367_UJ.getHeight(), d7 - d4, c02797_aCO.brd(), false, c02797_aCO.brk());
        } else {
            c02367_UJ.dO(string);
            c02367_UJ.B(c02797_aCO);
            c02367_UJ.refreshDisplayNameCache();
        }
    }

    public String aNV() {
        C06452_c c06452_c = C04083_ait.bhL;
        if (!c06452_c.aOj()) {
            return null;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02367_UJ c02367_UJ = c02374_UQ.Zk();
        if (c02367_UJ == null) {
            return null;
        }
        double d2 = (double)(System.currentTimeMillis() - c06452_c.aOk()) / 1000.0;
        return this.O(d2);
    }

    private String O(double d2) {
        long l = (int)Math.round(d2 * 100.0);
        long l2 = l % 100L;
        if (l2 == 0L) {
            return l / 100L + ".00";
        }
        if (l2 % 10L == 0L) {
            return l / 100L + "." + l2;
        }
        StringBuilder stringBuilder = new StringBuilder(l / 100L + ".");
        if (l2 < 10L) {
            stringBuilder.append("0").append(l2);
        } else {
            stringBuilder.append(l2);
        }
        return stringBuilder.toString();
    }
}

