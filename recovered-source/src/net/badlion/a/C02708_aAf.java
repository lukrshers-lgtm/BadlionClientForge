/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02707_aAe;

public class C02708_aAf {
    private final Map<String, C02707_aAe> cpO = new HashMap<String, C02707_aAe>();

    public C02707_aAe lp(String string) {
        C02707_aAe c02707_aAe = this.cpO.get(string);
        if (c02707_aAe == null) {
            c02707_aAe = new C02707_aAe();
            this.cpO.put(string, c02707_aAe);
        }
        return c02707_aAe;
    }

    public void reset() {
        this.cpO.clear();
    }

    public Map<String, C02707_aAe> boS() {
        return this.cpO;
    }
}

