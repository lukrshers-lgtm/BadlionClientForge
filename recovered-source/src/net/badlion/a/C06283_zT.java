/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;

public class C06283_zT<T extends C06283_zT<?>>
extends C06310_zu<T> {
    public C06283_zT() {
        this.c(C01856_Kc.RENDER);
        this.Wg = false;
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.R(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void R(int n, int n2) {
        float f2;
        float f3;
        if (this.x < 0.0f) {
            f3 = 0.0f;
            f2 = f3 - this.x;
            this.x = f3;
            this.z(f2, 0.0f);
        }
        if (this.x + this.width > (float)n) {
            f3 = (float)n - this.width;
            f2 = f3 - this.x;
            this.x = f3;
            this.z(f2, 0.0f);
        }
        if (this.y < 0.0f) {
            f3 = 0.0f;
            f2 = f3 - this.y;
            this.y = f3;
            this.z(0.0f, f2);
        }
        if (this.y + this.height > (float)n2) {
            f3 = (float)n2 - this.height;
            f2 = f3 - this.y;
            this.y = f3;
            this.z(0.0f, f2);
        }
    }

    private void z(float f2, float f3) {
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            c06310_zu.x(f2, f3);
        }
    }
}

