/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03720_acA;
import net.badlion.a.C03810_adl;

@C02744_aBO
public class C03809_adk {
    private final transient Map<String, C03810_adl> messageCache = new ConcurrentHashMap<String, C03810_adl>();
    protected Pattern pattern;
    private C03720_acA hideFor;

    public C03809_adk() {
    }

    public C03809_adk(Pattern pattern) {
        this(pattern, C03720_acA.HIDDEN);
    }

    public C03809_adk(Pattern pattern, C03720_acA c03720_acA) {
        this.pattern = pattern;
        this.hideFor = c03720_acA;
    }

    public Pattern getPattern() {
        return this.pattern;
    }

    public C03810_adl fz(String string) {
        if (this.messageCache.containsKey(string)) {
            return this.messageCache.get(string);
        }
        C03810_adl c03810_adl = new C03810_adl(this.pattern, string);
        this.messageCache.put(string, c03810_adl);
        return c03810_adl;
    }

    public boolean c(C03720_acA c03720_acA) {
        return this.hideFor.compareTo(c03720_acA) <= 0;
    }
}

