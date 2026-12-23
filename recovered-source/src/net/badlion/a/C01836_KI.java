/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Supplier;
import net.badlion.a.C01828_KA;
import net.badlion.a.C01829_KB;
import net.badlion.a.C01877_Kx;
import net.badlion.a.C01878_Ky;

public class C01836_KI
extends C01877_Kx<C01836_KI>
implements C01829_KB {
    private final C01828_KA<Float> apL = new C01828_KA<Float>(Float.valueOf(0.0f), false, true);
    private final C01828_KA<Float> apM = new C01828_KA<Float>(Float.valueOf(0.0f), false, true);
    private final C01828_KA<Float> apN = new C01828_KA<Float>(Float.valueOf(0.0f), false, true);
    private final C01828_KA<Float> apO = new C01828_KA<Float>(Float.valueOf(0.0f), false, true);

    public C01836_KI() {
    }

    public C01836_KI(C01878_Ky c01878_Ky) {
        super(c01878_Ky);
    }

    public C01836_KI bx(float f2) {
        this.apL.l(Float.valueOf(f2));
        this.apM.l(Float.valueOf(f2));
        this.apN.l(Float.valueOf(f2));
        this.apO.l(Float.valueOf(f2));
        return this;
    }

    public C01836_KI m(Supplier<Float> supplier) {
        this.apL.a(supplier);
        this.apM.a(supplier);
        this.apN.a(supplier);
        this.apO.a(supplier);
        return this;
    }

    public C01836_KI by(float f2) {
        this.apL.l(Float.valueOf(f2));
        return this;
    }

    public C01836_KI n(Supplier<Float> supplier) {
        this.apL.a(supplier);
        return this;
    }

    public C01836_KI bz(float f2) {
        this.apM.l(Float.valueOf(f2));
        return this;
    }

    public C01836_KI o(Supplier<Float> supplier) {
        this.apM.a(supplier);
        return this;
    }

    public C01836_KI bA(float f2) {
        this.apN.l(Float.valueOf(f2));
        return this;
    }

    public C01836_KI p(Supplier<Float> supplier) {
        this.apN.a(supplier);
        return this;
    }

    public C01836_KI bB(float f2) {
        this.apO.l(Float.valueOf(f2));
        return this;
    }

    public C01836_KI q(Supplier<Float> supplier) {
        this.apO.a(supplier);
        return this;
    }

    public float Lj() {
        return this.apL.get().floatValue() + this.apM.get().floatValue();
    }

    @Override
    public float getWidth() {
        return this.apL.get().floatValue() + super.getWidth() + this.apM.get().floatValue();
    }

    @Override
    public float getHeight() {
        return this.apN.get().floatValue() + super.getHeight() + this.apO.get().floatValue();
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        super.r(f2 + this.apL.get().floatValue(), f3 + this.apN.get().floatValue(), f4, f5);
    }

    @Override
    public void clearCache() {
        this.apL.clearCache();
        this.apM.clearCache();
        this.apN.clearCache();
        this.apO.clearCache();
        super.clearCache();
    }

    public /* synthetic */ C01829_KB f(Supplier supplier) {
        return this.q(supplier);
    }

    @Override
    public /* synthetic */ C01829_KB bu(float f2) {
        return this.bB(f2);
    }

    public /* synthetic */ C01829_KB e(Supplier supplier) {
        return this.p(supplier);
    }

    @Override
    public /* synthetic */ C01829_KB bt(float f2) {
        return this.bA(f2);
    }

    public /* synthetic */ C01829_KB d(Supplier supplier) {
        return this.o(supplier);
    }

    @Override
    public /* synthetic */ C01829_KB bs(float f2) {
        return this.bz(f2);
    }

    public /* synthetic */ C01829_KB c(Supplier supplier) {
        return this.n(supplier);
    }

    @Override
    public /* synthetic */ C01829_KB br(float f2) {
        return this.by(f2);
    }

    public /* synthetic */ C01829_KB b(Supplier supplier) {
        return this.m(supplier);
    }

    @Override
    public /* synthetic */ C01829_KB bq(float f2) {
        return this.bx(f2);
    }
}

