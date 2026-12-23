/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.C07064_p;

public class C04385_aod
extends C04054_aiQ {
    private static final C02797_aCO bDg = new C02797_aCO(-65536);
    private final Map<C02367_UJ, C07064_p[]> bDh = new HashMap<C02367_UJ, C07064_p[]>();

    @C04045_aiH
    private void a(C05249_ft c05249_ft) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (!c05249_ft.lq().Yd() || !C04617_asx.isInTheRift() || C04617_asx.getCurrentRiftArea() != C04617_asx.N05869_a.WYLD_WOODS || c04083_ait.riftOdonataHighlight.isFalse()) {
            return;
        }
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02599_Yd == null || c02374_UQ == null) {
            return;
        }
        double d2 = Double.POSITIVE_INFINITY;
        C02367_UJ c02367_UJ = null;
        for (C02367_UJ c02367_UJ2 : c02599_Yd.e(c05249_ft.lk() - 2.0, c05249_ft.ll(), c05249_ft.lm() - 2.0, c05249_ft.lk() + 2.0, c05249_ft.ll() + 2.0, c05249_ft.lm() + 2.0)) {
            C02444_Vh c02444_Vh;
            double d3;
            if (!c02367_UJ2.WP() || !((d3 = Math.pow(c02367_UJ2.lO() - c05249_ft.lk(), 2.0) + Math.pow(c02367_UJ2.lQ() - c05249_ft.lm(), 2.0)) < d2) || (c02444_Vh = ((C02373_UP)c02367_UJ2).cI(0)).isEmpty()) continue;
            d2 = d3;
            c02367_UJ = c02367_UJ2;
        }
        if (c02367_UJ != null) {
            if (!this.bDh.containsKey(c02367_UJ)) {
                this.bDh.put(c02367_UJ, new C07064_p[]{new C07064_p(c05249_ft.lk(), C07064_p.N08660_a.LINEAR), new C07064_p(c05249_ft.ll(), C07064_p.N08660_a.LINEAR), new C07064_p(c05249_ft.lm(), C07064_p.N08660_a.LINEAR)});
            }
            this.bDh.get(c02367_UJ)[0].d(c05249_ft.lk(), 100L);
            this.bDh.get(c02367_UJ)[1].d(c05249_ft.ll(), 100L);
            this.bDh.get(c02367_UJ)[2].d(c05249_ft.lm(), 100L);
        }
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (c04083_ait.riftOdonataHighlight.isFalse() || !C04617_asx.isInTheRift()) {
            return;
        }
        for (C07064_p[] c07064_pArray : this.bDh.values()) {
            C07034_ci.a(c07064_pArray[0].getValue() - 0.1, c07064_pArray[1].getValue() - 0.1, c07064_pArray[2].getValue() - 0.1, 0.2, 0.2, 0.2, bDg, false, true, c05228_fY.lY());
        }
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (!C04617_asx.isInTheRift()) {
            this.bDh.clear();
            return;
        }
        ArrayList<C02367_UJ> arrayList = new ArrayList<C02367_UJ>();
        for (C02367_UJ c02367_UJ : this.bDh.keySet()) {
            if (!c02367_UJ.isDead()) continue;
            arrayList.add(c02367_UJ);
        }
        for (C02367_UJ c02367_UJ : arrayList) {
            this.bDh.remove(c02367_UJ);
        }
    }
}

