/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Supplier;
import net.badlion.a.C01828_KA;
import net.badlion.a.C01877_Kx;
import net.badlion.a.C01878_Ky;

public class C01838_KK
extends C01877_Kx<C01838_KK> {
    private final C01828_KA<Boolean> apV = new C01828_KA<Boolean>(false, false, true);

    public C01838_KK() {
    }

    public C01838_KK(C01878_Ky c01878_Ky) {
        super(c01878_Ky);
    }

    public C01838_KK cY(boolean bl) {
        this.apV.l(bl);
        return this;
    }

    public C01838_KK v(Supplier<Boolean> supplier) {
        this.apV.a(supplier);
        return this;
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (this.apV.get().booleanValue()) {
            return;
        }
        super.r(f2, f3, f4, f5);
    }

    @Override
    public float getWidth() {
        if (this.apV.get().booleanValue()) {
            return 0.0f;
        }
        return super.getWidth();
    }

    @Override
    public float getHeight() {
        if (this.apV.get().booleanValue()) {
            return 0.0f;
        }
        return super.getHeight();
    }

    @Override
    public void clearCache() {
        this.apV.clearCache();
        super.clearCache();
    }

    public boolean isHidden() {
        return this.apV.get();
    }
}

