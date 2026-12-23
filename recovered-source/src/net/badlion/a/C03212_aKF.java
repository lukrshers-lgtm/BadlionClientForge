/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import org.jetbrains.annotations.NotNull;

public class C03212_aKF {
    private static final String cLd = "assets/minecraft/";
    private static final int cLe = "assets/minecraft/".length();

    @NotNull
    public static String ai(@NotNull String string, @NotNull String string2) {
        if (string.startsWith(cLd)) {
            return string.substring(cLe);
        }
        if (string.startsWith("./")) {
            string = string.substring(2);
            if (!string2.endsWith("/")) {
                string2 = string2 + "/";
            }
            return string2 + string;
        }
        if (string.startsWith("/~")) {
            string = string.substring(1);
        }
        String string3 = "optifine/";
        if (string.startsWith("~/")) {
            string = string.substring(2);
            return string3 + string;
        }
        if (string.startsWith("/")) {
            return string3 + string.substring(1);
        }
        return string;
    }
}

