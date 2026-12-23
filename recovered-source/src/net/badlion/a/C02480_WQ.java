/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;

public class C02480_WQ {
    public static final char[] aMT = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '\"', ':'};
    private static final Pattern aMU = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");

    public static boolean i(char c2) {
        return c2 != '\u00a7' && c2 >= ' ' && c2 != '\u007f';
    }

    public static String ex(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (char c2 : string.toCharArray()) {
            if (!C02480_WQ.i(c2)) continue;
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public static String ey(String string) {
        return aMU.matcher(string).replaceAll("");
    }
}

