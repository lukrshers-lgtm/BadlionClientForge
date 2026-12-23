/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;

public class C06267_zD
extends C01325_Ab<C06267_zD> {
    protected String textureKey;
    protected C02474_WK WC;
    protected float radius;
    protected boolean WG;
    protected C03786_adN<Void> WH;

    public C06267_zD(BufferedImage bufferedImage) {
        if (bufferedImage != null) {
            this.textureKey = C05125_db.jl.bAc();
            C05125_db.jl.e(this.textureKey, bufferedImage);
        }
        this.c(C01856_Kc.RENDER);
    }

    public C06267_zD(C02474_WK c02474_WK) {
        this.WC = c02474_WK;
        this.WG = false;
        this.radius = 0.0f;
        this.c(C01856_Kc.RENDER);
    }

    public C06267_zD(String string) {
        this.textureKey = string;
        this.WG = false;
        this.radius = 0.0f;
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        if (this.WH != null) {
            this.WH.accept(null);
        }
        boolean bl = false;
        if (this.WC != null) {
            if (this.WG) {
                C05125_db.minecraft.UN().q(this.WC);
                bl = true;
            } else {
                bl = C05125_db.jl.a(this.WC);
            }
        } else if (this.textureKey != null) {
            bl = C05125_db.jl.lZ(this.textureKey);
        }
        if (bl) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (this.radius > 0.0f) {
                C05265_gI.c(this.x, this.y, this.width, this.height, this.radius);
            } else {
                C05265_gI.a(this.x, this.y, 0.0f, 0.0f, this.width, this.height, this.width, this.height);
            }
        }
    }

    @Override
    public void nQ() {
        if (this.WG) {
            C05125_db.minecraft.UN().r(this.WC);
        }
    }

    public C06267_zD bW(String string) {
        this.textureKey = string;
        return this;
    }

    public C06267_zD ap(float f2) {
        this.radius = f2;
        return this;
    }

    public C06267_zD bp(boolean bl) {
        this.WG = bl;
        return this;
    }

    public C06267_zD c(BufferedImage bufferedImage) {
        if (this.textureKey != null) {
            C05125_db.jl.mg(this.textureKey);
        }
        if (bufferedImage != null) {
            this.textureKey = C05125_db.jl.bAc();
            C05125_db.jl.e(this.textureKey, bufferedImage);
        } else {
            this.textureKey = null;
        }
        return this;
    }

    public C06267_zD c(C03786_adN<Void> c03786_adN) {
        this.WH = c03786_adN;
        return this;
    }
}

