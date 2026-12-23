/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum C07023_cC {
    WHITE("white_wool", 0),
    ORANGE("orange_wool", 1),
    MAGENTA("magenta_wool", 2),
    LIGHT_BLUE("light_blue_wool", 3),
    YELLOW("yellow_wool", 4),
    LIME("lime_wool", 5),
    PINK("pink_wool", 6),
    GRAY("gray_wool", 7),
    LIGHT_GRAY("light_gray_wool", 8),
    CYAN("cyan_wool", 9),
    PURPLE("purple_wool", 10),
    BLUE("blue_wool", 11),
    BROWN("brown_wool", 12),
    GREEN("green_wool", 13),
    RED("red_wool", 14),
    BLACK("black_wool", 15);

    private final String post114Name;
    private final int pre114Damage;

    private C07023_cC(String string2, int n2) {
        this.post114Name = string2;
        this.pre114Damage = n2;
    }

    public String getPost114Name() {
        return this.post114Name;
    }

    public int getPre114Damage() {
        return this.pre114Damage;
    }

    public static C07023_cC getColorByDamageInt(int n) {
        for (C07023_cC c07023_cC : C07023_cC.values()) {
            if (c07023_cC.pre114Damage != n) continue;
            return c07023_cC;
        }
        return null;
    }

    public static C07023_cC getColorByPost114Name(String string) {
        for (C07023_cC c07023_cC : C07023_cC.values()) {
            if (!c07023_cC.post114Name.equals(string)) continue;
            return c07023_cC;
        }
        return null;
    }
}

