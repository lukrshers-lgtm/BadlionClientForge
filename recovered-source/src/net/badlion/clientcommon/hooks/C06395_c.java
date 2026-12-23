/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.clientcommon.hooks;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06639_aQ;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C06395_c {
    public static final Map<Vector3ic, Set<C02554_Xl>> aoz = new ConcurrentHashMap<Vector3ic, Set<C02554_Xl>>();

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int a(C02554_Xl c02554_Xl, String string, String string2) {
        C06639_aQ c06639_aQ = C05125_db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
        int n = c06639_aQ.beA();
        if (n == -1) {
            return -1;
        }
        int n2 = c06639_aQ.beC();
        int n3 = n - n2 - 2;
        if (c02554_Xl.getY() - 1 < n3) {
            return -1;
        }
        C06908_U c06908_U = new C06908_U();
        float f2 = (float)(c02554_Xl.getY() - n3) / ((float)n2 + 1.0f);
        if (c02554_Xl.getY() >= n) {
            return -1;
        }
        float[] fArray = null;
        if (c06639_aQ.beD()) {
            if (!string2.contains("clay") && !string2.contains("terracotta")) return -1;
            if (string.equals("red")) {
                fArray = c06639_aQ.beH();
            } else {
                if (!string.equals("blue")) return -1;
                fArray = c06639_aQ.beI();
            }
        } else if (c06639_aQ.beE()) {
            if (!C06395_c.cG(string2)) {
                return -1;
            }
            fArray = c06639_aQ.kz(string);
        } else if (c06639_aQ.beG()) {
            if (!C06395_c.cG(string2)) {
                return -1;
            }
            fArray = c06639_aQ.beJ();
        } else if (c06639_aQ.beS()) {
            if (!C06395_c.cG(string2)) {
                return -1;
            }
            fArray = c06639_aQ.beK();
        }
        if (c02554_Xl.getY() == n - 1) {
            void var11_13;
            Vector3i vector3i = new Vector3i(c02554_Xl.getX() >> 4, c02554_Xl.getY() / 16, c02554_Xl.getZ() >> 4);
            Set<C02554_Xl> set = aoz.get(vector3i);
            if (set == null) {
                Set set2 = Collections.newSetFromMap(new ConcurrentHashMap());
                aoz.put((Vector3ic)vector3i, set2);
            }
            var11_13.add(c02554_Xl);
        }
        if (fArray == null) return C06910_W.c(c06908_U);
        c06908_U.fromHSB(fArray[0], f2 * fArray[1], fArray[2]);
        return C06910_W.c(c06908_U);
    }

    private static boolean cG(String string) {
        return string.contains("planks") || string.contains("log") || string.contains("end_stone") || string.contains("glass") || string.contains("obsidian") || string.contains("wool") || string.contains("ladders");
    }
}

