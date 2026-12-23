/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.collect.Sets;
import java.util.Set;
import net.badlion.a.C02368_UK;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04266_amQ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C06433_E {
    private static Set<String> bnF = C05125_db.getInstance().fr().is1_12AndUp() ? Sets.newHashSet((Object[])new String[]{"entity.firework_rocket.blast", "entity.firework_rocket.blast_far", "entity.firework_rocket.twinkle", "entity.firework_rocket.twinkle_far", "entity.ghast.warn"}) : Sets.newHashSet((Object[])new String[]{"fireworks.blast", "fireworks.blast_far", "fireworks.twinkle", "fireworks.twinkle_far", "mob.ghast.moan"});

    public boolean hd(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && c04083_ait.stopBonzoStaffSounds.isTrue() && bnF.contains(string);
    }

    public boolean aGr() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && c04083_ait.healingCircleOverlay.isTrue();
    }

    public void b(C02368_UK c02368_UK) {
        if (c02368_UK.XW() && c02368_UK.lP() % 1.0 == 0.0) {
            C04083_ait.bhA.a(new C04266_amQ(c02368_UK.lO(), c02368_UK.lQ()));
        }
    }
}

