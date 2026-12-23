/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04324_anV {
    public List<N05496_a> allProfiles;

    @C02744_aBO
    public static class N05497_b {
        public String playerId;
        public boolean exMember;
    }

    @C02744_aBO
    public static class N05496_a {
        public String profileId;
        public JsonObject communityUpgrades;
        public JsonObject thePlayer;
        public Map<String, N05497_b> members;
        public String gameMode;
        public JsonObject banking;
        public String cuteName;
        public boolean selected;
    }
}

