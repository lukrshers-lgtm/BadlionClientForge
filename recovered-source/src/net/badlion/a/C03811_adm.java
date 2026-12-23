/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03720_acA;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03807_adi;
import net.badlion.a.C03808_adj;
import net.badlion.a.C03809_adk;
import net.badlion.a.C03810_adl;
import net.badlion.a.C03812_adn;
import net.badlion.a.C03813_ado;

@C02744_aBO
public class C03811_adm
extends C03809_adk {
    private final transient Map<String, C03812_adn> statsMessageCache = new ConcurrentHashMap<String, C03812_adn>();
    private C03813_ado statsType;
    private List<C03807_adi> hoverMessages;

    public C03811_adm() {
    }

    public C03811_adm(Pattern pattern, C03720_acA c03720_acA, C03813_ado c03813_ado) {
        super(pattern, c03720_acA);
        this.statsType = c03813_ado;
    }

    public C03812_adn fA(String string) {
        if (this.statsMessageCache.containsKey(string)) {
            return this.statsMessageCache.get(string);
        }
        C03812_adn c03812_adn = new C03812_adn(this.pattern, string, this.statsType);
        this.statsMessageCache.put(string, c03812_adn);
        return c03812_adn;
    }

    public void a(String string, C03779_adG c03779_adG) {
        if (string == null || this.hoverMessages == null) {
            return;
        }
        String[] stringArray = string.split("\n");
        ArrayList<String> arrayList = new ArrayList<String>(stringArray.length);
        for (String object : stringArray) {
            arrayList.add(object.trim());
        }
        for (String string2 : arrayList) {
            for (C03807_adi c03807_adi : this.hoverMessages) {
                C03808_adj c03808_adj = c03807_adi.fy(string2);
                if (!c03808_adj.matches()) continue;
                c03808_adj.c(c03779_adG);
            }
        }
    }

    @Override
    public /* synthetic */ C03810_adl fz(String string) {
        return this.fA(string);
    }
}

