/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06439_K;

class C06440_L
extends HashMap<String, Set<String>> {
    final /* synthetic */ C06439_K bpg;

    C06440_L(C06439_K c06439_K) {
        this.bpg = c06439_K;
        C04083_ait.bgX.a("tooltipmanager-excoops", c04324_anV -> c04324_anV.allProfiles.forEach((? super T n05496_a) -> {
            Set set = Sets.newConcurrentHashSet();
            n05496_a.members.values().stream().filter(n05497_b -> n05497_b.exMember).forEach((? super T n05497_b) -> {
                try {
                    UUID uUID2 = UUID.fromString(n05497_b.playerId);
                    C05125_db.getInstance().fH().LU().a(uUID2, true, (uUID, string) -> set.add(string.toLowerCase(Locale.ROOT)));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
            });
            this.put(n05496_a.cuteName, set);
        }));
    }
}

