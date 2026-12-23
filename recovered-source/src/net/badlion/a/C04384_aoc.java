/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.util.C07034_ci;

public class C04384_aoc
extends C04054_aiQ {
    private final Map<C02554_Xl, Integer> bDf = new HashMap<C02554_Xl, Integer>();
    private int count = 0;

    @C04045_aiH
    public void c(C05228_fY c05228_fY) {
        Integer n;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null || this.count == 0) {
            this.count = 0;
            return;
        }
        float f2 = C05125_db.minecraft.US().akf();
        C02566_Xx c02566_Xx = C05125_db.minecraft.UV();
        if (c02566_Xx == null || c02566_Xx.ajV() != C02566_Xx.N03457_a.BLOCK) {
            this.count = 0;
            return;
        }
        C02554_Xl c02554_Xl = c02566_Xx.kx();
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        if (c02541_XY == null || c02541_XY.akL() || c02541_XY.alX() == null || !c02541_XY.alX().alj()) {
            this.count = 0;
            return;
        }
        if (c02541_XY.alX().alk() && this.count < 200) {
            this.bDf.put(c02554_Xl, this.count);
        }
        if ((n = this.bDf.get(c02554_Xl)) == null) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.mushroomCollectHelperEnabled.isFalse()) {
            return;
        }
        int n2 = n - this.count;
        if (c02541_XY.alX().alk()) {
            n2 = 0;
        }
        while (n2 < 0) {
            n2 += n + 12;
        }
        C07034_ci.a((double)c02554_Xl.getX() + 0.5, (double)(c02554_Xl.getY() + 1), (double)c02554_Xl.getZ() + 0.5, String.format("%.1f", (double)n2 / 20.0) + "s", false, true, false, f2);
    }

    @C04045_aiH
    private void b(C05221_fR c05221_fR) {
        if (("step.ladder".equals(c05221_fR.lM()) || "block.step.ladder".equals(c05221_fR.lM()) || "block.ladder.step".equals(c05221_fR.lM())) && c05221_fR.lR() == 0.3f) {
            ++this.count;
        }
    }

    @C04045_aiH
    public void e(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        this.bDf.clear();
    }
}

