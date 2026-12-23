/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04336_anh;
import net.badlion.a.C04338_anj;
import net.badlion.a.C04341_anm;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05214_fK;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05265_gI;

public class C04335_ang
extends C04054_aiQ {
    private boolean auz = false;
    private C04338_anj bAB;
    private int bAC = -1;

    @C04045_aiH
    private void c(C05214_fK c05214_fK) {
        this.auz = true;
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (!this.auz) {
            return;
        }
        this.auz = false;
        this.bAB = null;
        this.bAC = -1;
        if (C05125_db.minecraft.UQ() == null || !(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            return;
        }
        if (!C04617_asx.isOnSkyblock() || C04054_aiQ.getSkyblockAddons().fossilExcavatorSolverEnabled.isFalse()) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        if (!"Fossil Excavator".equals(string)) {
            return;
        }
        C04336_anh c04336_anh = C04336_anh.al(c02437_Va.getContents());
        List<C04338_anj> list = c04336_anh.aPx();
        if (list.isEmpty()) {
            return;
        }
        int n = 0;
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 6; ++j) {
                if (c04336_anh.bt(i, j) != C04341_anm.UNKNOWN) continue;
                int n2 = i + j * 9;
                int n3 = 0;
                for (C04338_anj c04338_anj : list) {
                    if (!c04338_anj.matches(i, j)) continue;
                    ++n3;
                }
                if (n3 <= n) continue;
                n = n3;
                this.bAC = n2;
            }
        }
        if (list.size() == 1 && c04336_anh.aPy()) {
            this.bAB = list.get(0);
        }
    }

    public void a(int n, float f2, float f3, C02444_Vh c02444_Vh) {
        boolean bl;
        if (C04054_aiQ.getSkyblockAddons().fossilExcavatorSolverEnabled.isFalse()) {
            return;
        }
        int n2 = n % 9;
        int n3 = n / 9;
        boolean bl2 = bl = this.bAC == n;
        if (this.bAB != null) {
            bl = this.bAB.matches(n2, n3);
        }
        if (!bl || C04341_anm.from(c02444_Vh) != C04341_anm.UNKNOWN) {
            return;
        }
        C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new C02797_aCO(this.bAB == null ? 1.0f : 0.0f, 1.0f, 0.0f, 1.0f));
    }
}

