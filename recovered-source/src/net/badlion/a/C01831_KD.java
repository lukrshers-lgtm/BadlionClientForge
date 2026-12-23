/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Supplier;
import net.badlion.a.C01828_KA;
import net.badlion.a.C01877_Kx;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04228_alf;

public class C01831_KD
extends C01877_Kx<C01831_KD> {
    private final C01828_KA<C02797_aCO> apm = new C01828_KA<C02797_aCO>(new C02797_aCO(Integer.MIN_VALUE), true, true);

    public C01831_KD() {
    }

    public C01831_KD(C01878_Ky c01878_Ky) {
        super(c01878_Ky);
    }

    public C01831_KD z(C02797_aCO c02797_aCO) {
        this.apm.l(c02797_aCO);
        return this;
    }

    public C01831_KD g(Supplier<C02797_aCO> supplier) {
        this.apm.a(supplier);
        return this;
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        C02797_aCO c02797_aCO = this.apm.get();
        if (c02797_aCO != null && c02797_aCO.isEnabled()) {
            C04228_alf.aKv();
            C04228_alf.b(f2, f3, f2 + this.getWidth(), f3 + this.getHeight(), c02797_aCO);
            C04228_alf.aKw();
        }
        super.r(f2, f3, f4, f5);
    }

    @Override
    public void clearCache() {
        this.apm.clearCache();
        super.clearCache();
    }
}

