/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.minecraft.entity.boss;

import net.badlion.a.C04083_ait;
import net.minecraft.entity.boss.IBossDisplayData;
import org.apache.commons.lang3.mutable.MutableInt;

public final class BossStatus {
    public static float healthScale;
    public static int statusBarTime;
    public static String bossName;
    public static boolean hasColorModifier;
    public static MutableInt stringRenderId;

    public static void setBossStatus(IBossDisplayData iBossDisplayData, boolean bl) {
        if (C04083_ait.aDz() && (iBossDisplayData.getDisplayName().getUnformattedText().equals("Wither") || iBossDisplayData.getDisplayName().getUnformattedText().equals("Ender Dragon"))) {
            return;
        }
        healthScale = iBossDisplayData.getHealth() / iBossDisplayData.getMaxHealth();
        statusBarTime = 100;
        bossName = iBossDisplayData.getDisplayName().getFormattedText();
        hasColorModifier = bl;
    }

    static {
        stringRenderId = new MutableInt(-1);
    }
}

