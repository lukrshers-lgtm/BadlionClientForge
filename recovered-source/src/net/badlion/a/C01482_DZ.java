/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;

public class C01482_DZ
extends C06310_zu<C01482_DZ> {
    private C02474_WK WC;
    private UUID uuid;
    private C02797_aCO color;

    public C01482_DZ(C02474_WK c02474_WK, C02797_aCO c02797_aCO) {
        this.DH();
        this.WC = c02474_WK;
        this.color = c02797_aCO;
    }

    public C01482_DZ(UUID uUID, C02797_aCO c02797_aCO) {
        this.DH();
        this.uuid = uUID;
        this.color = c02797_aCO;
    }

    private void DH() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C01807_Jg c01807_Jg;
        super.a(c01739_IR);
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f2 = 64.0f;
        float f3 = C05125_db.getInstance().fr().equals((Object)C02749_aBT.v1_7) ? 32.0f : 64.0f;
        C01809_Ji c01809_Ji = this.nv().oe();
        C02474_WK c02474_WK = this.WC;
        if (c02474_WK == null && this.uuid != null && (c02474_WK = C05125_db.getInstance().fo().Q(this.uuid)) != null) {
            this.WC = c02474_WK;
        }
        if (c02474_WK == null) {
            c02474_WK = C05125_db.jl.eN();
        }
        C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), new C02797_aCO(), true, true, c02474_WK, null, 8.0f / f2, 8.0f / f3, 16.0f / f2, 16.0f / f3);
        C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), new C02797_aCO(), true, true, c02474_WK, null, 40.0f / f2, 8.0f / f3, 48.0f / f2, 16.0f / f3);
        if (this.color != null && (c01807_Jg = this.nv().op()) != null) {
            C01807_Jg c01807_Jg2 = c01807_Jg.Iv();
            c01807_Jg2.o(this.color);
            this.a(c01807_Jg2, c01809_Ji);
        }
    }

    public C01482_DZ m(C02797_aCO c02797_aCO) {
        this.color = c02797_aCO;
        return this;
    }

    @Override
    public /* synthetic */ C05269_gM a(C02797_aCO c02797_aCO) {
        return this.m(c02797_aCO);
    }
}

