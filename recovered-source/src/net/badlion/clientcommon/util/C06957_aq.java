/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C05125_db;

public final class C06957_aq {
    public static double aj(C02367_UJ c02367_UJ) {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (c02367_UJ.WD()) {
            return betterFramesConfig.getPlayerRenderDistanceMultiplier().doubleValue();
        }
        if (c02367_UJ.WG()) {
            return betterFramesConfig.getHostileRenderDistanceMultiplier().doubleValue();
        }
        if (c02367_UJ.WE()) {
            return betterFramesConfig.getPassiveRenderDistanceMultiplier().doubleValue();
        }
        return betterFramesConfig.getMiscRenderDistanceMultiplier().doubleValue();
    }

    public static float ad(float f2, float f3) {
        float f4 = f2 - f3;
        if (f4 < -180.0f) {
            f3 -= 360.0f * (float)Math.abs(Math.round(f4 / 360.0f));
        }
        if ((f4 = f2 - f3) >= 180.0f) {
            f3 += 360.0f * (float)Math.abs(Math.round(f4 / 360.0f));
        }
        return f3;
    }
}

