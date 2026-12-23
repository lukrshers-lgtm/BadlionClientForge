/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03125_aIY {
    public boolean success;
    public N04138_a data = new N04138_a();

    @C02744_aBO
    public static class N04139_b {
        public String effect;
        public Integer level;
        public JsonArray modifiers;
        public Integer ticksRemaining;
        public Boolean infinite;
    }

    @C02744_aBO
    public static class N04140_c {
        public List<N04139_b> activePotionEffects = new ArrayList<N04139_b>();
        public List<N04139_b> disabledPotionEffects = new ArrayList<N04139_b>();
        public List<N04139_b> pausedPotionEffects = new ArrayList<N04139_b>();
    }

    @C02744_aBO
    public static class N04141_d {
        public String profileId;
        public String cuteName;
        public boolean selected;
        public N04140_c self;
    }

    @C02744_aBO
    public static class N04138_a {
        public List<N04141_d> profiles = new ArrayList<N04141_d>();
    }
}

