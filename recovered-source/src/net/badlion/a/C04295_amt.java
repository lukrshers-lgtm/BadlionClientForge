/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02383_UZ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02567_Xy;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04298_amw;
import net.badlion.a.C04299_amx;
import net.badlion.a.C04300_amy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;

public class C04295_amt {
    private final Cache<C04278_amc, Boolean> bxv = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
    private final List<C04299_amx> bxw = new ArrayList<C04299_amx>();

    public C04295_amt() {
        this.bxw.add(new C04299_amx());
    }

    public void O(C02444_Vh c02444_Vh) {
        if (c02444_Vh.kC() == null) {
            return;
        }
        C04300_amy c04300_amy = C04300_amy.of(c02444_Vh.kC()).orElse(null);
        C04298_amw c04298_amw = C04298_amw.of(c02444_Vh.kC()).orElse(null);
        if (c04300_amy == null || c04298_amw == null) {
            return;
        }
        int n = c02444_Vh.b(C02383_UZ.EFFICIENCY);
        int n2 = C05125_db.minecraft.UQ().YR().stream().filter(c02568_Xz -> c02568_Xz.ajZ() == 3).findFirst().map(C02568_Xz::aka).orElse(0);
        this.bxw.add(new C04299_amx(n2, n, c04298_amw, c04300_amy));
    }

    public boolean h(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        for (C04299_amx c04299_amx : this.bxw) {
            if (!c04299_amx.h(c02541_XY, c02599_Yd, c02554_Xl)) continue;
            return true;
        }
        return false;
    }

    public boolean i(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        for (C04299_amx c04299_amx : this.bxw) {
            if (!c04299_amx.i(c02541_XY, c02599_Yd, c02554_Xl)) continue;
            return true;
        }
        return false;
    }

    public boolean h(C04278_amc c04278_amc) {
        if (!C04083_ait.bhE.aJB().isPresent()) {
            return false;
        }
        return Boolean.TRUE.equals(this.bxv.get((Object)c04278_amc, c04278_amc2 -> {
            for (C04284_ami c04284_ami : c04278_amc.aMi()) {
                if (this.j(c04284_ami)) continue;
                return false;
            }
            return true;
        }));
    }

    public boolean a(C04278_amc c04278_amc, C04284_ami c04284_ami) {
        if (!C04083_ait.bhE.aJB().isPresent()) {
            return false;
        }
        boolean bl = false;
        for (C04284_ami c04284_ami2 : c04278_amc.aMi()) {
            if (c04284_ami2 != c04284_ami && !bl) continue;
            bl = true;
            if (this.j(c04284_ami2)) continue;
            return false;
        }
        return true;
    }

    private boolean j(C04284_ami c04284_ami) {
        Object object;
        Pair<C04288_amm, int[]> pair2;
        HashSet<String> hashSet = new HashSet<String>();
        for (Pair<C04288_amm, int[]> pair2 : c04284_ami.aMW()) {
            if (pair2.getA() != C04288_amm.BREAK_BLOCK) continue;
            object = pair2.getB();
            hashSet.add(object[0] + "," + object[1] + "," + object[2]);
        }
        C02567_Xy c02567_Xy = C05125_db.minecraft.Vs().U(0, 0, 0);
        pair2 = C05125_db.minecraft.kA();
        object = C04083_ait.bhE.aJB().get().aKW().aLl();
        for (Pair<C04288_amm, int[]> pair3 : c04284_ami.aMW()) {
            if (pair3.getA() != C04288_amm.BREAK_BLOCK) continue;
            int[] nArray = pair3.getB();
            int[] nArray2 = ((C04205_alI)object).h(nArray);
            c02567_Xy.N(nArray2[0], nArray2[1], nArray2[2]);
            C02541_XY c02541_XY = pair2.k(c02567_Xy);
            boolean bl = this.h(c02541_XY, (C02599_Yd)((Object)pair2), c02567_Xy);
            if (bl) continue;
            boolean bl2 = this.i(c02541_XY, (C02599_Yd)((Object)pair2), c02567_Xy);
            if (!bl2) {
                return false;
            }
            if (!hashSet.contains(nArray[0] + 1 + "," + nArray[1] + "," + nArray[2]) && !hashSet.contains(nArray[0] - 1 + "," + nArray[1] + "," + nArray[2]) && !hashSet.contains(nArray[0] + "," + (nArray[1] + 1) + "," + nArray[2]) && !hashSet.contains(nArray[0] + "," + (nArray[1] - 1) + "," + nArray[2]) && !hashSet.contains(nArray[0] + "," + nArray[1] + "," + (nArray[2] + 1)) && !hashSet.contains(nArray[0] + "," + nArray[1] + "," + (nArray[2] - 1))) continue;
            return false;
        }
        return true;
    }
}

