/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03136_aIj {
    private final UUID inviteUuid = UUID.randomUUID();
    private UUID invitedUuid;
    private String invitedUsername;

    public C03136_aIj(UUID uUID) {
        this.invitedUuid = uUID;
    }

    public C03136_aIj(String string) {
        this.invitedUsername = string;
    }

    public UUID bzm() {
        return this.inviteUuid;
    }
}

