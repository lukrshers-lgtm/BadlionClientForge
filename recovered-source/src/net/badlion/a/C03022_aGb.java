/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03023_aGc;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C05125_db;

public class C03022_aGb {
    private final String username;
    private final UUID uuid;
    private boolean favorite;
    private boolean playing;
    private C03026_aGf czz;
    private String server;
    private final boolean czA;
    private long lastOnline;
    private C03023_aGc.N03978_a iconData = C03023_aGc.DEFAULT_ICON;

    public C03022_aGb(UUID uUID, C03023_aGc c03023_aGc) {
        this(c03023_aGc.getName(), uUID, c03023_aGc.isFavorite(), c03023_aGc.yY());
        this.czz = c03023_aGc.bxu();
        this.playing = c03023_aGc.bxq();
        this.server = c03023_aGc.getServer();
        this.lastOnline = c03023_aGc.bxr();
        this.iconData = c03023_aGc.bxs();
    }

    public C03022_aGb(String string, String string2, boolean bl) {
        this(string, UUID.fromString(string2), bl, false);
    }

    public C03022_aGb(String string, UUID uUID, boolean bl, boolean bl2) {
        this.username = string;
        this.uuid = uUID;
        this.favorite = bl;
        this.czz = C03026_aGf.ONLINE;
        this.server = null;
        this.czA = bl2;
        C05125_db.getInstance().fo().l(uUID, string);
    }

    public void hv(boolean bl) {
        this.playing = bl;
    }

    public String getUsername() {
        return this.username;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public C03022_aGb bxm() {
        this.czz = C03026_aGf.OFFLINE;
        return this;
    }

    public C03022_aGb bxn() {
        this.czz = C03026_aGf.IDLE;
        return this;
    }

    public C03022_aGb bxo() {
        this.czz = C03026_aGf.DO_NOT_DISTURB;
        return this;
    }

    public void setFavorite(boolean bl) {
        this.favorite = bl;
    }

    public void c(C03026_aGf c03026_aGf) {
        this.czz = c03026_aGf;
    }

    public boolean isFavorite() {
        return this.favorite;
    }

    public C02474_WK Fm() {
        C02474_WK c02474_WK = C05125_db.getInstance().fo().Q(this.uuid);
        if (c02474_WK != null) {
            return c02474_WK;
        }
        return C05125_db.jl.eN();
    }

    public C03026_aGf bxp() {
        return this.czz;
    }

    public boolean bxq() {
        return this.playing;
    }

    public String getServer() {
        return this.server;
    }

    public C03022_aGb lH(String string) {
        this.server = string.isEmpty() ? null : string;
        return this;
    }

    public boolean yY() {
        return this.czA;
    }

    public long bxr() {
        return this.lastOnline;
    }

    public void aB(long l) {
        this.lastOnline = l;
    }

    public C03023_aGc.N03978_a bxs() {
        return this.iconData;
    }
}

