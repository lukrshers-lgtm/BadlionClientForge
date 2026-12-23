/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C07046_cu;

public class C06931_aQ {
    public static String a(String string, float f2, C07046_cu<String> c07046_cu) {
        float f3 = 0.0f;
        boolean bl = false;
        float f4 = c07046_cu.f("...");
        int n = 0;
        int n2 = 0;
        while (true) {
            if (n2 >= string.length()) {
                bl = false;
                break;
            }
            char c2 = string.charAt(n2);
            if (c2 == '\u00a7') {
                n2 += 2;
                continue;
            }
            float f5 = f3 + c07046_cu.f(Character.toString(c2));
            if (!bl && f5 + f4 > f2) {
                n = n2;
                bl = true;
            }
            if (bl && f5 > f2) {
                n2 = n;
                break;
            }
            f3 = f5;
            ++n2;
        }
        if (bl) {
            return string.substring(0, n2) + "...";
        }
        return null;
    }
}

