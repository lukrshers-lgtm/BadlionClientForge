/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03023_aGc;
import net.badlion.a.C05125_db;

public class C03027_aGg {
    private final String username;
    private final UUID uuid;
    private final boolean czA;
    private final boolean czB;

    public C03027_aGg(UUID uUID, C03023_aGc c03023_aGc, boolean bl) {
        this(c03023_aGc.getName(), uUID, c03023_aGc.yY(), bl);
    }

    public C03027_aGg(String string, UUID uUID, boolean bl, boolean bl2) {
        this.username = string;
        this.uuid = uUID;
        this.czA = bl;
        this.czB = bl2;
        C05125_db.getInstance().fo().l(uUID, string);
    }

    public String getUsername() {
        return this.username;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public boolean yY() {
        return this.czA;
    }

    public boolean bxw() {
        return this.czB;
    }

    public C02474_WK Fm() {
        C02474_WK c02474_WK = C05125_db.getInstance().fo().Q(this.uuid);
        if (c02474_WK != null) {
            return c02474_WK;
        }
        return C05125_db.jl.eN();
    }
}

