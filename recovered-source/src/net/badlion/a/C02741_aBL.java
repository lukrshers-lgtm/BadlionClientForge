/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02743_aBN;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02741_aBL
implements C02743_aBN {
    private String name;
    private String[] ips;
    private int bac_player_count;
    private String[] tags;
    private String server_name;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int vg() {
        return this.bac_player_count;
    }

    public String[] bpV() {
        return this.ips;
    }

    public String[] getTags() {
        return this.tags;
    }

    public String getServerName() {
        return this.server_name;
    }
}

