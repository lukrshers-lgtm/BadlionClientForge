/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03024_aGd;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C03028_aGh;

@C02744_aBO
public class C03023_aGc {
    public static final N03978_a DEFAULT_ICON = new N03978_a(-1, "", null);
    private C03028_aGh state;
    private String name;
    private C03026_aGf onlineStatus;
    private boolean playing;
    private boolean favorite;
    private String server;
    private boolean insider;
    private long lastOnline;
    private N03978_a iconData;

    public C03028_aGh bxt() {
        return this.state;
    }

    public String getName() {
        return this.name;
    }

    public C03026_aGf bxu() {
        return this.onlineStatus;
    }

    public boolean bxq() {
        return this.playing;
    }

    public boolean isFavorite() {
        return this.favorite;
    }

    public String getServer() {
        return this.server;
    }

    public boolean yY() {
        return this.insider;
    }

    public long bxr() {
        return this.lastOnline;
    }

    public N03978_a bxs() {
        return this.iconData == null ? DEFAULT_ICON : this.iconData;
    }

    @C02744_aBO
    public static class N03978_a {
        private final int id;
        private final String extraData;

        private N03978_a(int n, String string) {
            this.id = n;
            this.extraData = string;
        }

        public int getId() {
            return this.id;
        }

        public String bxv() {
            return this.extraData;
        }

        /* synthetic */ N03978_a(int n, String string, C03024_aGd c03024_aGd) {
            this(n, string);
        }
    }
}

