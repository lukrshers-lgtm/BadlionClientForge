/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02543_Xa;
import net.badlion.a.C02544_Xb;
import net.badlion.a.C02545_Xc;
import net.badlion.a.C02547_Xe;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum C02489_WZ {
    BLACK("BLACK", '0', 0, 0),
    DARK_BLUE("DARK_BLUE", '1', 1, 170),
    DARK_GREEN("DARK_GREEN", '2', 2, 43520),
    DARK_AQUA("DARK_AQUA", '3', 3, 43690),
    DARK_RED("DARK_RED", '4', 4, 0xAA0000),
    DARK_PURPLE("DARK_PURPLE", '5', 5, 0xAA00AA),
    GOLD("GOLD", '6', 6, 0xFFAA00),
    GRAY("GRAY", '7', 7, 0xAAAAAA),
    DARK_GRAY("DARK_GRAY", '8', 8, 0x555555),
    BLUE("BLUE", '9', 9, 0x5555FF),
    GREEN("GREEN", 'a', 10, 0x55FF55),
    AQUA("AQUA", 'b', 11, 0x55FFFF),
    RED("RED", 'c', 12, 0xFF5555),
    LIGHT_PURPLE("LIGHT_PURPLE", 'd', 13, 0xFF55FF),
    YELLOW("YELLOW", 'e', 14, 0xFFFF55),
    WHITE("WHITE", 'f', 15, 0xFFFFFF),
    OBFUSCATED("OBFUSCATED", 'k', true),
    BOLD("BOLD", 'l', true),
    STRIKETHROUGH("STRIKETHROUGH", 'm', true),
    UNDERLINE("UNDERLINE", 'n', true),
    ITALIC("ITALIC", 'o', true),
    RESET("RESET", 'r', -1);

    public static final Pattern formattingCodePatternFormattingOnly;
    public static final Pattern formattingCodePattern;
    public static final Pattern formattingCodeConversionPattern;
    public static final Pattern formattingCodePatternIncludingInvalid;
    private static final Logger LOGGER;
    private static final C02555_Xm.N03442_b COLOR_REMOVE;
    private static final C02555_Xm.N03442_b STYLE_REMOVE;
    private static final Function<String, C02555_Xm> COMPONENT_TRANSFORM;
    private static final Map<Integer, C02489_WZ> colorMapping;
    private static final Map<String, C02489_WZ> nameMapping;
    private static final C02489_WZ[] codeMapping;
    private static final C02489_WZ[] colorValues;
    public static final C02489_WZ[] values;
    private final String name;
    private final char formattingCode;
    private final boolean fancyStyling;
    private final String controlString;
    private final int colorIndex;
    private final int color;
    private final C02797_aCO modColor;

    private C02489_WZ(String string2, char c2, int n2) {
        this(string2, c2, false, n2);
    }

    private C02489_WZ(String string2, char c2, int n2, int n3) {
        this(string2, c2, false, n2, n3);
    }

    private C02489_WZ(String string2, char c2, boolean bl) {
        this(string2, c2, bl, -1);
    }

    private C02489_WZ(String string2, char c2, boolean bl, int n2) {
        this(string2, c2, bl, n2, -1);
    }

    private C02489_WZ(String string2, char c2, boolean bl, int n2, int n3) {
        c2 = Character.toLowerCase(c2);
        this.name = string2;
        this.formattingCode = c2;
        this.fancyStyling = bl;
        this.colorIndex = n2;
        this.controlString = "\u00a7" + c2;
        this.color = n3;
        this.modColor = new C02797_aCO(0xFF000000 | n3 & 0xFFFFFF);
    }

    private static String func_175745_c(String string) {
        return string.toLowerCase(Locale.ROOT).replaceAll("[^a-z]", "");
    }

    public static String getTextWithoutFormattingCodes(String string) {
        return string == null ? null : formattingCodePattern.matcher(string).replaceAll("");
    }

    public static int countLengthNoFormatting(CharSequence charSequence) {
        int n = 0;
        for (int i = 0; i < charSequence.length(); ++i) {
            if (charSequence.charAt(i) == '&' && i + 1 < charSequence.length() && C02489_WZ.isValidColorChar(charSequence.charAt(i + 1))) {
                ++i;
                continue;
            }
            ++n;
        }
        return n;
    }

    public static boolean isValidColorChar(char c2) {
        return c2 > '/' && c2 < ':' || c2 > '`' && c2 < 'g' || c2 > '@' && c2 < 'G';
    }

    public static C02555_Xm getTextWithoutFormattingCodes(C02555_Xm c02555_Xm) {
        if (c02555_Xm == null) {
            return null;
        }
        return c02555_Xm.ajv().b(STYLE_REMOVE);
    }

    public static String getTextOnlyWithFormatting(String string) {
        return string == null ? null : formattingCodePatternFormattingOnly.matcher(string).replaceAll("");
    }

    public static C02555_Xm getTextOnlyWithFormatting(C02555_Xm c02555_Xm) {
        if (c02555_Xm == null) {
            return null;
        }
        return c02555_Xm.ajv().b(COLOR_REMOVE);
    }

    public static String getTextWithFormattingCodesFromAmpersand(String string) {
        if (string == null) {
            return null;
        }
        Matcher matcher = formattingCodeConversionPattern.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String string2 = matcher.group();
            String string3 = '\u00a7' + string2.substring(1);
            matcher.appendReplacement(stringBuffer, string3);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static C02555_Xm getComponentWithFormattingCodesFromAmpersand(String string) {
        return C02489_WZ.getComponentWithFormattingCodesFrom(string, formattingCodeConversionPattern);
    }

    public static C02555_Xm getComponentWithFormattingCodesFromParagraph(String string) {
        return C02489_WZ.getComponentWithFormattingCodesFrom(string, formattingCodePattern);
    }

    public static C02555_Xm getComponentWithFormattingCodesFrom(String string, Pattern pattern) {
        Object object;
        if (string == null) {
            return null;
        }
        Matcher matcher = pattern.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        C02564_Xv c02564_Xv = C06942_ab.bBc();
        C02555_Xm c02555_Xm = null;
        Object object2 = C06942_ab.bBb();
        block8: while (matcher.find()) {
            object = matcher.group();
            C02489_WZ c02489_WZ = C02489_WZ.fromFormattingCode(((String)object).charAt(1));
            matcher.appendReplacement(stringBuffer, "");
            if (stringBuffer.length() != 0) {
                C02555_Xm c02555_Xm2 = C06942_ab.mp(stringBuffer.toString());
                c02555_Xm2.c(c02564_Xv.ajL());
                ((C02555_Xm)object2).s(c02555_Xm2);
                c02555_Xm = c02555_Xm2;
                stringBuffer.setLength(0);
            }
            if (c02489_WZ != null && c02489_WZ.ordinal() < OBFUSCATED.ordinal()) {
                c02564_Xv = C06942_ab.bBc();
            }
            if (c02489_WZ == null) continue;
            switch (c02489_WZ) {
                case STRIKETHROUGH: {
                    c02564_Xv = c02564_Xv.ew(true);
                    continue block8;
                }
                case ITALIC: {
                    c02564_Xv = c02564_Xv.es(true);
                    continue block8;
                }
                case OBFUSCATED: {
                    c02564_Xv = c02564_Xv.ev(true);
                    continue block8;
                }
                case BOLD: {
                    c02564_Xv = c02564_Xv.et(true);
                    continue block8;
                }
                case UNDERLINE: {
                    c02564_Xv = c02564_Xv.eu(true);
                    continue block8;
                }
                case RESET: {
                    c02564_Xv = C06942_ab.bBd();
                    continue block8;
                }
            }
            c02564_Xv = c02564_Xv.f(c02489_WZ);
        }
        matcher.appendTail(stringBuffer);
        if (stringBuffer.length() != 0) {
            object = C06942_ab.mp(stringBuffer.toString());
            ((C02555_Xm)object).c(c02564_Xv);
            if (c02555_Xm != null) {
                ((C02555_Xm)object2).s((C02555_Xm)object);
            } else {
                object2 = object;
            }
        }
        return object2;
    }

    public static C02489_WZ getValueByName(String string) {
        return string == null ? null : nameMapping.get(C02489_WZ.func_175745_c(string));
    }

    public static C02489_WZ getValueByColor(int n) {
        return colorMapping.get(n);
    }

    public static C02489_WZ getValueByCode(char c2) {
        if ((c2 = Character.toLowerCase(c2)) == 'r') {
            return RESET;
        }
        int n = ((c2 - 47 >> 31) + 1 + ~(c2 - 58 >> 31)) * 48 + ((c2 - 96 >> 31) + 1 + ~(c2 - 103 >> 31)) * 87 + ((c2 - 106 >> 31) + 1 + ~(c2 - 112 >> 31)) * 91 + ((c2 - 113 >> 31) + 1 + ~(c2 - 115 >> 31)) * 94;
        int n2 = c2 - n;
        if (n2 < 0 || n2 >= codeMapping.length) {
            return null;
        }
        return codeMapping[n2];
    }

    public static C02489_WZ func_175744_a(int n) {
        if (n < 0) {
            return RESET;
        }
        for (C02489_WZ c02489_WZ : C02489_WZ.values()) {
            if (c02489_WZ.getColorIndex() != n) continue;
            return c02489_WZ;
        }
        return null;
    }

    public static Collection<String> getValidValues(boolean bl, boolean bl2) {
        ArrayList arrayList = Lists.newArrayList();
        for (C02489_WZ c02489_WZ : C02489_WZ.values()) {
            if (c02489_WZ.isColor() && !bl || c02489_WZ.isFancyStyling() && !bl2) continue;
            arrayList.add(c02489_WZ.getFriendlyName());
        }
        return arrayList;
    }

    public static String stripColorCodesIncludingInvalid(String string) {
        return string == null ? null : formattingCodePatternIncludingInvalid.matcher(string).replaceAll("");
    }

    public static int countColorCodesUntilUnformattedCursor(String string, int n) {
        int n2 = 0;
        int n3 = 0;
        int n4 = string.length();
        for (int i = 0; i < n4; ++i) {
            if (string.charAt(i) == '\u00a7') {
                if (i + 1 >= string.length()) continue;
                ++i;
                ++n3;
                continue;
            }
            if (n2 >= n) break;
            ++n2;
        }
        return n3;
    }

    public static C02489_WZ[] getColorValues() {
        return colorValues;
    }

    public static C02489_WZ fromFormattingCode(char c2) {
        c2 = Character.toLowerCase(c2);
        for (C02489_WZ c02489_WZ : C02489_WZ.values()) {
            if (c02489_WZ.formattingCode != c2) continue;
            return c02489_WZ;
        }
        return null;
    }

    public static String getLastColors(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = string.length();
        for (int i = n - 1; i > -1; --i) {
            char c2;
            C02489_WZ c02489_WZ;
            char c3 = string.charAt(i);
            if (c3 != '\u00a7' || i >= n - 1 || (c02489_WZ = C02489_WZ.getValueByCode(c2 = string.charAt(i + 1))) == null) continue;
            stringBuilder.insert(0, (Object)c02489_WZ);
            if (c02489_WZ.isColor() || c02489_WZ.equals((Object)RESET)) break;
        }
        return stringBuilder.toString();
    }

    public static List<C02555_Xm> transformToComponents(List<String> list) {
        return Lists.transform(list, COMPONENT_TRANSFORM);
    }

    public static List<C02555_Xm> convertToComponents(List<String> list) {
        return new ArrayList<C02555_Xm>(Lists.transform(list, COMPONENT_TRANSFORM));
    }

    public static C02489_WZ fromMinecraftEnum(Enum<?> enum_) {
        C02489_WZ[] c02489_WZArray;
        int n = enum_.ordinal();
        return n >= (c02489_WZArray = values).length ? RESET : c02489_WZArray[n];
    }

    public static <T extends Enum<T>> T toMinecraftEnum(C02489_WZ c02489_WZ, T[] TArray, T t) {
        int n = c02489_WZ.ordinal();
        return n >= TArray.length ? t : TArray[n];
    }

    public static <T extends Enum<T>> T getNearestMinecraftColor(int n, T[] TArray, T t) {
        return (T)C02489_WZ.getNearestColor(n).toMinecraftEnum((Enum[])TArray, t);
    }

    public static C02489_WZ getNearestColor(int n) {
        try {
            byte by = C02547_Xe.dH(n);
            return values[by];
        }
        catch (Throwable throwable) {
            LOGGER.warn("Could not guess color for {}", (Object)n, (Object)throwable);
            return WHITE;
        }
    }

    public int getColorIndex() {
        return this.colorIndex;
    }

    public char getCode() {
        return this.formattingCode;
    }

    public boolean isFancyStyling() {
        return this.fancyStyling;
    }

    public boolean isColor() {
        return !this.fancyStyling && this != RESET;
    }

    public String getFriendlyName() {
        return this.name().toLowerCase(Locale.ROOT);
    }

    public String toString() {
        return this.controlString;
    }

    public int getColor() {
        return this.color;
    }

    public C02797_aCO getModColor() {
        return this.modColor;
    }

    public <T extends Enum<T>> T toMinecraftEnum(T[] TArray, T t) {
        return (T)C02489_WZ.toMinecraftEnum((C02489_WZ)this, TArray, t);
    }

    static {
        formattingCodePatternFormattingOnly = Pattern.compile("(?i)\u00a7[0-9A-F]");
        formattingCodePattern = Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");
        formattingCodeConversionPattern = Pattern.compile("(?i)&[0-9A-FK-OR]");
        formattingCodePatternIncludingInvalid = Pattern.compile("(?i)\u00a7.");
        LOGGER = LogManager.getLogger(C02489_WZ.class);
        COLOR_REMOVE = new C02543_Xa();
        STYLE_REMOVE = new C02544_Xb();
        COMPONENT_TRANSFORM = new C02545_Xc();
        colorMapping = Maps.newHashMap();
        nameMapping = Maps.newHashMap();
        codeMapping = new C02489_WZ[21];
        colorValues = new C02489_WZ[]{BLACK, DARK_BLUE, DARK_GREEN, DARK_AQUA, DARK_PURPLE, GOLD, GRAY, DARK_GRAY, BLUE, GREEN, AQUA, RED, DARK_RED, LIGHT_PURPLE, YELLOW, WHITE};
        for (C02489_WZ c02489_WZ : values = C02489_WZ.values()) {
            int n;
            nameMapping.put(C02489_WZ.func_175745_c(c02489_WZ.name), c02489_WZ);
            char c2 = c02489_WZ.formattingCode;
            if ('0' <= c2 && c2 <= '9') {
                n = c2 - 48;
            } else if ('a' <= c2 && c2 <= 'f') {
                n = c2 - 97 + 10;
            } else {
                if ('k' > c2 || c2 > 'o') continue;
                n = c2 - 107 + 16;
            }
            C02489_WZ.codeMapping[n] = c02489_WZ;
            colorMapping.put(c02489_WZ.color, c02489_WZ);
        }
    }
}

