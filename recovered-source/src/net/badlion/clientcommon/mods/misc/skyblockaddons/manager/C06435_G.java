/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C04435_apa;
import net.badlion.a.C04436_apb;
import net.badlion.a.C04438_apd;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C06435_G {
    private final List<C04436_apb> bnR = ImmutableList.of((Object)new C04435_apa(), (Object)new C04438_apd());

    public void a(C02367_UJ c02367_UJ, double d2, double d3, double d4) {
        if (!C04617_asx.isOnSkyblock()) {
            return;
        }
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled()) {
            return;
        }
        if (c02367_UJ.WD()) {
            for (C04436_apb c04436_apb : this.bnR) {
                c04436_apb.a((C02374_UQ)c02367_UJ, d2, d3, d4);
            }
        }
    }

    public boolean a(String string, double d2, double d3, double d4) {
        if (!C04617_asx.isOnSkyblock()) {
            return true;
        }
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled()) {
            return true;
        }
        for (C04436_apb c04436_apb : this.bnR) {
            if (c04436_apb.a(string, d2, d3, d4)) continue;
            return false;
        }
        return true;
    }
}

