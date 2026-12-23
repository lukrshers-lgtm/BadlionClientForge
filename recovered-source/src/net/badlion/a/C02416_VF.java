/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02423_VM;

public abstract class C02416_VF
implements C02423_VM {
    private UUID uuid;

    @Override
    public final UUID getPlayerUUID() {
        UUID uUID = this.uuid;
        if (uUID == null) {
            this.uuid = this.acT();
            return this.uuid;
        }
        return uUID;
    }

    protected abstract UUID acT();
}

