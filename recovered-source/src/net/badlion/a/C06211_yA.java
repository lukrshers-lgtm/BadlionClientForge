/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C04967_azc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06262_yz;

class C06211_yA
extends C01300_AC {
    final /* synthetic */ C04967_azc Tx;
    final /* synthetic */ boolean Ty;
    final /* synthetic */ C06262_yz Tz;

    C06211_yA(C06262_yz c06262_yz, C05270_gN c05270_gN, C04967_azc c04967_azc, boolean bl) {
        this.Tz = c06262_yz;
        this.Tx = c04967_azc;
        this.Ty = bl;
        super(c05270_gN);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.Tx.bnG()) {
            this.a(C06262_yz.zi(), C06262_yz.zj());
        }
        boolean bl = this.Tx.bni();
        boolean bl2 = this.Tx.bnj();
        if (this.tl() && this.Ty) {
            C05125_db.jl.c(C05272_gP.vq);
            C05125_db.iW.color(1.0f, 0.0f, 0.0f, 1.0f);
            C05265_gI.b(this.x + this.width / 2.0f - 12.0f, this.y + this.height / 2.0f - 12.0f, 0.0f, 0.0f, 24.0f, 24.0f);
        } else if (bl2) {
            C05125_db.jl.c(C05272_gP.wi);
            C05265_gI.b(this.x + this.width / 2.0f - 12.0f, this.y + this.height / 2.0f - 12.0f, 0.0f, 0.0f, 24.0f, 24.0f);
        } else if (bl) {
            C05125_db.jl.c(C05272_gP.wg);
            C05265_gI.b(this.x + this.width / 2.0f - 12.0f, this.y + this.height / 2.0f - 12.0f, 0.0f, 0.0f, 24.0f, 24.0f);
        }
    }
}

