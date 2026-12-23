/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.badlion.a.C03579_aRa;
import net.badlion.a.C03581_aRc;
import net.badlion.a.C03590_aRl;

public class C03594_aRp {
    public final String cZZ;
    public final double bBN;
    public C03590_aRl daa;
    public String heldItem = null;
    public final int bBQ;
    public String skin = null;
    public final int level;
    public double dab;

    public C03594_aRp(JsonElement jsonElement) {
        JsonElement jsonElement2;
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        this.cZZ = jsonObject.get("type").getAsString();
        this.bBN = jsonObject.has("exp") ? jsonObject.get("exp").getAsDouble() : 0.0;
        this.daa = C03590_aRl.valueOf(jsonObject.get("tier").getAsString());
        if (jsonObject.has("heldItem") && !(jsonElement2 = jsonObject.get("heldItem")).isJsonNull()) {
            this.heldItem = jsonElement2.getAsString();
            if (this.daa != C03590_aRl.MYTHIC && C03581_aRc.cYS.contains(this.heldItem)) {
                this.daa = this.daa.rarer();
            }
        }
        int n = this.bBQ = jsonObject.has("candyUsed") ? jsonObject.get("candyUsed").getAsInt() : 0;
        if (jsonObject.has("skin") && !(jsonElement2 = jsonObject.get("skin")).isJsonNull()) {
            this.skin = jsonElement2.getAsString();
        }
        this.level = this.getLevel();
    }

    public C03594_aRp(String string, double d2, C03590_aRl c03590_aRl, String string2, int n, String string3) {
        this.cZZ = string;
        this.bBN = d2;
        this.daa = c03590_aRl;
        this.heldItem = string2;
        this.bBQ = n;
        this.skin = string3;
        this.level = this.getLevel();
    }

    private int getLevel() {
        int n = this.cZZ.equals("GOLDEN_DRAGON") ? 200 : 100;
        int n2 = C03579_aRa.cYD.get((Object)this.daa);
        if (this.cZZ.equals("BINGO")) {
            n2 = 0;
        }
        double d2 = this.bBN;
        double d3 = C03579_aRa.cYE[n2];
        int n3 = 1;
        this.dab = 0.0;
        while (d2 >= d3) {
            ++n2;
            d2 -= d3;
            this.dab += d3;
            if (++n3 >= n) break;
            d3 = C03579_aRa.cYE[n2];
        }
        int n4 = n3;
        while (n4 < n) {
            ++n4;
            this.dab += C03579_aRa.cYE[n2];
            ++n2;
        }
        return n3;
    }
}

