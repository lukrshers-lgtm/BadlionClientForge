/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03808_adj;
import net.badlion.a.C03809_adk;
import net.badlion.a.C03810_adl;
import net.badlion.a.C03813_ado;

@C02744_aBO
public class C03807_adi
extends C03809_adk {
    private final transient Map<String, C03808_adj> hoverMessageCache = new ConcurrentHashMap<String, C03808_adj>();
    private C03813_ado statsType;

    public C03807_adi() {
    }

    public C03807_adi(Pattern pattern, C03813_ado c03813_ado) {
        super(pattern);
        this.statsType = c03813_ado;
    }

    public C03808_adj fy(String string) {
        if (this.hoverMessageCache.containsKey(string)) {
            return this.hoverMessageCache.get(string);
        }
        C03808_adj c03808_adj = new C03808_adj(this.pattern, string, this.statsType);
        this.hoverMessageCache.put(string, c03808_adj);
        return c03808_adj;
    }

    @Override
    public /* synthetic */ C03810_adl fz(String string) {
        return this.fy(string);
    }
}

