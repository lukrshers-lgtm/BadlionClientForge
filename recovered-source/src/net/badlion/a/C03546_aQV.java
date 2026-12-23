/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C03542_aQR;
import net.badlion.a.C03544_aQT;
import net.badlion.a.C03549_aQY;
import net.badlion.a.C03550_aQZ;
import net.badlion.a.C03580_aRb;
import net.badlion.a.C03582_aRd;
import net.badlion.a.C03583_aRe;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03586_aRh;
import net.badlion.a.C03587_aRi;
import net.badlion.a.C03588_aRj;
import net.badlion.a.C03589_aRk;
import net.badlion.a.C03593_aRo;
import net.badlion.a.C03595_aRq;
import net.badlion.a.C03600_aRv;

public class C03546_aQV {
    private static final Pattern cXS = Pattern.compile("^(|HOT_|FIERY_|BURNING_|INFERNAL_)(AURORA|CRIMSON|TERROR|HOLLOW|FERVOR)_HELMET$");
    private static final Pattern cXT = Pattern.compile("^(|HOT_|FIERY_|BURNING_|INFERNAL_)(AURORA|CRIMSON|TERROR|HOLLOW|FERVOR)(_HELMET|_CHESTPLATE|_LEGGINGS|_BOOTS)$");
    private static final Pattern cXU = Pattern.compile("^(HOT_|FIERY_|BURNING_|INFERNAL_)");
    private final C03542_aQR cXR;
    private final C03544_aQT cXK;

    public C03546_aQV(C03542_aQR c03542_aQR) {
        this.cXR = c03542_aQR;
        this.cXK = c03542_aQR.bJR();
    }

    public C03587_aRi a(C03593_aRo c03593_aRo, C03584_aRf c03584_aRf) {
        if (c03593_aRo.cZn.equals("PET") && c03593_aRo.cZK != null) {
            return this.cXR.bJT().a(c03593_aRo.cZK, c03584_aRf);
        }
        C03595_aRq c03595_aRq = this.cXR.nq(c03593_aRo.cZn);
        C03587_aRi c03587_aRi = new C03587_aRi(c03593_aRo.name, c03593_aRo.cZA || c03593_aRo.cZU, c03584_aRf);
        double d2 = this.a(c03593_aRo, c03587_aRi);
        this.l(c03593_aRo, c03587_aRi);
        this.m(c03593_aRo, c03587_aRi);
        this.a(d2, c03593_aRo, c03587_aRi);
        this.b(d2, c03593_aRo, c03587_aRi);
        this.b(c03593_aRo, c03587_aRi);
        this.c(c03593_aRo, c03587_aRi);
        this.a(c03587_aRi, c03593_aRo.cZF, "WOOD_SINGULARITY", C03586_aRh.WOOD_SINGULARITY, 0.5);
        this.a(c03587_aRi, c03593_aRo.cZG, "TRANSMISSION_TUNER", C03586_aRh.TRANSMISSION_TUNER, 0.7);
        this.a(c03587_aRi, c03593_aRo.cZQ, "MANA_DISINTEGRATOR", C03586_aRh.MANA_DISINTEGRATOR, 0.8);
        this.d(c03593_aRo, c03587_aRi);
        this.e(c03593_aRo, c03587_aRi);
        this.a(c03587_aRi, c03593_aRo.cZu, "HOT_POTATO_BOOK", C03586_aRh.HOT_POTATO_BOOK, 1.0);
        this.a(c03587_aRi, c03593_aRo.cZw, "FUMING_POTATO_BOOK", C03586_aRh.FUMING_POTATO_BOOK, 0.6);
        this.f(c03593_aRo, c03587_aRi);
        this.a(c03587_aRi, c03593_aRo.cZr, "THE_ART_OF_WAR", C03586_aRh.ART_OF_WAR, 0.6);
        this.a(c03587_aRi, c03593_aRo.cZs, "THE_ART_OF_PEACE", C03586_aRh.ART_OF_PEACE, 0.8);
        this.a(c03587_aRi, c03593_aRo.cZt, "JALAPENO_BOOK", C03586_aRh.JALAPENO_BOOK, 0.8);
        this.a(c03587_aRi, c03593_aRo.cZv, "FARMING_FOR_DUMMIES", C03586_aRh.FARMING_FOR_DUMMIES, 0.5);
        this.g(c03593_aRo, c03587_aRi);
        this.a(c03593_aRo, c03595_aRq, c03587_aRi);
        this.b(c03593_aRo, c03595_aRq, c03587_aRi);
        this.h(c03593_aRo, c03587_aRi);
        this.c(c03593_aRo, c03595_aRq, c03587_aRi);
        this.i(c03593_aRo, c03587_aRi);
        this.j(c03593_aRo, c03587_aRi);
        this.a(c03587_aRi, c03593_aRo.cZR ? 1 : 0, "ETHERWARP_CONDUIT", C03586_aRh.ETHERWARP_CONDUIT, 1.0);
        this.k(c03593_aRo, c03587_aRi);
        return c03587_aRi;
    }

    private double a(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        int n;
        double d2;
        String string = c03593_aRo.cZn;
        if (c03593_aRo.skin != null) {
            String string2 = string + "_SKINNED_" + c03593_aRo.skin;
            d2 = this.cXK.getPrice(string);
            double d3 = this.cXK.getPrice(string2);
            if (d3 > d2) {
                string = string2;
            }
        }
        if ((string.equals("RUNE") || string.equals("UNIQUE_RUNE")) && c03593_aRo.cZo != null) {
            string = "RUNE_" + c03593_aRo.cZo.name + "_" + c03593_aRo.cZo.level;
        }
        if (string.equals("NEW_YEAR_CAKE")) {
            string = "NEW_YEAR_CAKE_" + c03593_aRo.cZM;
        }
        if (string.startsWith("PARTY_HAT_CRAB") && c03593_aRo.cZN != null) {
            string = string + "_" + c03593_aRo.cZN.toUpperCase(Locale.ROOT);
        }
        if (string.startsWith("PARTY_HAT_SLOTH") && c03593_aRo.cZO != null) {
            string = string + "_" + c03593_aRo.cZO.toUpperCase(Locale.ROOT);
        }
        if (string.equals("DCTR_SPACE_HELM") && c03593_aRo.cZP != -1) {
            string = "DCTR_SPACE_HELM_EDITIONED";
        }
        if (c03593_aRo.cZX && this.cXK.getPrice(string + "_SHINY") != 0.0) {
            string = string + "_SHINY";
        }
        if (string.startsWith("STARRED_") && this.cXK.getPrice(string) != 0.0 && this.cXK.getPrice(string.substring(n = "STARRED_".length())) != 0.0) {
            string = string.substring(n);
        }
        boolean bl = true;
        d2 = 0.0;
        if (c03593_aRo.cZE != null) {
            if (string.equals("MIDAS_SWORD") && c03593_aRo.cZE >= 50000000) {
                string = "MIDAS_SWORD_50M";
            } else if (string.equals("MIDAS_STAFF") && c03593_aRo.cZE >= 100000000) {
                string = "MIDAS_STAFF_100M";
            } else if (string.equals("MIDAS_SWORD") || string.equals("MIDAS_STAFF")) {
                d2 = c03593_aRo.cZE.intValue();
                bl = false;
                c03587_aRi.a(d2 * (double)c03593_aRo.count * 1.0, C03586_aRh.WINNING_BID, c03593_aRo.count, string);
            }
        }
        if (string.equals("ENCHANTED_BOOK") && !c03593_aRo.cZy.isEmpty()) {
            bl = false;
            d2 = 0.0;
        }
        if (bl) {
            d2 = this.cXK.getPrice(string) * (double)c03593_aRo.count;
            c03587_aRi.a(d2, C03586_aRh.BASE_PRICE, c03593_aRo.count, string);
        } else {
            c03587_aRi.a(0.0, C03586_aRh.BASE_PRICE, c03593_aRo.count, string);
        }
        return d2;
    }

    private void a(double d2, C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (d2 != 0.0) {
            return;
        }
        List<String> list = C03582_aRd.cYT.get(c03593_aRo.cZn);
        if (list == null) {
            return;
        }
        for (String string : list) {
            C03595_aRq.N04652_c n04652_c;
            C03595_aRq c03595_aRq = this.cXR.nq(string);
            if (c03595_aRq == null) continue;
            List<List<C03595_aRq.N04651_b>> list2 = c03595_aRq.dae;
            if (list2 != null) {
                double d3 = this.aU(list2);
                c03587_aRi.a(d3, C03586_aRh.STARS, list2.size(), string);
            }
            if ((n04652_c = c03595_aRq.daf) == null) continue;
            double d4 = this.aV(n04652_c.dah);
            if (string.equals(list.get(list.size() - 1))) {
                d4 += this.cXK.getPrice(string);
            }
            c03587_aRi.a(d4, C03586_aRh.PRESTIGE, 1, string);
        }
    }

    private void a(C03587_aRi c03587_aRi, C03586_aRh c03586_aRh, List<List<C03595_aRq.N04651_b>> list) {
        for (List<C03595_aRq.N04651_b> list2 : list) {
            for (C03595_aRq.N04651_b n04651_b : list2) {
                this.a(c03587_aRi, c03586_aRh, n04651_b);
            }
        }
    }

    private double aU(List<List<C03595_aRq.N04651_b>> list) {
        double d2 = 0.0;
        for (List<C03595_aRq.N04651_b> list2 : list) {
            for (C03595_aRq.N04651_b n04651_b : list2) {
                d2 += this.a(n04651_b);
            }
        }
        return d2;
    }

    private double aV(List<C03595_aRq.N04651_b> list) {
        double d2 = 0.0;
        for (C03595_aRq.N04651_b n04651_b : list) {
            d2 += this.a(n04651_b);
        }
        return d2;
    }

    private void a(C03587_aRi c03587_aRi, C03586_aRh c03586_aRh, C03595_aRq.N04651_b n04651_b) {
        if (n04651_b.rA == null) {
            c03587_aRi.a(n04651_b.amount, c03586_aRh, 1, n04651_b.amount + " Coins");
            return;
        }
        double d2 = 1.0;
        if (n04651_b.rA.startsWith("ESSENCE_")) {
            d2 = 0.75;
        }
        c03587_aRi.a(this.cXK.getPrice(n04651_b.rA) * d2 * n04651_b.amount, c03586_aRh, (int)n04651_b.amount, n04651_b.rA);
    }

    private double a(C03595_aRq.N04651_b n04651_b) {
        if (n04651_b.rA == null) {
            return n04651_b.amount;
        }
        double d2 = 1.0;
        if (n04651_b.rA.startsWith("ESSENCE_")) {
            d2 = 0.75;
        }
        return this.cXK.getPrice(n04651_b.rA) * n04651_b.amount * d2;
    }

    private void b(double d2, C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (c03593_aRo.cZB == null && c03593_aRo.cZD == null) {
            return;
        }
        double d3 = (double)c03593_aRo.cZB.longValue() * 0.85;
        if (d3 > d2) {
            c03587_aRi.a(d3 -= d2, C03586_aRh.SHENS_AUCTION, 1, c03593_aRo.cZn);
        }
    }

    private void b(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        boolean bl = c03593_aRo.cZn.equals("ENCHANTED_BOOK");
        for (C03589_aRk c03589_aRk : c03593_aRo.cZy) {
            Set<String> set;
            if (!bl && (C03580_aRb.cYM.contains(c03589_aRk.name + "_" + c03589_aRk.level) || (set = C03580_aRb.cYN.get(c03593_aRo.cZn)) != null && set.contains(c03589_aRk.name))) continue;
            if (!c03593_aRo.cZn.equals("STONK_PICKAXE") && c03589_aRk.name.equals("EFFICIENCY") && c03589_aRk.level > 5 && !C03550_aQZ.cYC.contains(c03593_aRo.cZn)) {
                this.a(c03587_aRi, c03589_aRk.level - 5, "SIL_EX", C03586_aRh.SILEX, 0.75);
            }
            int n = c03589_aRk.level;
            if (C03550_aQZ.cYB.contains(c03589_aRk.name)) {
                n = 1;
            }
            String string = c03589_aRk.name + "_" + n;
            double d2 = 1.0;
            if (bl && c03593_aRo.cZy.size() == 1) {
                c03587_aRi.name = c03589_aRk.name + " " + n;
            } else {
                d2 = 0.85;
            }
            if (!bl && C03549_aQY.cYA.containsKey(c03589_aRk.name)) {
                d2 = C03549_aQY.cYA.get(c03589_aRk.name);
            }
            double d3 = this.cXK.getPrice("ENCHANTMENT_" + string) * d2;
            c03587_aRi.a(d3, C03586_aRh.ENCHANT, 1, string);
        }
    }

    /*
     * Unable to fully structure code
     */
    private void c(C03593_aRo var1_1, C03587_aRi var2_2) {
        for (C03588_aRj var4_4 : var1_1.attributes) {
            block6: {
                block5: {
                    if (var4_4.level == 1) continue;
                    var5_5 = (int)(Math.pow(2.0, var4_4.level - 1) - 1.0);
                    var6_6 = this.cXK.getPrice("ATTRIBUTE_SHARD_" + var4_4.name);
                    if (!C03580_aRb.cYF.containsKey(var1_1.cZn) || !(this.cXK.getPrice(C03580_aRb.cYF.get(var1_1.cZn)) < var6_6)) break block5;
                    var6_6 = this.cXK.getPrice(C03580_aRb.cYF.get(var1_1.cZn));
                    break block6;
                }
                if (!C03546_aQV.cXS.matcher(var1_1.cZn).matches()) ** GOTO lbl-1000
                v0 = new StringBuilder();
                if (this.cXK.getPrice(v0.append("KUUDRA_HELMET_").append(var4_4.name).toString()) < var6_6) {
                    var6_6 = this.cXK.getPrice("KUUDRA_HELMET_" + var4_4.name);
                } else if (C03546_aQV.cXT.matcher(var1_1.cZn).matches()) {
                    var8_7 = 0.0;
                    var8_7 += this.cXK.getPrice("KUUDRA_CHESTPLATE_" + var4_4.name) / 3.0;
                    var8_7 += this.cXK.getPrice("KUUDRA_LEGGINGS_" + var4_4.name) / 3.0;
                    if ((var8_7 += this.cXK.getPrice("KUUDRA_BOOTS_" + var4_4.name) / 3.0) > 0.0 && (var6_6 == 0.0 || var8_7 < var6_6)) {
                        var6_6 = var8_7;
                    }
                }
            }
            if (var6_6 == 0.0) continue;
            var8_7 = var6_6 * (double)var5_5 * 1.0;
            var2_2.a(var8_7, C03586_aRh.ATTRIBUTE, 1, var4_4.name + "_" + var4_4.level);
        }
    }

    private void d(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (!c03593_aRo.cZn.equals("PULSE_RING")) {
            return;
        }
        int n = c03593_aRo.cZH / 50000;
        this.a(c03587_aRi, n, "THUNDER_IN_A_BOTTLE", C03586_aRh.THUNDER_CHARGE, 0.8);
    }

    private void e(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (c03593_aRo.cZo == null || c03593_aRo.cZn.equals("RUNE") || c03593_aRo.cZn.equals("UNIQUE_RUNE")) {
            return;
        }
        String string = c03593_aRo.cZo.name + "_" + c03593_aRo.cZo.level;
        if (!C03580_aRb.cYG.contains(string)) {
            return;
        }
        this.a(c03587_aRi, 1, "RUNE_" + string, C03586_aRh.RUNE, 0.6);
    }

    private void f(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (c03593_aRo.cZI == null) {
            return;
        }
        this.a(c03587_aRi, 1, c03593_aRo.cZI, C03586_aRh.DYE, 0.9);
    }

    private void g(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (c03593_aRo.cZJ == null) {
            return;
        }
        double d2 = Double.POSITIVE_INFINITY;
        for (String string : C03580_aRb.cYO) {
            double d3 = this.cXK.getPrice(string);
            if (d3 == 0.0) continue;
            d2 = Math.min(d2, d3);
        }
        if (d2 == Double.POSITIVE_INFINITY) {
            return;
        }
        c03587_aRi.a(d2 * 0.5, C03586_aRh.ENRICHMENT, 1, c03593_aRo.cZJ);
    }

    private void a(C03593_aRo c03593_aRo, C03595_aRq c03595_aRq, C03587_aRi c03587_aRi) {
        if (!(!c03593_aRo.cZy.isEmpty() || c03593_aRo.cZL || c03595_aRq != null && C03580_aRb.cYH.contains(c03595_aRq.category) || C03580_aRb.cYI.contains(c03593_aRo.cZn))) {
            return;
        }
        if (c03593_aRo.cZW != 0) {
            return;
        }
        this.a(c03587_aRi, c03593_aRo.cZq, "RECOMBOBULATOR_3000", C03586_aRh.RECOMBOBULATOR, 0.8 * (c03593_aRo.cZn.equals("BONE_BOOMERANG") ? 0.5 : 1.0));
    }

    private void b(C03593_aRo c03593_aRo, C03595_aRq c03595_aRq, C03587_aRi c03587_aRi) {
        Object object;
        Object object2;
        if (c03595_aRq == null || c03593_aRo.cZV == null || c03595_aRq.dag == null) {
            return;
        }
        ArrayList<C03600_aRv<Object, String>> arrayList = new ArrayList<C03600_aRv<Object, String>>();
        HashSet<Object> hashSet = new HashSet<Object>();
        Set<String> set = c03593_aRo.cZV.getKeys();
        List list = c03593_aRo.cZV.ns("unlocked_slots");
        HashSet<Object> hashSet2 = new HashSet<Object>();
        for (Map.Entry<String, C03595_aRq.N04650_a> entry : c03595_aRq.dag.entrySet()) {
            String d32;
            Object object3;
            C03595_aRq.N04650_a object4 = entry.getValue();
            object2 = entry.getKey();
            if (object4.dah.isEmpty()) {
                hashSet.add(object2);
            } else {
                object3 = list.iterator();
                while (object3.hasNext()) {
                    object = (String)object3.next();
                    if (!((String)object).startsWith(object4.dai)) continue;
                    hashSet.add(object2);
                    object3.remove();
                    break;
                }
            }
            object3 = null;
            for (String d32 : set) {
                if (hashSet2.contains(d32) || d32.endsWith("_gem") || !d32.startsWith(object4.dai)) continue;
                object3 = d32;
            }
            if (object3 == null) continue;
            hashSet2.add(object3);
            object = C03580_aRb.cYJ.contains(object4.dai) ? c03593_aRo.cZV.getString((String)object3 + "_gem", null) : object4.dai;
            d32 = c03593_aRo.cZV.nr((String)object3).getString("quality", null);
            if (d32 == null) {
                d32 = c03593_aRo.cZV.getString((String)object3, null);
            }
            arrayList.add(C03600_aRv.e(object, d32));
            if (object4.dah.isEmpty() || set.contains("unlocked_slots")) continue;
            hashSet.add(object2);
        }
        boolean bl = C03580_aRb.cYK.contains(c03593_aRo.cZn);
        if (bl || cXT.matcher(c03593_aRo.cZn).matches()) {
            double d2 = bl ? 0.9 : 0.6;
            for (Object object3 : hashSet) {
                object = c03595_aRq.dag.get(object3);
                if (object == null) continue;
                double d3 = this.aV(((C03595_aRq.N04650_a)object).dah);
                c03587_aRi.a(d3 * d2, C03586_aRh.GEMSTONE_SLOT_UNLOCK, 1, (String)object3);
            }
        }
        for (C03600_aRv c03600_aRv : arrayList) {
            object2 = (String)c03600_aRv.getB() + "_" + (String)c03600_aRv.getA() + "_GEM";
            this.a(c03587_aRi, 1, (String)object2, C03586_aRh.GEMSTONE, 1.0);
        }
    }

    private void h(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (c03593_aRo.cZp == null) {
            return;
        }
        String string = C03583_aRe.cYU.get(c03593_aRo.cZp);
        if (string == null) {
            return;
        }
        this.a(c03587_aRi, 1, string, C03586_aRh.REFORGE, 1.0);
    }

    private void c(C03593_aRo c03593_aRo, C03595_aRq c03595_aRq, C03587_aRi c03587_aRi) {
        if (c03595_aRq == null || c03595_aRq.dae == null || c03593_aRo.cZx == 0) {
            return;
        }
        if (!c03595_aRq.dae.isEmpty() && c03593_aRo.cZx > 5 && c03595_aRq.dae.size() <= 5) {
            int n = c03593_aRo.cZx - 5;
            for (int i = 0; i < n; ++i) {
                String string = C03580_aRb.cYL.get(i);
                this.a(c03587_aRi, 1, string, C03586_aRh.MASTER_STAR, 1.0);
            }
        }
        this.a(c03587_aRi, C03586_aRh.STAR, c03595_aRq.dae.subList(0, Math.min(c03593_aRo.cZx + 1, c03595_aRq.dae.size())));
    }

    private void i(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        for (String string : c03593_aRo.cZz) {
            this.a(c03587_aRi, 1, string, C03586_aRh.NECRON_SCROLL, 1.0);
        }
    }

    private void j(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        for (String string : c03593_aRo.cZS) {
            this.a(c03587_aRi, 1, string, C03586_aRh.DRILL_PART, 1.0);
        }
    }

    private void k(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        double d2 = 0.0;
        for (int n : c03593_aRo.cZT) {
            d2 += this.cXK.getPrice("NEW_YEAR_CAKE_" + n);
        }
        if (d2 > 0.0) {
            c03587_aRi.a(d2, C03586_aRh.NEW_YEAR_CAKES, 1, "NEW_YEAR_CAKES");
        }
    }

    private void l(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (!c03593_aRo.cZn.equals("PICKONIMBUS") || c03593_aRo.cZY <= 0 || c03593_aRo.cZY >= 5000) {
            return;
        }
        double d2 = (double)c03593_aRo.cZY / 5000.0;
        c03587_aRi.a(c03587_aRi.ceK * (d2 - 1.0), C03586_aRh.PICKONIMBUS_DURABILITY, 5000 - c03593_aRo.cZY, "PICKONIMBUS_DURABILITY");
    }

    private void m(C03593_aRo c03593_aRo, C03587_aRi c03587_aRi) {
        if (c03593_aRo.cZn.equals("ATTRIBUTE_SHARD") || c03593_aRo.attributes.isEmpty()) {
            return;
        }
        Matcher matcher = cXU.matcher(c03593_aRo.cZn);
        String string = matcher.replaceFirst("");
        StringBuilder stringBuilder = new StringBuilder().append(string);
        c03593_aRo.attributes.stream().sorted(Comparator.comparing(c03588_aRj -> c03588_aRj.name)).forEachOrdered(c03588_aRj -> stringBuilder.append("_ROLL_").append(c03588_aRj.name));
        String string2 = stringBuilder.toString();
        double d2 = this.cXK.getPrice(string2);
        if (d2 > c03587_aRi.ceK) {
            c03587_aRi.a(d2 - c03587_aRi.ceK, C03586_aRh.GOD_ROLL, 1, string2.substring(string.length() + 1));
        }
    }

    private void a(C03587_aRi c03587_aRi, int n, String string, C03586_aRh c03586_aRh, double d2) {
        if (n == 0) {
            return;
        }
        double d3 = this.cXK.getPrice(string) * (double)n * d2;
        c03587_aRi.a(d3, c03586_aRh, n, string);
    }
}

