/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05304_gv;

public class C05306_gx {
    private final C05304_gv kE;

    public C05306_gx(C05304_gv c05304_gv) {
        this.kE = c05304_gv;
    }

    public void a(C05245_fp c05245_fp) {
        if (!this.kE.mV().mN().isEmpty()) {
            double d2 = 0.0;
            double d3 = 0.0;
            if (!C05125_db.getInstance().fr().is1_14() || c05245_fp.isPressed()) {
                if (c05245_fp.kO() == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LEFT)) {
                    d2 = -1.0;
                } else if (c05245_fp.kO() == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_RIGHT)) {
                    d2 = 1.0;
                } else if (c05245_fp.kO() == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_UP)) {
                    d3 = -1.0;
                } else if (c05245_fp.kO() == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_DOWN)) {
                    d3 = 1.0;
                }
            }
            int n = this.kE.mV().mJ();
            for (C05299_gq c05299_gq : this.kE.mV().mN()) {
                this.kE.mV().a(c05299_gq.mz(), (double)c05299_gq.mz().getX() + d2, (double)c05299_gq.mz().getY() + d3);
            }
        }
    }
}

