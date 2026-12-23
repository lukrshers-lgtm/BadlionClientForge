/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04041_aiD {
    public boolean success;
    public Map<String, N05165_b> data;

    @C02744_aBO
    public static class N05164_a {
        public double runeCraftingExp;
        public double combatExp;
        public double miningExp;
        public double alchemyExp;
        public double farmingExp;
        public double tamingExp;
        public double enchantingExp;
        public double fishingExp;
        public double foragingExp;
        public double carpentryExp;
    }

    @C02744_aBO
    public static class N05167_d {
        public int tier;
        public double value;
    }

    @C02744_aBO
    public static class N05166_c {
        public String name;
        public List<N05167_d> stats;
    }

    @C02744_aBO
    public static class N05165_b {
        public double petMilestoneOresMined;
        public double petMilestoneSeaCreaturesKilled;
        public List<N05166_c> slayerBosses;
        public N05164_a skillProgress;
    }
}

