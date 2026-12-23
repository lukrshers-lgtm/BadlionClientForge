/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Supplier;
import net.badlion.a.C01828_KA;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;

public class C01833_KF
implements C01878_Ky {
    private final C01828_KA<Double> apv = new C01828_KA<Double>(1.0, false, true);
    private final C01828_KA<Boolean> apw = new C01828_KA<Boolean>(false, false, true);
    private final C01828_KA<Boolean> apx = new C01828_KA<Boolean>(false, false, true);
    private final C01828_KA<Double> apy = new C01828_KA<Double>(0.5, false, true);
    private final C01828_KA<C02444_Vh> apz = new C01828_KA<C02444_Vh>(C02450_Vn.aLm, true, true);
    private String apA = null;
    private final C01837_KJ apB = new C01837_KJ("").u(() -> this.apy.get() * this.apv.get());
    private volatile boolean apC = false;

    public C01833_KF() {
        this(C02450_Vn.aLm);
    }

    public C01833_KF(C02449_Vm c02449_Vm) {
        this(C05125_db.minecraft.UX().b(c02449_Vm));
    }

    public C01833_KF(C02382_UY c02382_UY) {
        this(C05125_db.minecraft.UX().b(c02382_UY));
    }

    public C01833_KF(C02444_Vh c02444_Vh) {
        this.apz.l(c02444_Vh);
    }

    public C01833_KF cJ(String string) {
        this.apA = string;
        this.apz.l(null);
        return this;
    }

    public C01833_KF d(C02444_Vh c02444_Vh) {
        this.apA = null;
        this.apz.l(c02444_Vh);
        return this;
    }

    public C01833_KF i(Supplier<C02444_Vh> supplier) {
        this.apA = null;
        this.apz.a(supplier);
        return this;
    }

    public C01833_KF a(C02449_Vm c02449_Vm) {
        this.apA = null;
        this.apz.l(C05125_db.minecraft.UX().b(c02449_Vm));
        return this;
    }

    public C01833_KF a(C02382_UY c02382_UY) {
        this.apA = null;
        this.apz.l(C05125_db.minecraft.UX().b(c02382_UY));
        return this;
    }

    public C01833_KF cK(String string) {
        boolean bl = this.apC = string != null;
        if (this.apC) {
            this.apB.cL(string);
        }
        return this;
    }

    public C01833_KF j(double d2) {
        this.apv.l(d2);
        return this;
    }

    public C01833_KF j(Supplier<Double> supplier) {
        this.apv.a(supplier);
        return this;
    }

    public C01833_KF k(double d2) {
        this.apy.l(d2);
        return this;
    }

    public C01833_KF cV(boolean bl) {
        this.apw.l(bl);
        return this;
    }

    public C01833_KF cW(boolean bl) {
        this.apx.l(bl);
        return this;
    }

    public C01833_KF k(Supplier<Boolean> supplier) {
        this.apx.a(supplier);
        return this;
    }

    @Override
    public void clearCache() {
        this.apB.clearCache();
        this.apv.clearCache();
        this.apw.clearCache();
        this.apx.clearCache();
        this.apy.clearCache();
        this.apz.clearCache();
    }

    @Override
    public float getWidth() {
        return (float)(8.0 * this.apv.get());
    }

    @Override
    public float getHeight() {
        return (float)(8.0 * this.apv.get());
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        C02444_Vh c02444_Vh = this.apz.get();
        C06431_C c06431_C = C04083_ait.bhy;
        if (this.apA != null && c06431_C.aGi()) {
            C04364_aoI c04364_aoI = c06431_C.aFL().get(this.apA);
            if (c04364_aoI != null) {
                c02444_Vh = c04364_aoI.BB();
            }
            this.apA = null;
            this.apz.l(c02444_Vh);
        }
        if (c02444_Vh == null || c02444_Vh.isEmpty()) {
            return;
        }
        double d2 = this.apv.get();
        C05125_db.iW.aet();
        C05125_db.iW.s(f2, f3, 0.0f);
        C05125_db.iW.y(d2 / 2.0, d2 / 2.0, 1.0);
        C05125_db.iW.s(8.0f, 8.0f, 0.0f);
        if (this.apw.get().booleanValue()) {
            if (C05125_db.getInstance().fr().is1_16AndUp()) {
                C05125_db.iW.y(1.2, 1.2, 1.0);
            } else {
                C05125_db.iW.y(1.3, 1.3, 1.0);
            }
        }
        C05125_db.iW.s(0.0f, 0.0f, 32.0f);
        C05125_db.minecraft.UW().a(c02444_Vh, -8, -8, false, true);
        C05125_db.iW.aeu();
        if (this.apx.get().booleanValue()) {
            if (!this.apC) {
                this.apB.cL(c02444_Vh.getStackSize() != 1 ? String.valueOf(c02444_Vh.getStackSize()) : "");
            }
            this.apB.r(f2 + this.getWidth() - this.apB.getWidth() + 1.0f, f3 + this.getHeight() - this.apB.getHeight() + 0.5f, f4, f5);
        }
    }
}

