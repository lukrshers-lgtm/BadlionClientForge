/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02743_aBN;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C05741_pH
implements C02743_aBN {
    private String id;
    private String ipv4;
    private int port;
    private String region;
    private String hostname;
    private N07122_a minecraftPlayers;
    private N07123_b minecraftVersion;
    private String fixedName = null;

    public String vf() {
        return this.ipv4 + ":" + this.port;
    }

    @Override
    public String getName() {
        if (this.fixedName != null) {
            return this.fixedName;
        }
        String[] stringArray = this.hostname.split(".badlion.host");
        this.fixedName = stringArray.length >= 1 ? stringArray[0] + " - " + this.minecraftVersion.type.toUpperCase(Locale.ROOT) : this.hostname + " - " + this.minecraftVersion.type.toUpperCase(Locale.ROOT);
        return this.fixedName;
    }

    public String kP() {
        return this.minecraftVersion.type;
    }

    public String getRegion() {
        return this.region;
    }

    public String getVersion() {
        return this.minecraftVersion.version;
    }

    @Override
    public int vg() {
        return this.minecraftPlayers.Ks;
    }

    private class N07123_b {
        private String type;
        private String version;

        private N07123_b() {
        }
    }

    private class N07122_a {
        private int max;
        private int Ks;

        private N07122_a() {
        }
    }
}

