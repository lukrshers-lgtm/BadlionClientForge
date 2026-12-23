/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import java.util.EnumSet;
import java.util.Set;
import net.badlion.clientcommon.util.C06910_W;

public enum C04111_ajU {
    BLACK(29, 29, 33),
    RED(176, 46, 38),
    GREEN(94, 124, 22),
    BROWN(131, 84, 50),
    BLUE(60, 68, 170),
    PURPLE(137, 50, 184),
    CYAN(22, 156, 156),
    LIGHT_GREY(157, 157, 151),
    GREY(71, 79, 82),
    PINK(243, 139, 170),
    LIME(128, 199, 31),
    YELLOW(254, 216, 61),
    LIGHT_BLUE(58, 179, 218),
    MAGENTA(199, 78, 189),
    ORANGE(249, 128, 29),
    WHITE(255, 255, 255);

    private static Set<C04111_ajU> darkColors;
    private int r;
    private int g;
    private int b;

    private C04111_ajU(int n2, int n3, int n4) {
        this.r = n2;
        this.g = n3;
        this.b = n4;
    }

    public float getR() {
        return (float)this.r / 255.0f;
    }

    public float getG() {
        return (float)this.g / 255.0f;
    }

    public float getB() {
        return (float)this.b / 255.0f;
    }

    public int getTextColor() {
        int n = 0x404040;
        if (darkColors.contains((Object)this)) {
            n = new Color(219, 219, 219, 255).getRGB();
        }
        return n;
    }

    public int getHexColor() {
        return C06910_W.S(255, this.r, this.g, this.b);
    }

    static {
        darkColors = EnumSet.of(BLACK, new C04111_ajU[]{PURPLE, GREEN, MAGENTA, RED, BROWN, BLUE, GREY});
    }
}

