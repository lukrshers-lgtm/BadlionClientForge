/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05136_dm;
import net.badlion.a.C05138_do;
import net.badlion.a.C05139_dp;
import net.badlion.a.C05140_dq;
import net.badlion.a.C05141_dr;

@C02744_aBO
public class C05135_dl {
    private final C05139_dp performance;
    private final C05141_dr settings;
    private final C05138_do mods;
    private final C05140_dq serverData;
    private Map<String, Long> memoryData;
    private C05136_dm glData;

    public C05135_dl(C05139_dp c05139_dp, C05141_dr c05141_dr, C05138_do c05138_do, C05140_dq c05140_dq) {
        this.performance = c05139_dp;
        this.settings = c05141_dr;
        this.mods = c05138_do;
        this.serverData = c05140_dq;
    }

    public void a(C05136_dm c05136_dm) {
        this.glData = c05136_dm;
    }

    public void c(Map<String, Long> map) {
        this.memoryData = map;
    }
}

