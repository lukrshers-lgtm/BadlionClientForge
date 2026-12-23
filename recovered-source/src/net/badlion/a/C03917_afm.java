/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04615_asv;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@C02744_aBO
public class C03917_afm {
    private final MutableBoolean enabled = new MutableBoolean(true);
    private final MutableBoolean customDefaultColor = new MutableBoolean(false);
    private final MutableBoolean customMaxColor = new MutableBoolean(false);
    private final MutableBoolean customHypermaxColor = new MutableBoolean(false);
    private final C02797_aCO defaultColor;
    private final C02797_aCO maxColor;
    private final C02797_aCO hyperMaxColor;
    private final MutableInt maxLevel;
    private final MutableInt hypermaxlevel;
    private final MutableBoolean makeHypermaxBold = new MutableBoolean(true);
    private C04615_asv enchant;
    private String customEnchantName = "";

    public C03917_afm(C04615_asv c04615_asv) {
        this.enchant = c04615_asv;
        this.maxLevel = new MutableInt(c04615_asv.getMaxLevel());
        this.hypermaxlevel = new MutableInt(c04615_asv.getHypermaxLevel());
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        this.defaultColor = c04083_ait.globalColor.brl();
        this.maxColor = c04083_ait.globalMaxColor.brl();
        this.hyperMaxColor = c04083_ait.globalHyperMaxColor.brl();
    }

    public String getName() {
        if (this.enchant != C04615_asv.CUSTOM) {
            return this.enchant.getDisplayName();
        }
        return this.customEnchantName;
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public C02797_aCO axb() {
        return this.defaultColor;
    }

    public C02797_aCO axc() {
        return this.maxColor;
    }

    public C02797_aCO axd() {
        return this.hyperMaxColor;
    }

    public MutableBoolean axe() {
        return this.customDefaultColor;
    }

    public MutableBoolean axf() {
        return this.customMaxColor;
    }

    public MutableBoolean axg() {
        return this.customHypermaxColor;
    }

    public MutableInt axh() {
        return this.maxLevel;
    }

    public MutableInt axi() {
        return this.hypermaxlevel;
    }

    public MutableBoolean axj() {
        return this.makeHypermaxBold;
    }

    public C04615_asv axa() {
        return this.enchant;
    }

    public void a(C04615_asv c04615_asv) {
        this.enchant = c04615_asv;
    }

    public String axk() {
        return this.customEnchantName;
    }

    public void fN(String string) {
        this.customEnchantName = string;
    }
}

