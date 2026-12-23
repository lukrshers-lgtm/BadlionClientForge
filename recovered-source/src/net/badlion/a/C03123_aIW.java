/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03123_aIW {
    public boolean success = true;
    public N04134_b data = new N04134_b();

    @C02744_aBO
    public static class N04135_c {
        public int mithril = 0;
        public int totalMithril = 0;
        public int gemstones = 0;
        public int totalGemstones = 0;
    }

    @C02744_aBO
    public static class N04133_a {
        public String state = "NOT_FOUND";
        @SerializedName(value="total_placed")
        public int totalPlaced = 0;
    }

    @C02744_aBO
    public static class N04134_b {
        public boolean found = false;
        public int currentLevel = 0;
        public double expPercent = 0.0;
        public double currentExperience = 0.0;
        public double requiredExperience = 3000.0;
        public Map<String, Object> treePerks = new HashMap<String, Object>();
        public Map<String, N04133_a> crystals = new HashMap<String, N04133_a>();
        public N04135_c powder = new N04135_c();
    }
}

