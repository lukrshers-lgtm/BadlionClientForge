/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03023_aGc;

@C02744_aBO
public class C03031_aGk {
    private final N03987_a type;
    private final UUID uuid;
    private final C03023_aGc friendData;

    public C03031_aGk(N03987_a n03987_a, UUID uUID, C03023_aGc c03023_aGc) {
        this.type = n03987_a;
        this.uuid = uUID;
        this.friendData = c03023_aGc;
    }

    public N03987_a bxA() {
        return this.type;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public C03023_aGc bxB() {
        return this.friendData;
    }

    public static enum N03987_a {
        STATE,
        SERVER,
        STATUS;

    }
}

