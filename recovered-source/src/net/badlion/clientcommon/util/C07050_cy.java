/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.HashMap;
import java.util.Map;

public class C07050_cy {
    private static final Map<String, Map<String, Boolean>> cJz = new HashMap<String, Map<String, Boolean>>();

    public static boolean ag(String string, String string2) {
        Boolean bl;
        Map<String, Boolean> map = cJz.get(string2);
        if (map == null) {
            map = new HashMap<String, Boolean>();
            cJz.put(string2, map);
        }
        if ((bl = map.get(string)) == null) {
            bl = C07050_cy.ah(string, string2);
            map.put(string, bl);
        }
        return bl;
    }

    private static boolean ah(String string, String string2) {
        try {
            String[] stringArray = string.split("\\.");
            String[] stringArray2 = string2.split("\\.");
            for (int i = 0; i < stringArray.length; ++i) {
                if (i >= stringArray2.length) {
                    return false;
                }
                int n = Integer.parseInt(stringArray[i]);
                int n2 = Integer.parseInt(stringArray2[i]);
                if (n2 <= n) continue;
                return true;
            }
            return stringArray2.length > stringArray.length;
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }
}

