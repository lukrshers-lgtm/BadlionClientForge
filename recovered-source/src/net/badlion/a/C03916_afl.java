/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04615_asv;

public class C03916_afl {
    private final C04615_asv enchant;
    private final String customEnchantName;
    private final C02797_aCO defaultColor;
    private final C02797_aCO maxColor;
    private final C02797_aCO hyperMaxColor;
    private final int maxLevel;
    private final int bbb;
    private final boolean bbc;
    private final Pattern pattern;

    public C03916_afl(C04615_asv c04615_asv, String string, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, int n, int n2, boolean bl) {
        this.enchant = c04615_asv;
        this.customEnchantName = string;
        this.defaultColor = c02797_aCO;
        this.maxColor = c02797_aCO2;
        this.hyperMaxColor = c02797_aCO3;
        this.maxLevel = n;
        this.bbb = n2;
        this.bbc = bl;
        this.pattern = this.enchant != C04615_asv.CUSTOM ? this.enchant.getPattern() : Pattern.compile("(?:, |^)(?<enchantName>" + this.customEnchantName + ") ([0-9IVXLCDM]+(?:,|))");
    }

    public C04615_asv axa() {
        return this.enchant;
    }

    public boolean eT(int n) {
        return n >= this.bbb && this.bbc;
    }

    public Pattern getPattern() {
        return this.pattern;
    }

    public C02797_aCO eU(int n) {
        if (n >= this.bbb) {
            return this.hyperMaxColor;
        }
        if (n >= this.maxLevel) {
            return this.maxColor;
        }
        return this.defaultColor;
    }

    public String getDisplayName() {
        if (this.enchant == C04615_asv.CUSTOM) {
            return this.customEnchantName;
        }
        return this.enchant.getDisplayName();
    }
}

