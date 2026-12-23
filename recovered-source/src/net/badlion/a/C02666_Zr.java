/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C02661_Zm;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C02666_Zr
extends C02661_Zm {
    private C01343_At.N02094_a aSy;

    public C02666_Zr(@NotNull String string, @Nullable String string2, @Nullable C01764_Iq.N02551_a n02551_a, float f2, float f3, float f4, float f5) {
        super(string, string2, n02551_a, f2, f3, f4, f5);
    }

    public C02666_Zr(String string, @Nullable C01764_Iq.N02551_a n02551_a, float f2, float f3, float f4, float f5) {
        super(string, n02551_a, f2, f3, f4, f5);
    }

    public C02666_Zr(String string, MutableFloat mutableFloat, float f2, float f3, float f4) {
        super(string, mutableFloat, f2, f3, f4);
    }

    public C02666_Zr(String string, MutableDouble mutableDouble, float f2, float f3) {
        super(string, mutableDouble, f2, f3);
    }

    public C02666_Zr(String string, MutableDouble mutableDouble, float f2, float f3, float f4) {
        super(string, mutableDouble, f2, f3, f4);
    }

    public C02666_Zr(String string, String string2, MutableDouble mutableDouble, float f2, float f3, float f4) {
        super(string, string2, mutableDouble, f2, f3, f4);
    }

    public C02666_Zr r(C01343_At.N02094_a n02094_a) {
        this.aSy = n02094_a;
        return this;
    }

    @Override
    public C01343_At.N02094_a aoR() {
        return this.aSy;
    }
}

