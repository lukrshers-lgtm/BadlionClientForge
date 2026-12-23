/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03119_aIS;

@C02744_aBO
public class C04039_aiB {
    public boolean success;
    public Map<String, N05161_b> members;

    @C02744_aBO
    public static class N05160_a {
        @SerializedName(value="donated_time")
        public long donatedTime;
        @SerializedName(value="featured_slot")
        public String featuredSlot;
        public C03119_aIS.N04114_l items;
        public boolean borrowing;
    }

    @C02744_aBO
    public static class N05161_b {
        public long value;
        public boolean appraisal;
        public Map<String, N05160_a> items = new HashMap<String, N05160_a>();
        public List<N05160_a> special = new ArrayList<N05160_a>();
        public transient double skyhelperMuseumNw;
        public transient double averageMuseumNw;
        public transient double binMuseumNw;
    }
}

