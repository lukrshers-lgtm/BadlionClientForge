/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import java.util.regex.Pattern;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C06993_bZ;

public class C04616_asw {
    private static final Pattern bWZ = Pattern.compile(":");
    private static String CU = "";

    public static String baQ() {
        return CU;
    }

    public static void baR() {
        CU = "";
    }

    public static boolean baS() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.guiSearch.isTrue() && C04617_asx.isOnSkyblock();
    }

    public static void a(String string, C02444_Vh c02444_Vh, int n, int n2) {
        if (c02444_Vh == null || c02444_Vh.isEmpty() || !C04616_asw.baS()) {
            return;
        }
        CU = string;
        if ((string = string.toLowerCase(Locale.ROOT)).isEmpty()) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        C02797_aCO c02797_aCO = c04083_ait.guiSearchColor;
        if (!string.contains(":")) {
            if (c02444_Vh.getDisplayName().toLowerCase(Locale.ROOT).contains(string)) {
                C05265_gI.c(n, n2, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO);
            }
            return;
        }
        boolean bl = false;
        String[] stringArray = bWZ.split(string);
        if (stringArray.length < 2) {
            return;
        }
        String string2 = stringArray[0];
        String string3 = stringArray[1].trim();
        if (string3.isEmpty()) {
            return;
        }
        if (string2.equals("lore")) {
            for (String string4 : c02444_Vh.dB(false)) {
                if (!(string4 = C06993_bZ.parseString(string4.toUpperCase(Locale.ROOT)).toLowerCase(Locale.ROOT)).contains(string3)) continue;
                bl = true;
                break;
            }
        }
        if (bl) {
            C05265_gI.c(n, n2, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO);
        }
    }
}

