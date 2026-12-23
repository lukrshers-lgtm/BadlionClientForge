/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C05125_db;

public class C02819_aCk
extends C02813_aCe {
    private final UUID uuid;

    public C02819_aCk(C02809_aCa c02809_aCa, String string, UUID uUID, String string2) {
        super(c02809_aCa, string, string2);
        this.uuid = uUID;
        C05125_db.getInstance().fo().l(uUID, string);
    }

    public UUID getUuid() {
        return this.uuid;
    }
}

