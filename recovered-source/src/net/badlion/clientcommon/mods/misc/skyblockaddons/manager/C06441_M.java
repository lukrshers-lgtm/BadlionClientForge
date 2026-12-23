/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05161_eK;
import net.badlion.a.C05174_eX;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;

public class C06441_M
extends C04054_aiQ {
    private final transient Set<UUID> bph = new HashSet<UUID>();

    @C04045_aiH
    private void a(C05174_eX c05174_eX) {
        C02367_UJ c02367_UJ = c05174_eX.kw();
        if (!c02367_UJ.isDead() && c02367_UJ.Xo() && this.bph.remove(c02367_UJ.WM())) {
            UUID uUID = C05125_db.getInstance().getActiveModProfile().getModProfileInfo().anI();
            PersistentValuesManager.b b2 = C04083_ait.bhr.aFf().z(uUID);
            if (b2 != null) {
                ++b2.kills;
            } else {
                C04083_ait.bhr.aFf().a(new PersistentValuesManager.b(1, 0, 0));
            }
            C04083_ait.bhv.aEO();
            C04083_ait.bhr.save();
        }
    }

    @C04045_aiH
    private void a(C05161_eK c05161_eK) {
        List<C02367_UJ> list;
        C02367_UJ c02367_UJ = c05161_eK.kw();
        if (c02367_UJ.Xo() && !c02367_UJ.isDead() && !(list = C05125_db.minecraft.kA().e(c02367_UJ.lO() - 1.0, c02367_UJ.lP(), c02367_UJ.lQ() - 1.0, c02367_UJ.lO() + 1.0, c02367_UJ.lP() + 5.0, c02367_UJ.lQ() + 1.0)).isEmpty()) {
            for (C02367_UJ c02367_UJ2 : list) {
                if (!c02367_UJ2.WP()) continue;
                String string = c02367_UJ2.WR();
                if (string == null || !string.contains("Zealot")) break;
                this.bph.add(c02367_UJ.WM());
                break;
            }
        }
    }
}

