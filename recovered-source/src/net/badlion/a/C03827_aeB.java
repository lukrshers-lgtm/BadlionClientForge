/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03796_adX;
import net.badlion.a.C03828_aeC;
import net.badlion.a.C03830_aeE;
import net.badlion.a.C03833_aeH;
import net.badlion.a.C03866_aeo;
import net.badlion.a.C03876_aey;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import org.joml.Vector3dc;

public class C03827_aeB {
    private final C03796_adX aZH;
    private final List<Runnable> aZI = new ArrayList<Runnable>();
    private final List<C02554_Xl> aZJ = new ArrayList<C02554_Xl>();
    private final C03795_adW aZK;
    private C03876_aey aZL;
    private C03876_aey aZM;
    private volatile int scale = 0;

    public C03827_aeB(C03796_adX c03796_adX, C03795_adW c03795_adW) {
        this.aZH = c03796_adX;
        this.aZK = c03795_adW;
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                this.aZJ.add(C05125_db.minecraft.Vs().T((i * 16 + c03796_adX.auW().auP()) * 4, 0, (j * 16 + c03796_adX.auW().auQ()) * 4));
            }
        }
    }

    public void a(int n, boolean bl, C03833_aeH c03833_aeH, Supplier<Boolean> supplier) {
        C03876_aey c03876_aey = this.aZH.a(n, bl, c03833_aeH, supplier, this.aZK);
        if (c03876_aey == null || supplier.get().booleanValue()) {
            return;
        }
        if (this.aZM != null) {
            C03876_aey c03876_aey2 = this.aZM;
            C05125_db.jp.m(c03876_aey2::delete);
        }
        this.aZM = c03876_aey;
        this.aZI.forEach(Runnable::run);
    }

    public void a(int n, boolean bl, boolean bl2, C03866_aeo c03866_aeo, C03833_aeH c03833_aeH, int n2, Supplier<Boolean> supplier) {
        C03876_aey c03876_aey = this.aZH.a(n, bl, bl2, c03866_aeo, c03833_aeH, n2, supplier, this.aZK);
        if (c03876_aey == null || supplier.get().booleanValue()) {
            return;
        }
        if (this.aZM != null) {
            C03876_aey c03876_aey2 = this.aZM;
            C05125_db.jp.m(c03876_aey2::delete);
        }
        this.aZM = c03876_aey;
        this.aZI.forEach(Runnable::run);
    }

    public boolean b(C06416_g c06416_g) {
        if (this.aZM != null) {
            if (this.aZM.JV()) {
                if (this.aZL != null) {
                    this.aZL.delete();
                }
                this.aZL = this.aZM;
                this.aZM = null;
                this.aZI.forEach(Runnable::run);
                return true;
            }
            this.aZM.b(c06416_g);
            return false;
        }
        return false;
    }

    public void delete() {
        if (this.aZL != null) {
            this.aZL.delete();
            this.aZL = null;
        }
        if (this.aZM != null) {
            this.aZM.delete();
            this.aZM = null;
        }
        this.scale = 0;
    }

    public boolean a(int n, Vector3dc vector3dc) {
        if (this.aZL == null) {
            return false;
        }
        return this.aZL.a(n, vector3dc);
    }

    public void a(int n, C03830_aeE c03830_aeE) {
        if (this.aZL == null) {
            return;
        }
        this.aZL.a(n, c03830_aeE);
    }

    public void b(int n, C03830_aeE c03830_aeE) {
        if (this.aZL == null) {
            return;
        }
        this.aZL.b(n, c03830_aeE);
    }

    public void a(int n, IntBuffer intBuffer, boolean bl) {
        if (this.aZL == null) {
            return;
        }
        this.aZL.a(n, intBuffer, bl);
    }

    public void b(int n, IntBuffer intBuffer, boolean bl) {
        if (this.aZL == null) {
            return;
        }
        this.aZL.b(n, intBuffer, bl);
    }

    public boolean a(Vector3dc vector3dc, double d2) {
        C03876_aey c03876_aey;
        C02552_Xj c02552_Xj = this.avo();
        if (c02552_Xj != null && C03828_aeC.a(vector3dc, c02552_Xj) < d2 && Math.pow(vector3dc.y() - c02552_Xj.ajg(), 2.0) < d2 && Math.pow(vector3dc.y() - c02552_Xj.ajj(), 2.0) < d2 && this.avw()) {
            return false;
        }
        C03876_aey c03876_aey2 = c03876_aey = this.aZL == null ? this.aZM : this.aZL;
        if (c03876_aey == null || !c03876_aey.JV()) {
            return false;
        }
        return c03876_aey.avq();
    }

    private boolean avw() {
        return this.aZJ.stream().allMatch(c02554_Xl -> C05125_db.minecraft.kA().m((C02554_Xl)c02554_Xl).isLoaded());
    }

    public C03876_aey avx() {
        return this.aZM == null ? this.aZL : this.aZM;
    }

    public int getScale() {
        return this.scale;
    }

    public void setScale(int n) {
        this.scale = n;
    }

    public void A(Runnable runnable) {
        this.aZI.add(runnable);
    }

    public C03796_adX avy() {
        return this.aZH;
    }

    public int avr() {
        int n = 0;
        int n2 = 0;
        if (this.aZL != null) {
            n = this.aZL.avr();
        }
        if (this.aZM != null) {
            n2 = this.aZM.avr();
        }
        return Math.max(n, n2);
    }

    public C02552_Xj avo() {
        if (this.aZL == null) {
            return null;
        }
        return this.aZL.avo();
    }
}

