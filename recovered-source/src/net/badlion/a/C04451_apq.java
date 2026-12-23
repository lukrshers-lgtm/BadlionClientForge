/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04450_app;
import net.badlion.a.C04574_asG;

public enum C04451_apq {
    RUBY("Ruby", "\u2764", C02489_WZ.RED),
    AMETHYST("Amethyst", "\u2748", C02489_WZ.DARK_PURPLE),
    JADE("Jade", "\u2618", C02489_WZ.GREEN),
    SAPPHIRE("Sapphire", "\u270e", C02489_WZ.AQUA),
    AMBER("Amber", "\u2e15", C02489_WZ.GOLD),
    TOPAZ("Topaz", "\u2727", C02489_WZ.YELLOW),
    JASPER("Jasper", "\u2741", C02489_WZ.LIGHT_PURPLE),
    OPAL("Opal", "\u2742", C02489_WZ.WHITE),
    ONYX("Onyx", "\u2623", C02489_WZ.BLACK),
    CITRINE("Citrine", "\u2618", C02489_WZ.DARK_RED),
    PERIDOT("Peridot", "\u2618", C02489_WZ.DARK_GREEN),
    AQUAMARINE("Aquamarine", "\u03b1", C02489_WZ.DARK_AQUA);

    private final String name;
    private final String character;
    private final C02489_WZ color;

    private C04451_apq(String string2, String string3, C02489_WZ c02489_WZ) {
        this.name = string2;
        this.character = string3;
        this.color = c02489_WZ;
    }

    public String getName() {
        return this.name;
    }

    public String getCharacter() {
        return this.character;
    }

    public C02489_WZ getColor() {
        return this.color;
    }

    public static double getGemstoneStats(C04451_apq c04451_apq, C04450_app c04450_app, C04574_asG c04574_asG) {
        if (c04574_asG == null) {
            return -1.0;
        }
        Map<C04450_app, Map<C04451_apq, List<String>>> map = C04083_ait.bhN.aPh();
        if (map == null || map.isEmpty()) {
            return -1.0;
        }
        Map<C04451_apq, List<String>> map2 = map.get((Object)c04450_app);
        if (map2 == null || map.isEmpty()) {
            return -1.0;
        }
        List<String> list = map2.get((Object)c04451_apq);
        String string = null;
        if (list != null) {
            for (String string2 : list) {
                if (!string2.startsWith(c04574_asG.name())) continue;
                string = string2.split(":")[1];
            }
        }
        if (string == null) {
            return -1.0;
        }
        try {
            return Double.parseDouble(string);
        }
        catch (NumberFormatException numberFormatException) {
            return -1.0;
        }
    }
}

