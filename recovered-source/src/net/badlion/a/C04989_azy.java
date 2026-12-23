/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03185_aJf;
import net.badlion.a.C04980_azp;

@C02744_aBO
@C03185_aJf(value="LIST_INVITES_RESPONSE")
public class C04989_azy
extends C04980_azp {
    private String roomId;
    private Set<UUID> invitedUsers;

    public String aLM() {
        return this.roomId;
    }

    public Set<UUID> boA() {
        return this.invitedUsers;
    }
}

