/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class C06993_bZ {
    public static final Pattern cJc = Pattern.compile("(?<=[^\\w\\.\u00a7]|^)(?<color>(?:\u00a7[0-9a-fmnor])*)(?<numeral>[IVXLCDM]+)(?<secondColor>(?:\u00a7[0-9a-fmnor])*)(?=[^\\w\\.\u00a7]|$)");
    private static final Map<N08574_a, N08574_a> cJd = new EnumMap<N08574_a, N08574_a>(N08574_a.class);
    private static final Map<Character, Integer> cJe = new LinkedHashMap<Character, Integer>();

    public static int mE(String string) {
        int n = 0;
        for (int i = 0; i < string.length(); ++i) {
            if (i + 1 == string.length() || cJe.get(Character.valueOf(string.charAt(i))) >= cJe.get(Character.valueOf(string.charAt(i + 1)))) {
                n += cJe.get(Character.valueOf(string.charAt(i))).intValue();
                continue;
            }
            n -= cJe.get(Character.valueOf(string.charAt(i))).intValue();
        }
        return n;
    }

    public static String parseString(String string) {
        Matcher matcher = cJc.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String[] stringArray = new String[]{"", ""};
            int n = matcher.groupCount();
            if (n >= 2) {
                stringArray[0] = matcher.group("color");
                if (n == 3) {
                    stringArray[1] = matcher.group("secondColor");
                }
            }
            String string2 = matcher.group("numeral");
            int n2 = C06993_bZ.mF(string2);
            matcher.appendReplacement(stringBuffer, stringArray[0] + (n2 == -1 ? string2 : String.valueOf(n2)) + stringArray[1]);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static int mF(String string) {
        if (string.isEmpty()) {
            return -1;
        }
        String[] stringArray = string.split("");
        N08574_a n08574_a = null;
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i];
            N08574_a n08574_a2 = N08574_a.forNumeral(string2);
            if (n08574_a2 == null) {
                return -1;
            }
            if (n08574_a2 == n08574_a) {
                if (++n2 >= 3) {
                    return -1;
                }
            } else {
                n2 = 0;
            }
            if (i < stringArray.length - 1) {
                N08574_a n08574_a3 = N08574_a.forNumeral(stringArray[i + 1]);
                if (n08574_a3 == null) {
                    return -1;
                }
                if (n08574_a3.value > n08574_a2.value) {
                    if (n08574_a2 == N08574_a.V || n08574_a2 == N08574_a.L || n08574_a2 == N08574_a.D) {
                        return -1;
                    }
                    if (n08574_a3.value / n08574_a2.value > 10) {
                        return -1;
                    }
                    n -= n08574_a2.value;
                    n08574_a = n08574_a2;
                    continue;
                }
            }
            n += n08574_a2.value;
            n08574_a = n08574_a2;
        }
        return n;
    }

    public static String iD(int n) {
        if (n == 0) {
            return "0";
        }
        N08574_a[] n08574_aArray = N08574_a.values();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = n08574_aArray.length - 1; i > -1; --i) {
            int n2;
            N08574_a n08574_a = n08574_aArray[i];
            int n3 = n / n08574_a.value;
            for (int j = 0; j < n3; ++j) {
                stringBuilder.append(n08574_a.literal);
                n -= n08574_a.value;
            }
            N08574_a n08574_a2 = cJd.get((Object)n08574_a);
            if (n08574_a2 == null || n < (n2 = n08574_a.value - n08574_a2.value)) continue;
            stringBuilder.append(n08574_a2.literal).append(n08574_a.literal);
            n -= n2;
        }
        return stringBuilder.toString();
    }

    static {
        cJe.put(Character.valueOf('I'), 1);
        cJe.put(Character.valueOf('V'), 5);
        cJe.put(Character.valueOf('X'), 10);
        cJe.put(Character.valueOf('L'), 50);
        cJe.put(Character.valueOf('C'), 100);
        cJe.put(Character.valueOf('D'), 500);
        cJe.put(Character.valueOf('M'), 1000);
        cJd.put(N08574_a.M, N08574_a.C);
        cJd.put(N08574_a.D, N08574_a.C);
        cJd.put(N08574_a.C, N08574_a.X);
        cJd.put(N08574_a.L, N08574_a.X);
        cJd.put(N08574_a.X, N08574_a.I);
        cJd.put(N08574_a.V, N08574_a.I);
    }

    public static enum N08574_a {
        I("I", 1),
        V("V", 5),
        X("X", 10),
        L("L", 50),
        C("C", 100),
        D("D", 500),
        M("M", 1000);

        public final String literal;
        public final int value;

        public static N08574_a forNumeral(String string) {
            return Arrays.stream(N08574_a.values()).filter(n08574_a -> n08574_a.literal.equals(string)).findFirst().orElse(null);
        }

        public static Optional<Integer> getValueForNumeral(String string) {
            N08574_a n08574_a = N08574_a.forNumeral(string);
            return n08574_a == null ? Optional.empty() : Optional.of(n08574_a.value);
        }

        private N08574_a(String string2, int n2) {
            this.literal = string2;
            this.value = n2;
        }
    }
}

