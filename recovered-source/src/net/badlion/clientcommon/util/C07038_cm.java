/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02489_WZ;

public class C07038_cm {
    private static final Pattern cJm = Pattern.compile("(?im)&([0-9A-FK-OR])");
    private static final Pattern cJn = Pattern.compile("\\{}");

    public static String q(String string, Object ... objectArray) {
        return C07038_cm.b(string, true, objectArray);
    }

    public static String b(String string, boolean bl, Object ... objectArray) {
        if (bl) {
            string = C07038_cm.format(string);
        }
        if (objectArray == null) {
            return string;
        }
        for (Object object : objectArray) {
            if (object == null) continue;
            String string2 = Matcher.quoteReplacement(C07038_cm.format(object.toString()));
            string = cJn.matcher(string).replaceFirst(string2);
        }
        return string;
    }

    public static String format(String string) {
        return string.contains("&") ? cJm.matcher(string).replaceAll("\u00a7$1") : string;
    }

    public static int a(CharSequence charSequence, List<String> list, boolean bl) {
        for (int i = 0; i < list.size(); ++i) {
            String string = list.get(i);
            if (!bl) {
                string = C02489_WZ.getTextWithoutFormattingCodes(string);
            }
            if (!string.startsWith(charSequence.toString())) continue;
            return i;
        }
        return -1;
    }

    public static String O(double d2) {
        long l = Math.round(d2 * 100.0);
        long l2 = l % 100L;
        if (l2 == 0L) {
            return l / 100L + ".00";
        }
        if (l2 % 10L == 0L) {
            return l / 100L + "." + l2 / 10L;
        }
        if (l2 < 10L) {
            return l / 100L + ".0" + l2;
        }
        return l / 100L + "." + l2;
    }

    public static String format(double d2) {
        boolean bl = d2 < 0.0;
        long l = Math.round((d2 = Math.abs(d2)) * 100.0);
        long l2 = l % 100L;
        if (l2 == 0L) {
            return (bl ? "-" : "") + l / 100L;
        }
        if (l2 % 10L == 0L) {
            return (bl ? "-" : "") + l / 100L + "." + l2 / 10L;
        }
        if (l2 < 10L) {
            return (bl ? "-" : "") + l / 100L + ".0" + l2;
        }
        return (bl ? "-" : "") + l / 100L + "." + l2;
    }

    public static String a(String string, char c2) {
        while (string.charAt(0) == c2) {
            string = string.substring(1);
        }
        while (string.charAt(string.length() - 1) == c2) {
            string = string.substring(0, string.length() - 1);
        }
        return string;
    }

    public static String mH(String string) {
        int n;
        if (!(string.startsWith("{") && string.endsWith("}") || string.startsWith("[{") && string.endsWith("}]"))) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "\"text\":\"";
        block0: while ((n = string.indexOf(string2)) != -1) {
            string = string.substring(n + string2.length());
            for (int i = 0; i < string.length(); ++i) {
                char c2 = string.charAt(i);
                if (c2 == '\\' && i != string.length() - 1) {
                    char c3;
                    if ((c3 = string.charAt(++i)) != '\"' && c3 != '\'' && c3 != '\\') {
                        stringBuilder.append(c2);
                    }
                    stringBuilder.append(c3);
                    continue;
                }
                if (c2 == '\"') continue block0;
                stringBuilder.append(c2);
            }
        }
        return stringBuilder.toString();
    }

    public static String toTitleCase(String string) {
        String[] stringArray = string.split(" ");
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : stringArray) {
            stringBuilder.append(Character.toUpperCase(string2.charAt(0))).append(string2.substring(1)).append(" ");
        }
        return stringBuilder.toString().trim();
    }
}

