/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03258_aKz;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04324_anV;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05219_fP;

public class C04604_ask
extends C04054_aiQ {
    private static final Pattern bWr = Pattern.compile(" {2}([+-][\\d,]+) ((?:\\w+ )+)\\((?:\\w+ )+Sack\\)");
    private final transient Map<String, Map<String, Integer>> bWs = new HashMap<String, Map<String, Integer>>();
    @C04045_aiH
    private final C04170_aka.N05315_a bWt = new C04170_aka.N05315_a().b(Pattern.compile("\\[Sacks\\] (?:\\+([\\d,]+) items?|(-[\\d,]+) items?|\\+([\\d,]+) items?, (-[\\d,]+) items?)\\. \\(Last \\d+s\\.\\)")).aHX().a((c04171_akb, matcher) -> {
        HashSet<String> hashSet = new HashSet<String>();
        for (C02555_Xm c02555_Xm : c04171_akb.qE.ajs()) {
            String[] stringArray;
            if (c02555_Xm.ajx().ajM() == null || !c02555_Xm.ajx().ajM().ZN() || !c02555_Xm.getString().contains("item")) continue;
            C02555_Xm c02555_Xm2 = c02555_Xm.ajx().ajM().ZQ();
            for (String string : stringArray = c02555_Xm2.ajq().split("\n")) {
                int n;
                Matcher matcher2 = bWr.matcher(string);
                if (!matcher2.matches()) continue;
                try {
                    n = Integer.parseInt(matcher2.group(1).replace("+", "").replace(",", ""));
                }
                catch (NumberFormatException numberFormatException) {
                    continue;
                }
                String string2 = matcher2.group(2).trim();
                String string3 = C04083_ait.bhy.aGc().get(string2);
                if (string3 == null || (n > 0 ? !hashSet.add("+" + string3) : !hashSet.add("-" + string3))) continue;
                this.A(string3, n);
            }
        }
    });

    public C04604_ask() {
        C04083_ait.bgX.a("sack-tracker", c04324_anV -> {
            for (C04324_anV.N05496_a n05496_a : c04324_anV.allProfiles) {
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, C03258_aKz> entry : new C03258_aKz((JsonElement)n05496_a.thePlayer).mN("inventory").mN("sacks_counts").asMap().entrySet()) {
                    entry.getValue().bEu().ifPresent(n -> hashMap.put(entry.getKey(), n));
                }
                this.bWs.put(n05496_a.cuteName, hashMap);
            }
        });
    }

    private void A(String string2, int n) {
        this.baE().compute(string2, (string, n2) -> n2 == null ? n : n2 + n);
        C05125_db.getInstance().getActiveModProfile().passEvent(new C05219_fP(string2, n));
    }

    public Map<String, Integer> baE() {
        return this.bWs.computeIfAbsent(C04617_asx.getProfileName(), string -> new HashMap());
    }

    public int jU(String string) {
        return this.baE().getOrDefault(string, 0);
    }
}

