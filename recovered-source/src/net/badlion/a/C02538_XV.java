/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02602_Yg;
import net.badlion.a.C02797_aCO;

public enum C02538_XV {
    WHITE(0, "white", C02602_Yg.aQb, 0xF0F0F0, 0xFFFFFF),
    ORANGE(1, "orange", C02602_Yg.aQi, 15435844, 16738335),
    MAGENTA(2, "magenta", C02602_Yg.aQj, 12801229, 0xFF00FF),
    LIGHT_BLUE(3, "light_blue", C02602_Yg.aQk, 6719955, 10141901),
    YELLOW(4, "yellow", C02602_Yg.aQl, 14602026, 0xFFFF00),
    LIME(5, "lime", C02602_Yg.aQm, 4312372, 0xBFFF00),
    PINK(6, "pink", C02602_Yg.aQn, 14188952, 16738740),
    GRAY(7, "gray", C02602_Yg.aQo, 0x434343, 0x808080),
    LIGHT_GRAY(8, "light_gray", C02602_Yg.aQp, 0xABABAB, 0xD3D3D3),
    CYAN(9, "cyan", C02602_Yg.aQq, 2651799, 65535),
    PURPLE(10, "purple", C02602_Yg.aQr, 8073150, 10494192),
    BLUE(11, "blue", C02602_Yg.aQs, 2437522, 255),
    BROWN(12, "brown", C02602_Yg.aQt, 5320730, 9127187),
    GREEN(13, "green", C02602_Yg.aQu, 3887386, 65280),
    RED(14, "red", C02602_Yg.aQv, 11743532, 0xFF0000),
    BLACK(15, "black", C02602_Yg.aQw, 0x1E1B1B, 0);

    private final int id;
    private final String name;
    private final C02602_Yg color;
    private final int textColor;
    private final int fireworkColor;
    private final C02797_aCO modColor;
    private static final C02538_XV[] VALUES;

    private C02538_XV(int n2, String string2, C02602_Yg c02602_Yg, int n3, int n4) {
        this.id = n2;
        this.name = string2;
        this.color = c02602_Yg;
        this.textColor = n4;
        this.fireworkColor = n3;
        this.modColor = new C02797_aCO(c02602_Yg.aRd);
    }

    public int id() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public C02602_Yg color() {
        return this.color;
    }

    public int textColor() {
        return this.textColor;
    }

    public int fireworkColor() {
        return this.fireworkColor;
    }

    public C02797_aCO modColor() {
        return this.modColor;
    }

    public static C02538_XV fromMc(Enum<?> enum_) {
        if (enum_ == null) {
            return null;
        }
        return VALUES[enum_.ordinal()];
    }

    public String toString() {
        return this.name;
    }

    static {
        VALUES = C02538_XV.values();
    }
}

