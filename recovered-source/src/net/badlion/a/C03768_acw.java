/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;

public enum C03768_acw {
    BLACK('0'),
    DARK_BLUE('1'),
    DARK_GREEN('2'),
    DARK_AQUA('3'),
    DARK_RED('4'),
    DARK_PURPLE('5'),
    GOLD('6'),
    GRAY('7'),
    DARK_GRAY('8'),
    BLUE('9'),
    GREEN('a'),
    AQUA('b'),
    RED('c'),
    LIGHT_PURPLE('d'),
    YELLOW('e'),
    WHITE('f'),
    OBFUSCATED('k'),
    BOLD('l'),
    STRIKETHROUGH('m'),
    UNDERLINE('n'),
    ITALIC('o'),
    RESET('r');

    private static final Pattern PATTERN;
    private char formattingCode;

    private C03768_acw(char c2) {
        this.formattingCode = c2;
    }

    public static String stripFormatting(String string) {
        return string == null ? null : PATTERN.matcher(string).replaceAll("");
    }

    public String toString() {
        return "\u00a7" + this.formattingCode;
    }

    static {
        PATTERN = Pattern.compile("(?i)\\u00a7[0-9A-FK-OR]");
    }
}

