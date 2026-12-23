/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05239_fj;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06993_bZ;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@C02754_aBY(bpX="3.6.2")
public class C06837_y
extends C06681_bF {
    private static final ImmutableMap<String, N08391_b> bZM = ImmutableMap.builder().put((Object)N08391_b.SHARPENED_SWORDS.upgradeName, (Object)N08391_b.SHARPENED_SWORDS).put((Object)N08391_b.REINFORCED_ARMOR.upgradeName, (Object)N08391_b.REINFORCED_ARMOR).put((Object)N08391_b.MANIAC_MINER.upgradeName, (Object)N08391_b.MANIAC_MINER).put((Object)N08391_b.FORGE.upgradeName, (Object)N08391_b.FORGE).put((Object)N08391_b.HEAL_POOL.upgradeName, (Object)N08391_b.HEAL_POOL).put((Object)N08391_b.DRAGON_BUFF.upgradeName, (Object)N08391_b.DRAGON_BUFF).put((Object)N08391_b.DEADSHOT.upgradeName, (Object)N08391_b.DEADSHOT).build();
    private static final ImmutableMap<String, int[]> bZN = ImmutableMap.builder().put((Object)N08391_b.SHARPENED_SWORDS.upgradeName, (Object)new int[]{4}).put((Object)N08391_b.REINFORCED_ARMOR.upgradeName, (Object)new int[]{2, 4, 8, 16}).put((Object)N08391_b.MANIAC_MINER.upgradeName, (Object)new int[]{2, 4}).put((Object)N08391_b.FORGE.upgradeName, (Object)new int[]{2, 4, 6, 8}).put((Object)N08391_b.HEAL_POOL.upgradeName, (Object)new int[]{1}).put((Object)N08391_b.DRAGON_BUFF.upgradeName, (Object)new int[]{5}).put((Object)N08391_b.DEADSHOT.upgradeName, (Object)new int[]{1, 3, 5, 7}).build();
    private static final ImmutableMap<String, int[]> bZO = ImmutableMap.builder().put((Object)N08391_b.SHARPENED_SWORDS.upgradeName, (Object)new int[]{8}).put((Object)N08391_b.REINFORCED_ARMOR.upgradeName, (Object)new int[]{5, 10, 20, 30}).put((Object)N08391_b.MANIAC_MINER.upgradeName, (Object)new int[]{4, 6}).put((Object)N08391_b.FORGE.upgradeName, (Object)new int[]{4, 8, 12, 16}).put((Object)N08391_b.HEAL_POOL.upgradeName, (Object)new int[]{3}).put((Object)N08391_b.DRAGON_BUFF.upgradeName, (Object)new int[]{5}).put((Object)N08391_b.DEADSHOT.upgradeName, (Object)new int[]{3, 5, 7, 10}).build();
    private static final ImmutableList<String> bZP = ImmutableList.builder().add((Object[])new String[]{"Iron", "Gold", "Emerald", "Molten"}).build();
    private static final Pattern bZQ = Pattern.compile("(\u00a7r)?\u00a7a\\w{1,16} purchased \u00a7r\u00a76(?<name>\\w+ \\w+)(?<level> \\w{0,3})?\u00a7r");
    private static final Pattern bZR = Pattern.compile("(\u00a7r)?\u00a7a\\w{1,16} purchased \u00a7r\u00a76(?<name>[\\w \\-'!]+)\u00a7r");
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient MutableInt[] bEK = new MutableInt[30];
    @C02746_aBQ
    private final MutableBoolean hideWhenNoUpgrades = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean displayUpgradeCost = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showUpgrades = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO upgradesTitleColor = new C02797_aCO(-171);
    @C02746_aBQ
    private final C02797_aCO upgradeTextColor = new C02797_aCO();
    @C02746_aBQ
    private final MutableBoolean showTraps = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO trapsTitleColor = new C02797_aCO(-171);
    @C02746_aBQ
    private final C02797_aCO trapsTextColor = new C02797_aCO();
    @C02746_aBQ
    private final C02797_aCO upgradeColor = new C02797_aCO(-12211035);
    @C02746_aBQ
    private final C02797_aCO maxUpgradeColor = new C02797_aCO(-13447886);
    @C02746_aBQ
    private final MutableBoolean effectNames = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean romanNumerals = new MutableBoolean(false);
    @C02746_aBQ
    private final Set<N08391_b> excludedItems = new HashSet<N08391_b>();
    private final transient LinkedHashMap<N08391_b, N08390_a> bZS = new LinkedHashMap();
    private final transient LinkedList<String> bZT = new LinkedList();
    private transient boolean bZU;
    private transient boolean bZI;

    public C06837_y() {
        super(C01883_LC.cW("Upgrade Display"), C01883_LC.cW("Displays team upgrades for Bedwars"), "Bedwars Upgrade Display", false, C02618_Yw.HYPIXEL);
        this.a(C05284_gb.GRAPHICS);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.83138174f, 0.11275964f, 280.0f, 210.0f, 1920, 1080));
        for (int i = 0; i < this.bEK.length; ++i) {
            this.bEK[i] = new MutableInt(-1);
        }
        this.cdb = false;
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cot);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.HYPIXEL_CHANGE_LOCATION);
        super.init();
    }

    @Override
    public void reset() {
        this.hideWhenNoUpgrades.setValue(true);
        this.displayUpgradeCost.setValue(false);
        this.showUpgrades.setValue(true);
        this.upgradesTitleColor.setColor(-171);
        this.upgradesTitleColor.d(C02797_aCO.N03726_a.STATIC);
        this.upgradeTextColor.setColor(-1);
        this.upgradeTextColor.d(C02797_aCO.N03726_a.STATIC);
        this.showTraps.setValue(true);
        this.trapsTitleColor.setColor(-171);
        this.trapsTitleColor.d(C02797_aCO.N03726_a.STATIC);
        this.trapsTextColor.setColor(-1);
        this.trapsTextColor.d(C02797_aCO.N03726_a.STATIC);
        this.upgradeColor.setColor(-12211035);
        this.upgradeColor.d(C02797_aCO.N03726_a.STATIC);
        this.maxUpgradeColor.setColor(-13447886);
        this.maxUpgradeColor.d(C02797_aCO.N03726_a.STATIC);
        this.effectNames.setValue(false);
        this.romanNumerals.setValue(false);
        this.excludedItems.clear();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Hide When No Upgrades", new Object[0]), this.hideWhenNoUpgrades), new C02657_Zi(C01883_LC.b("Effect Names", new Object[0]), this.effectNames), new C02657_Zi(C01883_LC.b("Display Cost of Upgrades", new Object[0]), this.displayUpgradeCost), new C02657_Zi(C01883_LC.b("Display Upgrades", new Object[0]), this.showUpgrades), new C02657_Zi(C01883_LC.b("Display Traps", new Object[0]), this.showTraps));
        c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Upgrades Title", new Object[0]), this.upgradesTitleColor), new C02659_Zk(C01883_LC.b("Upgrades Text", new Object[0]), this.upgradeTextColor), new C02659_Zk(C01883_LC.b("Traps Title", new Object[0]), this.trapsTitleColor), new C02659_Zk(C01883_LC.b("Traps Text", new Object[0]), this.trapsTextColor), new C02659_Zk(C01883_LC.b("Upgrade Cost", new Object[0]), this.upgradeColor), new C02659_Zk(C01883_LC.b("Max Cost", new Object[0]), this.maxUpgradeColor));
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.ADVANCED);
        c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Roman Numeral Levels", new Object[0]), this.romanNumerals)});
        C02587_YR c02587_YR2 = c02587_YR.fi(C01883_LC.b("Excluded Upgrades", new Object[0]));
        for (N08391_b n08391_b : N08391_b.values()) {
            c02587_YR2.a((C02584_YO<?, ?>)new C02657_Zi(n08391_b.upgradeName, new MutableBoolean(this.excludedItems.contains((Object)n08391_b)), mutableBoolean -> {
                if (mutableBoolean.booleanValue()) {
                    this.excludedItems.add(n08391_b);
                } else {
                    this.excludedItems.remove((Object)n08391_b);
                }
            }));
        }
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
            return;
        }
        if (event instanceof C05165_eO && this.bZI) {
            String string;
            String string2;
            C05165_eO c05165_eO = (C05165_eO)event;
            String string3 = c05165_eO.kE().ajr();
            Matcher matcher = bZQ.matcher(string3);
            if (matcher.matches()) {
                boolean bl = false;
                String string4 = matcher.group("name");
                if (string4.toLowerCase(Locale.ROOT).contains("forge")) {
                    string4 = "Forge";
                    bl = true;
                }
                if (bZM.containsKey((Object)string4)) {
                    N08391_b n08391_b = (N08391_b)((Object)bZM.get((Object)string4));
                    String string5 = matcher.group("level");
                    int n = 0;
                    if (string5 != null) {
                        string5 = string5.replaceAll("\\s", "");
                        n = C06993_bZ.mF(string5);
                    } else {
                        string5 = "";
                    }
                    N08390_a n08390_a = this.bZS.get((Object)n08391_b);
                    if (n08390_a != null) {
                        n08390_a.bZW = string5;
                        n08390_a.level = bl ? n08390_a.level + 1 : n;
                    } else {
                        this.bZS.put(n08391_b, new N08390_a(n08391_b, string5, n));
                    }
                }
            }
            if ((matcher = bZR.matcher(string3)).matches() && ((string2 = matcher.group("name")).equals("It's a trap!") || string2.equals("Counter-Offensive Trap") || string2.equals("Alarm Trap") || string2.equals("Miner Fatigue Trap"))) {
                this.bZT.add(string2);
            }
            String string6 = string = C05125_db.getInstance().fr().is1_12AndUp() ? "" : "\u00a7r";
            if (string3.endsWith(" was set off!\u00a7r") || string3.toLowerCase(Locale.ROOT).startsWith(string + "\u00a7c\u00a7alarm trap set off by ") && !this.bZT.isEmpty()) {
                this.bZT.pop();
            }
        }
        if (event instanceof C05239_fj) {
            this.bdo();
            if (!this.bZS.isEmpty() || !this.bZT.isEmpty()) {
                this.bZS.clear();
                this.bZT.clear();
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        boolean bl2;
        this.upgradeColor.awr();
        this.upgradesTitleColor.awr();
        this.upgradeTextColor.awr();
        this.maxUpgradeColor.awr();
        this.trapsTitleColor.awr();
        this.trapsTextColor.awr();
        boolean bl3 = bl2 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm();
        if (this.gj(bl2)) {
            return;
        }
        if (!this.bZI || this.hideWhenNoUpgrades.booleanValue() && this.bZS.values().isEmpty() && this.bZT.isEmpty()) {
            return;
        }
        int n = 0;
        int n2 = 2;
        int n3 = 2;
        this.c(this.ayh(), this.showTraps.booleanValue() && this.showUpgrades.booleanValue() ? (float)this.ayg() : (float)(this.ayg() - 78), bl2);
        this.aUG.c(0.0f, 0.0f, this.ayh(), this.showTraps.booleanValue() && this.showUpgrades.booleanValue() ? (float)this.ayg() : (float)(this.ayg() - 78), this.graphicModeSettings.jg());
        if (this.showUpgrades.booleanValue()) {
            this.a(this.bEK[n++], (float)n3, (float)n2, C06942_ab.G(C01883_LC.b("Upgrades:", new Object[0]), 2), this.upgradesTitleColor);
            n2 += 9;
            if (!this.bZS.values().isEmpty()) {
                for (N08390_a object : this.bZS.values()) {
                    if (this.excludedItems.contains((Object)object.bZV)) continue;
                    this.a(this.bEK[n++], (float)n3, (float)n2, object.toString(), this.upgradeTextColor);
                    if (this.displayUpgradeCost.booleanValue()) {
                        int n4 = object.level;
                        if (object.bZV == N08391_b.FORGE) {
                            ++n4;
                        }
                        if (n4 < ((N08390_a)object).bZV.tiers) {
                            int n5 = this.bZU ? ((int[])bZN.get((Object)((N08390_a)object).bZV.upgradeName))[n4] : ((int[])bZO.get((Object)((N08390_a)object).bZV.upgradeName))[n4];
                            this.a(this.bEK[n++], n5 > 9 ? 115.0f : 120.0f, (float)n2, n5 + " \u2b06", this.upgradeColor);
                        } else {
                            this.a(this.bEK[n++], 125.0f, (float)n2, " \u2714", this.maxUpgradeColor);
                        }
                    }
                    n2 += 9;
                }
            } else {
                this.a(this.bEK[n++], (float)n3, (float)n2, C01883_LC.b("None", new Object[0]), this.upgradeTextColor);
            }
        }
        if (this.showTraps.booleanValue()) {
            n2 = this.showUpgrades.booleanValue() ? 65 : 0;
            this.a(this.bEK[n++], (float)n3, (float)n2, C06942_ab.G(C01883_LC.b("Traps:", new Object[0]), 2), this.trapsTitleColor);
            n2 += 9;
            if (!this.bZT.isEmpty()) {
                for (String string : this.bZT) {
                    this.a(this.bEK[n++], (float)n3, (float)n2, string, this.trapsTextColor);
                    n2 += 9;
                }
            } else {
                this.a(this.bEK[n], (float)n3, (float)n2, C01883_LC.b("None", new Object[0]), this.trapsTextColor);
            }
        }
        this.fe(bl2);
    }

    private boolean gj(boolean bl) {
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        if (!this.bZI && bl2) {
            this.fd(bl);
            this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
            this.a(this.bEK[0], 2.0f, 2.0f, C06942_ab.G(C01883_LC.b("Upgrades:", new Object[0]), 2), this.upgradesTitleColor);
            this.a(this.bEK[1], 2.0f, 11.0f, "Reinforced Armor " + (this.romanNumerals.booleanValue() ? "III" : "3"), this.upgradeTextColor);
            if (this.displayUpgradeCost.booleanValue()) {
                this.a(this.bEK[2], 115.0f, 11.0f, "16 \u2714", this.upgradeColor);
            }
            this.a(this.bEK[3], 2.0f, 20.0f, "Molten Forge", this.upgradeTextColor);
            this.a(this.bEK[4], 2.0f, 29.0f, C06942_ab.G(C01883_LC.b("Traps:", new Object[0]), 2), this.trapsTitleColor);
            this.fe(bl);
            return true;
        }
        return false;
    }

    private void bdo() {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        if (this.isEnabled() && n04287_b != null && n04287_b.beM() != null && n04287_b.bEl() != null && n04287_b.bEl().equalsIgnoreCase("bedwars")) {
            if (n04287_b.getMode() != null) {
                String string = n04287_b.getMode().toLowerCase(Locale.ROOT);
                if (string.contains("_eight_one") || string.contains("_eight_two")) {
                    this.bZU = true;
                    this.bZI = true;
                } else if (string.contains("_four_three") || string.contains("_four_four") || string.contains("_two_four")) {
                    this.bZU = false;
                    this.bZI = true;
                }
            }
        } else {
            this.bZI = false;
        }
    }

    @C02744_aBO
    private static enum N08391_b {
        SHARPENED_SWORDS("Sharpened Swords", "Sharpness", 0),
        REINFORCED_ARMOR("Reinforced Armor", "Protection", 4),
        MANIAC_MINER("Maniac Miner", "Haste", 2),
        FORGE("Forge", "Resources", 4),
        HEAL_POOL("Heal Pool", "Regeneration", 0),
        DRAGON_BUFF("Dragon Buff", "Dragon Buff", 0),
        DEADSHOT("DeadShot", "Damage", 4);

        final String upgradeName;
        final String effect;
        final int tiers;

        private N08391_b(String string2, String string3, int n2) {
            this.upgradeName = string2;
            this.effect = string3;
            this.tiers = n2;
        }
    }

    private class N08390_a {
        private final N08391_b bZV;
        private String bZW;
        private int level;

        N08390_a(N08391_b n08391_b, String string, int n) {
            this.bZV = n08391_b;
            this.bZW = string;
            this.level = n;
        }

        public String toString() {
            boolean bl;
            String string = C06837_y.this.effectNames.booleanValue() ? this.bZV.effect : this.bZV.upgradeName;
            boolean bl2 = bl = this.bZV == N08391_b.FORGE;
            if (bl) {
                if (this.level > bZP.size()) {
                    this.level = bZP.size() - 1;
                }
                string = (String)bZP.get(this.level) + " " + string;
            }
            return string + " " + (bl ? "" : (C06837_y.this.romanNumerals.booleanValue() ? this.bZW : (this.level != 0 ? Integer.valueOf(this.level) : "")));
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N08390_a n08390_a = (N08390_a)object;
            return this.bZV.equals((Object)n08390_a.bZV);
        }

        public int hashCode() {
            return this.bZV.hashCode();
        }
    }
}

