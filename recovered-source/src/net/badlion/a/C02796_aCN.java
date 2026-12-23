/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C02796_aCN {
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
    WHITE('f');

    private char colorCode;

    private C02796_aCN(char c2) {
        this.colorCode = c2;
    }

    public String getColor() {
        return "\u00a7" + this.colorCode;
    }

    public String getDisplayName() {
        return C02796_aCN.toTitleCase(this.name().replaceAll("_", " "));
    }

    private static String toTitleCase(String string) {
        String[] stringArray = string.split(" ");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < stringArray.length; ++i) {
            stringBuffer.append(Character.toUpperCase(stringArray[i].charAt(0))).append(stringArray[i].substring(1)).append(" ");
        }
        return stringBuffer.toString().trim();
    }
}

