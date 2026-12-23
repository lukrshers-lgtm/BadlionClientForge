/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.regex.Pattern;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04455_apu;
import net.badlion.a.C04456_apv;
import net.badlion.a.C04494_aqg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05685_oE;

public class C04453_aps {
    private static final Pattern bFC = Pattern.compile("/warp (?<warpName>[a-z_]*)");
    private static final String bFD = "Click to warp!";
    private static final String bFE = "Warp not unlocked!";
    private static final String bFF = "You're in combat!";
    private static final String bFG = "You are here!";
    public static boolean bFH = false;
    private C05685_oE bFI;

    public boolean aSX() {
        C02437_Va c02437_Va;
        if (C04494_aqg.aWc()) {
            return false;
        }
        if (this.bFI != null && !this.bFI.isClosed() && this.bFI.If) {
            return true;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afO() && c04083_ait.isEnabled() && c04083_ait.fancyWarpMenu.isTrue() && (c02437_Va = C05125_db.minecraft.UT().afQ()).ZR() != null && C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR()).equals("Fast Travel")) {
            EnumMap<C04455_apu, C04456_apv> enumMap = new EnumMap<C04455_apu, C04456_apv>(C04455_apu.class);
            for (C04455_apu c04455_apu : C04455_apu.values()) {
                enumMap.put(c04455_apu, C04456_apv.UNLOCKED);
            }
            bFH = true;
            if (enumMap.size() == 0) {
                return true;
            }
            for (C04455_apu c04455_apu : C04455_apu.values()) {
                if (enumMap.containsKey((Object)c04455_apu)) continue;
                enumMap.put(c04455_apu, C04456_apv.UNLOCKED);
            }
            if (this.bFI != null && C05125_db.getInstance().fI().r(C05685_oE.class) != null) {
                this.bFI = new C05685_oE(enumMap);
                C05125_db.getInstance().fI().e(this.bFI);
                return true;
            }
            this.bFI = (C05685_oE)C05125_db.getInstance().fI().f(new C05685_oE(enumMap));
            return true;
        }
        return false;
    }

    public boolean aSY() {
        return this.bFI != null && !this.bFI.isClosed();
    }

    public void aIo() {
        if (this.bFI != null && !this.bFI.isClosed() && !this.bFI.tw()) {
            this.bFI.If = false;
            C05125_db.getInstance().fI().o(C05685_oE.class);
            this.bFI = null;
        }
    }
}

