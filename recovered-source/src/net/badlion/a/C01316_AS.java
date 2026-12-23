/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C06920_aF;

public class C01316_AS
extends C01325_Ab<C01316_AS> {
    public C01316_AS() {
        this.bT("chat-hover");
        this.Wg = false;
    }

    public C01316_AS(float f2) {
        ((C01316_AS)this.h(1.0f, 1.0f, Float.MAX_VALUE, f2 -= 2.0f)).bT("chat-hover chat-hover-scrollable");
        this.Wg = false;
    }

    @Override
    public void c(C01739_IR c01739_IR) {
        super.c(c01739_IR);
        this.nv().op().cM(false);
        float f2 = C05125_db.minecraft.UI();
        float f3 = C05125_db.minecraft.UJ();
        float f4 = C06227_yQ.aD(C05125_db.minecraft.kY() + 10);
        float f5 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ() - 20);
        if (f4 + this.width > f2) {
            f4 -= this.width + 20.0f;
        }
        if (f4 < 1.0f) {
            f4 = 1.0f;
        } else if (f4 + this.width > f2) {
            f4 = f2 - this.width;
        }
        if (f5 < 1.0f) {
            f5 = 1.0f;
        } else if (f5 + this.height > f3) {
            f5 = f3 - this.height;
        }
        this.moveTo(f4, f5);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            C05265_gI.tc += 100.0f;
            C06920_aF.glTranslatef(0.0f, 0.0f, 100.0f);
        }
        super.a(c01739_IR);
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            C05265_gI.tc -= 100.0f;
        }
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
    }

    @Override
    protected void nR() {
    }
}

