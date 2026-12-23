/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.util.C07034_ci;

public class C04482_aqU
extends C04054_aiQ {
    private static final long bQJ = 5000L;
    private static final long bQK = 3500L;
    private final List<N05687_a> bQL = new ArrayList<N05687_a>();

    private boolean aXI() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return !c04083_ait.enableTerracorraRespawnTimer.isTrue() || !C04083_ait.bhE.aJv() || C04083_ait.bhE.aJf() != C04146_akC.FLOOR_VI || C04083_ait.bhE.aJi() == -1L || !C04617_asx.isOnSkyblock();
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (this.aXI()) {
            return;
        }
        long l = System.currentTimeMillis();
        ArrayList<N05687_a> arrayList = new ArrayList<N05687_a>(this.bQL.size());
        for (N05687_a n05687_a : this.bQL) {
            if (n05687_a.bQM <= l) continue;
            arrayList.add(n05687_a);
        }
        this.bQL.clear();
        this.bQL.addAll(arrayList);
    }

    @C04045_aiH
    private void a(C05162_eL c05162_eL) {
        if (this.aXI()) {
            return;
        }
        C02554_Xl c02554_Xl = c05162_eL.kx();
        C02541_XY c02541_XY = c05162_eL.kz();
        if (c02541_XY.alX().aae()) {
            this.bQL.add(new N05687_a(c02554_Xl));
        }
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        if (this.aXI()) {
            return;
        }
        float f2 = C05125_db.minecraft.US().akf();
        for (N05687_a n05687_a : this.bQL) {
            n05687_a.cM(f2);
        }
    }

    @C04045_aiH
    public void e(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        this.bQL.clear();
    }

    private static class N05687_a {
        private final C02554_Xl qx;
        private final long bQM;

        public N05687_a(C02554_Xl c02554_Xl) {
            this.qx = c02554_Xl;
            this.bQM = System.currentTimeMillis() + (C04083_ait.bhE.aJz() ? 3500L : 5000L);
        }

        public void cM(float f2) {
            String string = String.format(Locale.ROOT, (Object)((Object)C02489_WZ.GREEN) + "%.1f", (double)(this.bQM - System.currentTimeMillis()) / 1000.0);
            C07034_ci.a((double)this.qx.getX() + 0.5, (double)this.qx.getY() + 0.5, (double)this.qx.getZ() + 0.5, string, false, false, false, f2);
        }

        public boolean equals(Object object) {
            if (object == null) {
                return false;
            }
            if (object instanceof N05687_a) {
                return ((N05687_a)object).qx.equals(this.qx);
            }
            return this.qx.equals(object);
        }
    }
}

