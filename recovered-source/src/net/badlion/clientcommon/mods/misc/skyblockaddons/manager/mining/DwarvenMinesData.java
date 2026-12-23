/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04614_asu;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06553_a;

@C02744_aBO
public class DwarvenMinesData {
    public static final List<C04614_asu> CRYSTAL_HOLLOW_GEMSTONES = Arrays.asList(C04614_asu.ROUGH_AMBER_GEM, C04614_asu.ROUGH_AMETHYST_GEM, C04614_asu.ROUGH_JADE_GEM, C04614_asu.ROUGH_JASPER_GEM, C04614_asu.ROUGH_AMETHYST_GEM, C04614_asu.ROUGH_RUBY_GEM, C04614_asu.ROUGH_SAPPHIRE_GEM, C04614_asu.ROUGH_TOPAZ_GEM);
    private int voltaDrops;
    private int sorrowDrops;
    private int plasmaDrops;
    private int ghostlyBoots;
    private int bagsOfCash;
    private final Map<C04614_asu, Integer> dropCount = new HashMap<C04614_asu, Integer>();
    private int glacitePowder;
    private int gemstonePowder;
    private int mithrilPowder;
    private boolean isTutorialCommisions = false;
    private Map<C04614_asu, State> automatonDrops = DwarvenMinesData.aOX();

    public int aOL() {
        return this.voltaDrops;
    }

    public void fK(int n) {
        this.voltaDrops = n;
    }

    public int aOM() {
        return this.sorrowDrops;
    }

    public void fL(int n) {
        this.sorrowDrops = n;
    }

    public int aON() {
        return this.plasmaDrops;
    }

    public void fM(int n) {
        this.plasmaDrops = n;
    }

    public int aOO() {
        return this.ghostlyBoots;
    }

    public void fN(int n) {
        this.ghostlyBoots = n;
    }

    public int aOP() {
        return this.bagsOfCash;
    }

    public void fO(int n) {
        this.bagsOfCash = n;
    }

    public void aOQ() {
        this.voltaDrops = 0;
        this.sorrowDrops = 0;
        this.plasmaDrops = 0;
        this.ghostlyBoots = 0;
        this.bagsOfCash = 0;
    }

    public int a(C04614_asu c04614_asu) {
        Integer n = this.dropCount.get((Object)c04614_asu);
        if (n == null) {
            n = 0;
            this.dropCount.put(c04614_asu, n);
        }
        return n;
    }

    public void c(C04614_asu c04614_asu) {
        Integer n = this.dropCount.get((Object)c04614_asu);
        if (n == null) {
            this.dropCount.put(c04614_asu, 1);
        } else {
            this.dropCount.put(c04614_asu, n + 1);
        }
    }

    public Map<C04614_asu, Integer> aOR() {
        return this.dropCount;
    }

    public int aOS() {
        return this.glacitePowder;
    }

    public void fP(int n) {
        this.glacitePowder = n;
    }

    public int aOT() {
        return this.gemstonePowder;
    }

    public void fQ(int n) {
        this.gemstonePowder = n;
    }

    public int aOU() {
        return this.mithrilPowder;
    }

    public void fR(int n) {
        this.mithrilPowder = n;
    }

    public void aOV() {
        this.dropCount.clear();
        this.gemstonePowder = 0;
        this.mithrilPowder = 0;
    }

    public Map<C04614_asu, State> aOW() {
        return this.automatonDrops;
    }

    public void w(Map<C04614_asu, State> map) {
        this.automatonDrops = map;
    }

    public static Map<C04614_asu, State> aOX() {
        HashMap<C04614_asu, State> hashMap = new HashMap<C04614_asu, State>();
        for (C04614_asu c04614_asu : C06553_a.bQX) {
            hashMap.put(c04614_asu, State.MISSING);
        }
        return hashMap;
    }

    public boolean aOY() {
        return this.isTutorialCommisions;
    }

    public void fE(boolean bl) {
        this.isTutorialCommisions = bl;
    }

    @C02746_aBQ
    public static enum State {
        MISSING,
        COLLECTED,
        GIVEN;

    }
}

