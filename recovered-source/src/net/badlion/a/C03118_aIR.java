/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03118_aIR {
    public boolean success = false;
    public N04097_b data = new N04097_b();

    @C02744_aBO
    public static class N04096_a {
        public String name = null;
        public List<String> lore = null;
    }

    @C02744_aBO
    public static class N04097_b {
        public boolean found = false;
        public int currentLevel = 0;
        public int totalSecrets = 0;
        public List<N04096_a> currentArmor = new ArrayList<N04096_a>();
        public boolean hasWitherSword = false;
        public String witherSword = "";
        public boolean hasJuju = false;
        public boolean hasTerminator = false;
        public List<String> witherSwordLore = new ArrayList<String>();
        public List<String> jujuLore = new ArrayList<String>();
        public List<String> terminatorLore = new ArrayList<String>();
        public Map<String, Double> floorCompletions = new HashMap<String, Double>();
        public Map<String, Double> fastestTimes = new HashMap<String, Double>();
    }
}

