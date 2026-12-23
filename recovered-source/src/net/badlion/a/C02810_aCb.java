/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;

public enum C02810_aCb {
    KAPPA(":kappa:", "blc/textures/emotes/kappa.png", 40, 40),
    GAPPLE(":gapple:", "blc/textures/emotes/gapple.png", 40, 40),
    GG(":gg:", "blc/textures/emotes/gg.png", 40, 40),
    HYPE(":hype:", "blc/textures/emotes/hype.png", 40, 40),
    LION_HAPPY(":lionhappy:", "blc/textures/emotes/lionhappy.png", 40, 40),
    LION_JOY(":lionjoy:", "blc/textures/emotes/lionjoy.png", 40, 40),
    LION_LOL(":lionlol:", "blc/textures/emotes/lionlol.png", 40, 40),
    LION_SAD(":lionsad:", "blc/textures/emotes/lionsad.png", 40, 40),
    LION_TEAR(":liontear:", "blc/textures/emotes/liontear.png", 40, 40),
    POTION(":potion:", "blc/textures/emotes/potion.png", 40, 40),
    SWORD(":sword:", "blc/textures/emotes/sword.png", 40, 40);

    private C02474_WK resourceLocation;
    private String syntax;
    private int height;
    private int width;
    private static Map<String, C02810_aCb> syntaxMapping;
    private static Pattern pattern;

    private C02810_aCb(String string2, String string3, int n2, int n3) {
        this.syntax = string2;
        this.resourceLocation = C05125_db.jd.dY(string3);
        this.height = n2;
        this.width = n3;
    }

    public C02474_WK getResourceLocation() {
        return this.resourceLocation;
    }

    public String getSyntax() {
        return this.syntax;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public static C02810_aCb getBySyntax(String string) {
        return syntaxMapping.get(string);
    }

    public static C02810_aCb getFromWord(String string) {
        Matcher matcher = pattern.matcher(string);
        if (matcher.find()) {
            return syntaxMapping.get(matcher.group());
        }
        return null;
    }

    static {
        syntaxMapping = new HashMap<String, C02810_aCb>();
        pattern = Pattern.compile(":[a-zA-Z0-9_-]+:");
        for (C02810_aCb c02810_aCb : C02810_aCb.values()) {
            syntaxMapping.put(c02810_aCb.syntax, c02810_aCb);
        }
    }
}

