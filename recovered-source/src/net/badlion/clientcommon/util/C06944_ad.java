/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Locale;

public class C06944_ad {
    public static boolean ms(String string) {
        try {
            int n = Integer.parseInt(string);
            return n > 0;
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }

    public static String mt(String string) {
        return string.substring(0, 1).toUpperCase(Locale.ROOT) + string.substring(1).toLowerCase(Locale.ROOT);
    }
}

