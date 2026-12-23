/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C04574_asG;
import org.jetbrains.annotations.Nullable;

public class C04312_anJ {
    @SerializedName(value="pet_rarity_offset")
    public Map<C04574_asG, Integer> bBD = new HashMap<C04574_asG, Integer>();
    @SerializedName(value="pet_levels")
    public List<Integer> bBE = new ArrayList<Integer>();
    @SerializedName(value="custom_pet_leveling")
    public Map<String, N05480_a> bBF = new HashMap<String, N05480_a>();
    @SerializedName(value="pet_types")
    public Map<String, String> bBG = new HashMap<String, String>();
    @SerializedName(value="id_to_display_name")
    public Map<String, String> bBH = new HashMap<String, String>();
    @SerializedName(value="pet_item_display_name_to_id")
    public Map<String, String> bBI = new HashMap<String, String>();

    public static class N05480_a {
        @SerializedName(value="type")
        @Nullable
        public Integer bBJ;
        @SerializedName(value="max_level")
        @Nullable
        public Integer bBK;
        @SerializedName(value="xp_multiplier")
        @Nullable
        public Float bBL;
        @SerializedName(value="pet_levels")
        @Nullable
        public int[] bBM;
    }
}

