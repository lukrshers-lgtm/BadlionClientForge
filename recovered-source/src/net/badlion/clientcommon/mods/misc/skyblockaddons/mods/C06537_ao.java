/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05161_eK;
import net.badlion.a.C05174_eX;
import net.badlion.a.C05223_fT;

public class C06537_ao
extends C04054_aiQ {
    private final Set<UUID> bKw = new HashSet<UUID>();
    private final Set<UUID> bKx = new HashSet<UUID>();
    private final Map<String, Integer> bKy = new HashMap<String, Integer>();
    private int adj = 0;

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04054_aiQ.getSkyblockAddons().showSwordKills.isTrue();
    }

    @C04045_aiH
    private void a(C05161_eK c05161_eK) {
        this.bKw.add(c05161_eK.kw().WM());
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (++this.adj > 60) {
            this.adj = 0;
            this.bKw.removeAll(this.bKx);
            this.bKx.clear();
        }
    }

    @C04045_aiH
    private void a(C05174_eX c05174_eX) {
        C02367_UJ c02367_UJ = c05174_eX.kw();
        if (!this.bKw.contains(c02367_UJ.WM()) || this.bKx.contains(c02367_UJ.WM())) {
            return;
        }
        String string = this.aUJ();
        if (string != null && !string.isEmpty()) {
            Integer n = C04083_ait.bhr.aFf().swordKillsTracker.get(string);
            if (n == null || n <= 0) {
                C04083_ait.bhr.aFf().swordKillsTracker.put(string, 1);
            } else {
                n = n + 1;
                C04083_ait.bhr.aFf().swordKillsTracker.put(string, n);
            }
            C04083_ait.bhr.save();
        }
        this.bKy.put(string, C04083_ait.bhr.aFf().swordKillsTracker.get(string));
        this.bKx.add(c02367_UJ.WM());
        this.adj = 0;
    }

    public int iU(String string) {
        Integer n = C04083_ait.bhr.aFf().swordKillsTracker.get(string);
        if (n != null) {
            return n;
        }
        return 0;
    }

    private String aUJ() {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        if (!c02444_Vh.isEmpty()) {
            return C04569_asB.ag(c02444_Vh);
        }
        return null;
    }

    public Map<String, Integer> aUK() {
        return this.bKy;
    }
}

