/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06136_wf;

class C06141_wk
implements C01343_At.N02094_a {
    final /* synthetic */ C06136_wf QT;

    C06141_wk(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    @Override
    public void onClick() {
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        if (c04796_awQ != null && C04785_awF.ckU.rotate(c04796_awQ, C04785_awF.cld, C05125_db.minecraft.isKeyDown(C05125_db.jG.j(C02565_Xw.N03455_a.KEY_RSHIFT)) || C05125_db.minecraft.isKeyDown(C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LSHIFT)))) {
            C06136_wf.a(this.QT).cl(String.valueOf(c04796_awQ.em().getX()));
            C06136_wf.b(this.QT).cl(String.valueOf(c04796_awQ.em().getY()));
            C06136_wf.c(this.QT).cl(String.valueOf(c04796_awQ.em().getZ()));
            C04785_awF.ckU.getRenderSchematic().refresh();
            C04785_awF.ckU.getPrinter().refresh();
        }
    }
}

