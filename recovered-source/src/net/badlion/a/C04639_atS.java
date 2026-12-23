/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C05125_db;

class C04639_atS {
    private final String name;
    private final UUID bXI;

    C04639_atS(String string, UUID uUID) {
        this.name = string;
        this.bXI = uUID;
    }

    public C02374_UQ ls() {
        return C05125_db.minecraft.kA().q(this.bXI);
    }

    public Optional<Integer> bgZ() {
        String string;
        C02513_Wx c02513_Wx;
        C02514_Wy c02514_Wy;
        C02515_Wz c02515_Wz = C05125_db.minecraft.UQ().Zc();
        if (c02515_Wz != null && (c02514_Wy = c02515_Wz.dr(0)) != null && (c02513_Wx = c02515_Wz.a(string = this.name, c02514_Wy)) != null) {
            return Optional.of(c02513_Wx.getValue());
        }
        return Optional.empty();
    }

    public C02474_WK bha() {
        List<C02419_VI> list = C05125_db.minecraft.UZ().acU();
        if (list == null) {
            return C05125_db.jl.eN();
        }
        return list.stream().filter(c02419_VI -> c02419_VI.getId().equals(this.bXI)).findFirst().map(C02419_VI::ada).orElse(C05125_db.jl.eN());
    }

    public String getName() {
        return this.name;
    }

    public UUID getId() {
        return this.bXI;
    }
}

