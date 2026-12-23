/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C06282_zS
extends C06310_zu<C06282_zS> {
    private final C02491_Wb Xf;
    private final C02474_WK resourceLocation;
    private final C07049_cx<C02491_Wb> Xg;

    public C06282_zS(C02491_Wb c02491_Wb, C02474_WK c02474_WK, C07049_cx<C02491_Wb> c07049_cx) {
        this.Xf = c02491_Wb;
        this.resourceLocation = c02474_WK;
        this.Xg = c07049_cx;
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C05125_db.iW.aet();
        C05125_db.iW.s(this.width / 2.0f, this.height / 2.0f, 0.0f);
        C05125_db.iW.aew();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.dd(514);
        C05125_db.iW.aej();
        C05125_db.minecraft.UN().q(this.resourceLocation);
        this.Xg.update(this.Xf);
        C05125_db.iW.aex();
        C05125_db.iW.aeu();
    }
}

