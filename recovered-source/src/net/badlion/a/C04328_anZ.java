/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.util.C07034_ci;

public class C04328_anZ
extends C04054_aiQ {
    private static final C02797_aCO bqL = new C02797_aCO(-16711936);
    private static final C02797_aCO bCP = new C02797_aCO(1677786880);
    private final Set<C02554_Xl> bCV = new HashSet<C02554_Xl>();

    @C04045_aiH
    private void a(C05249_ft c05249_ft) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null || !C04617_asx.isInTheRift()) {
            return;
        }
        if (c05249_ft.lq().Yf() && (double)c05249_ft.lq().Yg() < 0.1 && (double)c05249_ft.lq().Yi() < 0.1 && (double)c05249_ft.lq().Yh() > 0.7) {
            C02554_Xl[] c02554_XlArray;
            for (C02554_Xl c02554_Xl : c02554_XlArray = new C02554_Xl[]{C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()), (int)Math.floor(c05249_ft.ll()) - 1, (int)Math.floor(c05249_ft.lm())), C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()) + 1, (int)Math.floor(c05249_ft.ll()) - 1, (int)Math.floor(c05249_ft.lm())), C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()), (int)Math.floor(c05249_ft.ll()) - 1, (int)Math.floor(c05249_ft.lm()) + 1), C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()) + 1, (int)Math.floor(c05249_ft.ll()) - 1, (int)Math.floor(c05249_ft.lm()) + 1)}) {
                if (!c02599_Yd.k(c02554_Xl).alX().akY()) continue;
                this.bCV.add(c02554_Xl);
            }
        }
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        float f2 = c05228_fY.lY();
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (c04083_ait.riftLeechSafe.isFalse()) {
            return;
        }
        for (C02554_Xl c02554_Xl : this.bCV) {
            C07034_ci.a((double)c02554_Xl.getX(), (double)c02554_Xl.getY() + 0.6, (double)c02554_Xl.getZ(), 1.0, 0.0, 1.0, bqL, true, true, f2);
        }
        for (C02554_Xl c02554_Xl : this.bCV) {
            C07034_ci.a((double)c02554_Xl.getX() + 0.01, (double)c02554_Xl.getY() + 0.99, (double)c02554_Xl.getZ() + 0.01, 0.98, 0.0, 0.98, bCP, true, true, f2);
        }
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            this.bCV.clear();
            return;
        }
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        for (C02554_Xl c02554_Xl : this.bCV) {
            if (c02599_Yd.k(c02554_Xl).alX().akY()) continue;
            arrayList.add(c02554_Xl);
        }
        for (C02554_Xl c02554_Xl : arrayList) {
            this.bCV.remove(c02554_Xl);
        }
    }

    @C04045_aiH
    private void b(C05244_fo c05244_fo) {
        if (c05244_fo.lb()) {
            this.bCV.clear();
        }
    }
}

