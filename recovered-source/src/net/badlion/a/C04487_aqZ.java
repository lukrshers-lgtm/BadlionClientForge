/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04486_aqY;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05234_fe;
import net.badlion.clientcommon.util.C06994_ba;

public class C04487_aqZ
extends C04054_aiQ {
    private static final int bQQ = 5;
    private transient int bQR = 0;
    private transient int[] bDE;

    @C04045_aiH
    private void l(C05223_fT c05223_fT) {
        int n;
        if (!this.aXL()) {
            this.bDE = null;
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        this.bDE = new int[14];
        this.bQR = 0;
        for (n = 10; n < 26; ++n) {
            int n2;
            C02444_Vh c02444_Vh;
            if (n == 17 || n == 18 || (c02444_Vh = c02437_Va.cJ(n)).isEmpty() || c02444_Vh.getStackSize() > 14) continue;
            this.bDE[c02444_Vh.getStackSize() - 1] = n;
            int n3 = n2 = C05125_db.getInstance().fr().is1_14AndUp() ? C06994_ba.getMetaNumber(c02444_Vh.aaG().toUpperCase(Locale.ROOT)) : c02444_Vh.aaJ();
            if (n2 != 5) continue;
            this.bQR = Math.max(c02444_Vh.getStackSize(), this.bQR);
        }
        for (n = 0; n < this.bDE.length; ++n) {
            if (this.bDE[n] != 0 || this.bQR != n) continue;
            this.bQR = n + 1;
        }
    }

    @C04045_aiH
    private void d(C05234_fe c05234_fe) {
        if (this.bDE == null || !this.aXL()) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        if (this.bQR <= this.bDE.length - 1) {
            C04486_aqY.a(c02437_Va.cK(this.bDE[this.bQR]), C04054_aiQ.getSkyblockAddons().terminalSolverIndicatorColor, this.bQR + 1);
        }
        if (this.bQR + 1 <= this.bDE.length - 1) {
            C02797_aCO c02797_aCO = C04054_aiQ.getSkyblockAddons().terminalSolverIndicatorColor.brl();
            C04486_aqY.a(c02437_Va.cK(this.bDE[this.bQR + 1]), c02797_aCO.dL(c02797_aCO.getAlpha() / 2.0f), this.bQR + 2);
        }
    }

    @Override
    public boolean isEnabled() {
        if (!super.isEnabled() || !this.aXL()) {
            this.bDE = null;
            return false;
        }
        return true;
    }

    private boolean aXL() {
        return C04569_asB.bbc().filter(string -> string.equals("Click in order!")).isPresent();
    }

    public boolean aUL() {
        return this.aXL();
    }
}

