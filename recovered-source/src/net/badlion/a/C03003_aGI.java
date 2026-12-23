/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03000_aGF;

@C02744_aBO
public class C03003_aGI {
    private Map<String, C03000_aGF> modsDisallowed;
    private int hb;
    private String bacServerAddress;
    private int bacServerPort;
    public N03957_a ban_data;
    private String malicious_driver;

    public int bxM() {
        return this.hb;
    }

    public Map<String, C03000_aGF> aoj() {
        return this.modsDisallowed;
    }

    public String bxN() {
        return this.bacServerAddress;
    }

    public int bxO() {
        return this.bacServerPort;
    }

    public String bxP() {
        return this.malicious_driver;
    }

    public static class N03957_a {
        public boolean czE;
        public long czF;
    }
}

