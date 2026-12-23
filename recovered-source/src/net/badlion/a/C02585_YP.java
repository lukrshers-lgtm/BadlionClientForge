/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02586_YQ;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C05270_gN;
import net.badlion.a.C06310_zu;

public class C02585_YP {
    private final Map<String, C02587_YR> aSd = new LinkedHashMap<String, C02587_YR>();
    private final C02615_Yt agJ;
    private final float agb;

    public C02585_YP(C02615_Yt c02615_Yt, float f2) {
        this.agJ = c02615_Yt;
        this.agb = f2;
    }

    public C02587_YR a(C02580_YK c02580_YK) {
        return this.a(c02580_YK, (String)null);
    }

    public C02587_YR a(C02580_YK c02580_YK, C05270_gN c05270_gN) {
        return this.u(c02580_YK.getName(), c05270_gN.nz());
    }

    public C02587_YR a(C02580_YK c02580_YK, String string) {
        C02587_YR c02587_YR = this.u(c02580_YK.getName(), string);
        c02587_YR.ez(c02580_YK.isCollapsed());
        return c02587_YR;
    }

    public C02587_YR a(String string, C05270_gN c05270_gN) {
        return this.u(string, c05270_gN.nz());
    }

    public C02587_YR fg(String string) {
        return this.u(string, null);
    }

    public C02587_YR u(String string, String string2) {
        C02587_YR c02587_YR = this.aSd.get(string);
        if (c02587_YR == null) {
            c02587_YR = new C02587_YR(this.agJ, string, string2, this.agb);
            this.aSd.put(string, c02587_YR);
        }
        return c02587_YR;
    }

    public Map<String, Map<C06310_zu<?>, String>> r(C02613_Yr c02613_Yr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<Map.Entry<String, C02587_YR>> arrayList = new ArrayList<Map.Entry<String, C02587_YR>>(this.aSd.entrySet());
        Collections.sort(arrayList, new C02586_YQ(this));
        for (Map.Entry entry : arrayList) {
            if (((C02587_YR)entry.getValue()).isEmpty()) continue;
            linkedHashMap.put((String)entry.getKey(), ((C02587_YR)entry.getValue()).r(c02613_Yr));
        }
        return linkedHashMap;
    }
}

