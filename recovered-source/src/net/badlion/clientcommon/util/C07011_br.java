/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.regex.Pattern;

public class C07011_br {
    private static final int MAX_NAME_LENGTH = 255;
    private static final char[] cHh = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '\"', ':'};
    private static final Pattern cHi = Pattern.compile(".*\\.|(?:COM|CLOCK\\$|CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(?:\\..*)?", 2);

    public static String mA(String string) {
        for (char c2 : cHh) {
            string = string.replace(c2, '_');
        }
        if (cHi.matcher(string = string.replaceAll("[./\"]", "_")).matches()) {
            string = "_" + string + "_";
        }
        if (string.length() > 255) {
            string = string.substring(0, 255);
        }
        return string;
    }
}

