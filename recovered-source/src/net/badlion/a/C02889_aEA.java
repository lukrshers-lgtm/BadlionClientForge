/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02929_aEo;
import net.badlion.a.C02931_aEq;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03386_aNU;
import net.badlion.a.C05125_db;

public class C02889_aEA
extends C02929_aEo {
    public C02889_aEA(C03379_aNN c03379_aNN, C02874_aDm c02874_aDm) {
        super(c03379_aNN, c02874_aDm);
    }

    @Override
    protected C02890_aEB c(C02444_Vh c02444_Vh, boolean bl) {
        String string = this.bvC();
        C03379_aNN c03379_aNN = this.bvF();
        int n = c03379_aNN.brv();
        C02890_aEB c02890_aEB = c02444_Vh.m(C02931_aEq.cxC) ? new C02890_aEB(string + "-stone", "blc/textures/cosmetics/sword/" + n + "/stone") : (c02444_Vh.m(C02931_aEq.bGu) ? new C02890_aEB(string + "-iron", "blc/textures/cosmetics/sword/" + n + "/iron") : (c02444_Vh.m(C02931_aEq.cxD) ? new C02890_aEB(string + "-gold", "blc/textures/cosmetics/sword/" + n + "/gold") : (c02444_Vh.m(C02931_aEq.cxE) ? new C02890_aEB(string + "-diamond", "blc/textures/cosmetics/sword/" + n + "/diamond") : (c02444_Vh.m(C02931_aEq.cxF) ? new C02890_aEB(string + "-netherite", "blc/textures/cosmetics/sword/" + n + "/netherite") : new C02890_aEB(string + "-wood", "blc/textures/cosmetics/sword/" + n + "/wood")))));
        if (bl) {
            boolean bl2 = c03379_aNN.bHF() == C03386_aNU.LINEAR;
            C05125_db.jl.a(c02890_aEB.key, c02890_aEB.bvS(), bl2, bl2);
        }
        return c02890_aEB;
    }

    @Override
    protected C02890_aEB ap(C02444_Vh c02444_Vh) {
        String string = this.bvC();
        int n = this.bvF().brv();
        if (c02444_Vh.m(C02931_aEq.cxC)) {
            return new C02890_aEB(string + "-stone-gui", "blc/textures/cosmetics/sword/" + n + "/gui/stone");
        }
        if (c02444_Vh.m(C02931_aEq.bGu)) {
            return new C02890_aEB(string + "-iron-gui", "blc/textures/cosmetics/sword/" + n + "/gui/iron");
        }
        if (c02444_Vh.m(C02931_aEq.cxD)) {
            return new C02890_aEB(string + "-gold-gui", "blc/textures/cosmetics/sword/" + n + "/gui/gold");
        }
        if (c02444_Vh.m(C02931_aEq.cxE)) {
            return new C02890_aEB(string + "-diamond-gui", "blc/textures/cosmetics/sword/" + n + "/gui/diamond");
        }
        if (c02444_Vh.m(C02931_aEq.cxF)) {
            return new C02890_aEB(string + "-netherite-gui", "blc/textures/cosmetics/sword/" + n + "/gui/netherite");
        }
        return new C02890_aEB(string + "-wood-gui", "blc/textures/cosmetics/sword/" + n + "/gui/wood");
    }

    @Override
    public boolean aq(C02444_Vh c02444_Vh) {
        String string = this.bvC();
        if (c02444_Vh.m(C02931_aEq.cxC)) {
            return C05125_db.jl.md(string + "-stone");
        }
        if (c02444_Vh.m(C02931_aEq.bGu)) {
            return C05125_db.jl.md(string + "-iron");
        }
        if (c02444_Vh.m(C02931_aEq.cxD)) {
            return C05125_db.jl.md(string + "-gold");
        }
        if (c02444_Vh.m(C02931_aEq.cxE)) {
            return C05125_db.jl.md(string + "-diamond");
        }
        if (c02444_Vh.m(C02931_aEq.cxF)) {
            return C05125_db.jl.md(string + "-netherite");
        }
        return C05125_db.jl.md(string + "-wood");
    }

    @Override
    protected void bvI() {
        C05125_db.iW.A(-60.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.A(-90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.s(0.0f, 0.25f, -0.25f);
    }

    @Override
    protected void bvJ() {
        C05125_db.iW.A(-90.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(-45.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.s(0.0f, 0.25f, 0.0f);
    }

    @Override
    protected void bvK() {
        C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.s(0.0f, 1.0f, 0.0f);
    }

    @Override
    protected void bvL() {
        C05125_db.iW.s(0.0f, 2.35f, 0.0f);
        C05125_db.iW.A(225.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.y(2.5, 2.5, 2.5);
    }
}

