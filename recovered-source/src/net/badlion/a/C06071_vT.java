/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02470_WG;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04803_awX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06067_vP;
import net.badlion.a.C06067_vP$N07457_a;
import net.badlion.a.C06223_yM;

class C06071_vT
implements C01343_At.N02094_a {
    final /* synthetic */ C06067_vP QB;

    C06071_vT(C06067_vP c06067_vP) {
        this.QB = c06067_vP;
    }

    @Override
    public void onClick() {
        C04786_awG c04786_awG;
        if (this.QB.QA != null && (c04786_awG = C04803_awX.s(C06067_vP$N07457_a.a(this.QB.QA))) != null) {
            C04796_awQ c04796_awQ = C04785_awF.ckU.createWorld(c04786_awG);
            c04796_awQ.ek();
            if (C04785_awF.ckX != null) {
                C04785_awF.ckX.ek();
                C04785_awF.ckU.getRenderSchematic().ec();
                C04785_awF.ckU.getPrinter().a(null);
            }
            C04785_awF.ckX = c04796_awQ;
            C04785_awF.c(c04796_awQ);
            C04785_awF.ckU.getRenderSchematic().b(c04796_awQ);
            C04785_awF.ckU.getPrinter().a(c04796_awQ);
            if (C02470_WG.aig()) {
                C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Schematica", new Object[0]), C01883_LC.b("Schematica is not compatible with Shaders, we recommend you disable Shaders while building", new Object[0]), C01883_LC.b("Disable Shaders", new Object[0]), C01883_LC.b("Ok", new Object[0]), bl -> {
                    if (bl.booleanValue()) {
                        C02470_WG.aih();
                    }
                }), true);
            }
        }
    }
}

