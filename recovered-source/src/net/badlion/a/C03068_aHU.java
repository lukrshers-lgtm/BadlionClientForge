/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C03072_aHY;

@C02744_aBO
public class C03068_aHU {
    private final UUID uuid;
    private C03071_aHX partyLeader;
    private final Map<UUID, C03071_aHX> members = new HashMap<UUID, C03071_aHX>();

    public C03068_aHU(UUID uUID, String string) {
        this.uuid = UUID.randomUUID();
        this.partyLeader = new C03071_aHX(uUID, string, C03072_aHY.LEADER, -43691);
    }

    public UUID bza() {
        return this.uuid;
    }

    public C03071_aHX bzb() {
        return this.partyLeader;
    }

    public void a(C03071_aHX c03071_aHX) {
        this.partyLeader = c03071_aHX;
    }

    public Map<UUID, C03071_aHX> bzc() {
        return this.members;
    }

    public C03071_aHX O(UUID uUID) {
        return this.members.get(uUID);
    }

    public void a(UUID uUID, String string, C03072_aHY c03072_aHY) {
        this.members.put(uUID, new C03071_aHX(uUID, string, c03072_aHY, -171));
    }

    public void P(UUID uUID) {
        this.members.remove(uUID);
    }
}

