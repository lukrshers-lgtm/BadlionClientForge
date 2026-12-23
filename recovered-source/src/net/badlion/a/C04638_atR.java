/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C04639_atS;
import net.badlion.a.C05125_db;

class C04638_atR
extends C04639_atS {
    C04638_atR(String string, UUID uUID) {
        super(string, uUID);
    }

    @Override
    public C02374_UQ ls() {
        return C05125_db.minecraft.UQ();
    }

    @Override
    public Optional<Integer> bgZ() {
        return Optional.of(17);
    }
}

