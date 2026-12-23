/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04464_aqC;
import net.badlion.a.C05125_db;
import net.badlion.a.C06309_zt;
import net.badlion.clientcommon.util.C07027_cb;

public class C04463_aqB
extends C06309_zt {
    private final C04246_alx bwK;
    private final C04233_alk bON;
    private final C04464_aqC bOO;

    public C04463_aqB(C04246_alx c04246_alx, C04233_alk c04233_alk, C04464_aqC c04464_aqC) {
        this.bOO = c04464_aqC;
        this.bT("spirit-leap-map");
        this.bwK = c04246_alx;
        this.bON = c04233_alk;
        this.c(C01856_Kc.RENDER);
        this.c(C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C04166_akW c04166_akW = C04083_ait.bhE.aJD();
        double d2 = C05125_db.minecraft.kY();
        double d3 = (double)C05125_db.minecraft.UJ() - (double)C05125_db.minecraft.kZ();
        int n = C07027_cb.bCU();
        C05125_db.iW.aet();
        C05125_db.iW.r(n, n, 1.0f);
        c04166_akW.a(this.bON, this.bwK, (this.np() + 5.0f) / (float)n, this.nq() / (float)n, (this.getHeight() - 10.0f) / 100.0f / (float)n, d2 / (double)n, d3 / (double)n);
        C05125_db.iW.aeu();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2) && C04083_ait.bhE.aJD().aKp() != null) {
            this.bOO.onPlayerClick(C04083_ait.bhE.aJD().aKp());
            return true;
        }
        return super.m(n, n2, n3);
    }
}

