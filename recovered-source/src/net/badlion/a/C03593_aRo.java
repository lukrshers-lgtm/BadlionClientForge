/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParser
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.C03543_aQS;
import net.badlion.a.C03588_aRj;
import net.badlion.a.C03589_aRk;
import net.badlion.a.C03592_aRn;
import net.badlion.a.C03594_aRp;
import net.badlion.a.C03598_aRt;
import net.badlion.a.C03599_aRu;

public class C03593_aRo {
    private static final JsonParser cZl = new JsonParser();
    private static final String[] cZm = new String[]{"drill_part_upgrade_module", "drill_part_fuel_tank", "drill_part_engine"};
    public final String cZn;
    public final int count;
    public final String name;
    public final C03592_aRn cZo;
    public final String cZp;
    public final int cZq;
    public final int cZr;
    public final int cZs;
    public final int cZt;
    public final int cZu;
    public final int cZv;
    public final int cZw;
    public final int cZx;
    public final List<C03589_aRk> cZy;
    public final String uuid;
    public final List<String> cZz;
    public final boolean cZA;
    public final String skin;
    public final Long cZB;
    public final Integer cZC;
    public final Integer cZD;
    public final Integer cZE;
    public final List<C03588_aRj> attributes;
    public final int cZF;
    public final int cZG;
    public final int cZH;
    public final String cZI;
    public final String cZJ;
    public final C03594_aRp cZK;
    public final boolean cZL;
    public final int cZM;
    public final String cZN;
    public final String cZO;
    public final int cZP;
    public final int cZQ;
    public final boolean cZR;
    public final List<String> cZS;
    public final List<Integer> cZT;
    public final boolean cZU;
    public final C03598_aRt cZV;
    public final int cZW;
    public final boolean cZX;
    public int cZY;

    /*
     * WARNING - void declaration
     */
    public C03593_aRo(C03598_aRt c03598_aRt, C03543_aQS c03543_aQS) {
        void var10_14;
        String string2;
        Object object2;
        C03598_aRt c03598_aRt2 = c03598_aRt.ej("tag") ? c03598_aRt.nr("tag") : c03598_aRt;
        C03598_aRt c03598_aRt3 = c03598_aRt2.nr("ExtraAttributes");
        C03598_aRt c03598_aRt4 = c03598_aRt2.nr("display");
        this.cZn = c03598_aRt3.getString("id", null);
        if (this.cZn == null) {
            throw new IllegalStateException("Skyblock item does not have 'id' field!");
        }
        this.count = c03598_aRt.b("Count", (byte)1);
        this.name = c03598_aRt4.getString("Name", null);
        if (this.name == null) {
            throw new IllegalStateException("Skyblock item does not have 'name' field!");
        }
        C03598_aRt c03598_aRt5 = c03598_aRt3.nr("runes");
        Set<String> set = c03598_aRt5.getKeys();
        if (set.isEmpty()) {
            this.cZo = null;
        } else {
            object2 = set.iterator().next();
            this.cZo = new C03592_aRn((String)object2, c03598_aRt5.a((String)object2, 0));
        }
        this.cZp = c03598_aRt3.getString("modifier", null);
        this.cZq = c03598_aRt3.a("rarity_upgrades", 0);
        this.cZr = c03598_aRt3.a("art_of_war_count", 0);
        this.cZs = c03598_aRt3.a("artOfPeaceApplied", 0);
        this.cZt = c03598_aRt3.a("jalapeno_book", 0);
        this.cZv = c03598_aRt3.a("farming_for_dummies_count", 0);
        this.cZu = Math.min(10, c03598_aRt3.a("hot_potato_count", 0));
        this.cZw = Math.max(0, c03598_aRt3.a("hot_potato_count", 0) - 10);
        this.cZx = Math.max(c03598_aRt3.a("dungeon_item_level", 0), c03598_aRt3.a("upgrade_level", 0));
        this.cZy = new ArrayList<C03589_aRk>();
        object2 = c03598_aRt3.nr("enchantments");
        for (String object3 : object2.getKeys()) {
            this.cZy.add(new C03589_aRk(object3.toUpperCase(Locale.ROOT), object2.a(object3, 0)));
        }
        this.uuid = c03598_aRt3.getString("uuid", null);
        this.cZz = c03598_aRt3.ns("ability_scroll");
        this.cZA = c03598_aRt3.c("donated_museum", false);
        this.skin = c03598_aRt3.getString("skin", null);
        this.cZB = c03598_aRt3.getLong("price", null);
        this.cZC = c03598_aRt3.a("auction", (Integer)null);
        this.cZD = c03598_aRt3.a("bid", (Integer)null);
        this.cZE = c03598_aRt3.a("winning_bid", (Integer)null);
        this.attributes = new ArrayList<C03588_aRj>();
        C03598_aRt c03598_aRt6 = c03598_aRt3.nr("attributes");
        for (String string2 : c03598_aRt6.getKeys()) {
            this.attributes.add(new C03588_aRj(string2.toUpperCase(Locale.ROOT), c03598_aRt6.a(string2, 0)));
        }
        this.cZF = c03598_aRt3.a("wood_singularity_count", 0);
        this.cZG = c03598_aRt3.a("tuned_transmission", 0);
        this.cZH = c03598_aRt3.a("thunder_charge", 0);
        String string3 = c03598_aRt3.getString("dye_item", null);
        if (string3 != null) {
            String string4 = string3.toUpperCase(Locale.ROOT);
        }
        this.cZI = var10_14;
        string2 = c03598_aRt3.getString("talisman_enrichment", null);
        if (string2 != null) {
            string2 = string2.toUpperCase(Locale.ROOT);
        }
        this.cZJ = string2;
        String string5 = c03598_aRt3.getString("petInfo", null);
        if (string5 != null) {
            JsonElement jsonElement = cZl.parse(string5);
            this.cZK = new C03594_aRp(jsonElement);
        } else {
            this.cZK = null;
        }
        boolean bl = false;
        List list = c03598_aRt4.ns("Lore");
        boolean bl2 = false;
        if (!list.isEmpty()) {
            String string6 = (String)list.get(list.size() - 1);
            bl = string6.contains("ACCESSORY") || string6.contains("HATCESSORY");
            for (String string7 : list) {
                if (!string7.contains("Soulbound")) continue;
                bl2 = true;
                break;
            }
        }
        this.cZU = bl2;
        this.cZL = bl;
        this.cZM = c03598_aRt3.a("new_years_cake", -999);
        this.cZN = c03598_aRt3.getString("party_hat_color", null);
        this.cZO = c03598_aRt3.getString("party_hat_emoji", null);
        this.cZP = c03598_aRt3.a("edition", -1);
        this.cZQ = c03598_aRt3.a("mana_disintegrator_count", 0);
        this.cZR = c03598_aRt3.c("ethermerge", false);
        this.cZS = new ArrayList<String>();
        for (String string8 : cZm) {
            String string9 = c03598_aRt3.getString(string8, null);
            if (string9 == null) continue;
            this.cZS.add(string9.toUpperCase(Locale.ROOT));
        }
        this.cZT = new ArrayList<Integer>();
        byte[] byArray = c03598_aRt3.getByteArray("new_year_cake_bag_data");
        if (byArray != null) {
            C03599_aRu c03599_aRu = new C03599_aRu(c03543_aQS.e(byArray), c03543_aQS);
            List<C03598_aRt> list2 = c03599_aRu.nt("i");
            for (C03598_aRt c03598_aRt7 : list2) {
                int n = c03598_aRt7.nr("tag").nr("ExtraAttributes").a("new_years_cake", -999);
                if (n == -999) continue;
                this.cZT.add(n);
            }
        }
        this.cZV = c03598_aRt3.nr("gems");
        this.cZW = c03598_aRt3.a("item_tier", 0);
        this.cZX = c03598_aRt3.c("is_shiny", false);
        this.cZY = c03598_aRt3.a("pickonimbus_durability", 0);
    }
}

