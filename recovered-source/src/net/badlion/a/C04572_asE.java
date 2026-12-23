/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04455_apu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C04572_asE {
    public static String[] a(String[] stringArray, String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock() || c04083_ait.warpTabComplete.isFalse()) {
            return stringArray;
        }
        if (string == null || !string.startsWith("/warp ")) {
            return stringArray;
        }
        String[] stringArray2 = string.split(" ");
        String string2 = null;
        if (stringArray2.length > 1) {
            string2 = stringArray2[1];
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        if (string2 == null) {
            for (C04455_apu c04455_apu : C04455_apu.values()) {
                arrayList.add(c04455_apu.getWarpName());
            }
        } else {
            for (C04455_apu c04455_apu : C04455_apu.values()) {
                if (c04455_apu.getWarpName().equals(string2)) break;
                if (!c04455_apu.getWarpName().startsWith(string2)) continue;
                arrayList.add(c04455_apu.getWarpName());
            }
        }
        return arrayList.toArray(new String[0]);
    }
}

