/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04087_aix {
    public boolean success = false;
    public N05221_b data = new N05221_b();

    public static class N05220_a {
        public List<C02555_Xm> lore = null;
        public float width = 0.0f;
    }

    @C02744_aBO
    public static class N05222_c {
        public String name = "";
        public String lore = "";
        public List<Double> tiers = new ArrayList<Double>();
        public double progress = 0.0;
        public boolean unlocked = false;
        public transient N05220_a cached = new N05220_a();
    }

    @C02744_aBO
    public static class N05221_b {
        public int id = 0;
        public boolean isBingoActive = false;
        public int points = 0;
        public List<N05222_c> goals = new ArrayList<N05222_c>();
    }
}

