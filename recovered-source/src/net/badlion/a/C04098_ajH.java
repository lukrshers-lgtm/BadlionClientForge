/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.common.collect.BiMap;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04098_ajH {
    public List<String> weapons = new ArrayList<String>();
    public List<String> armor = new ArrayList<String>();
    public List<String> rarities = new ArrayList<String>();
    public List<String> special = new ArrayList<String>();
    @SerializedName(value="armor_to_id")
    public Map<String, String> armorToId = new HashMap<String, String>();
    public Map<String, String> children = new HashMap<String, String>();
    public transient BiMap<String, String> parent = null;
    @SerializedName(value="max_values")
    public N05234_a maxValues = new N05234_a();

    @C02744_aBO
    public static class N05234_a {
        public int total;
        public int weapons;
        public int armor;
        public int rarities;
        public int special;
    }
}

