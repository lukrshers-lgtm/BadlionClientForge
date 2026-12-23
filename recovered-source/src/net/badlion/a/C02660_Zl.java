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

import net.badlion.a.C01570_FH;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C02660_Zl
extends C02661_Zm {
    private C02797_aCO color;
    private C07049_cx<C02797_aCO> Pk;
    private boolean aSt = true;

    public C02660_Zl(@NotNull String string, @Nullable String string2, @Nullable C01764_Iq.N02551_a n02551_a, float f2, float f3, float f4, float f5) {
        super(string, string2, n02551_a, f2, f3, f4, f5);
    }

    public C02660_Zl(String string, @Nullable C01764_Iq.N02551_a n02551_a, float f2, float f3, float f4, float f5) {
        super(string, n02551_a, f2, f3, f4, f5);
    }

    public C02660_Zl(String string, MutableFloat mutableFloat, float f2, float f3, float f4) {
        super(string, mutableFloat, f2, f3, f4);
    }

    public C02660_Zl(String string, MutableDouble mutableDouble, float f2, float f3) {
        super(string, mutableDouble, f2, f3);
    }

    public C02660_Zl(String string, MutableDouble mutableDouble, float f2, float f3, float f4) {
        super(string, mutableDouble, f2, f3, f4);
    }

    public C02660_Zl(String string, String string2, MutableDouble mutableDouble, float f2, float f3, float f4) {
        super(string, string2, mutableDouble, f2, f3, f4);
    }

    public C02660_Zl(String string, String string2, MutableFloat mutableFloat, float f2, float f3, float f4) {
        super(string, string2, mutableFloat, f2, f3, f4);
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    public C02660_Zl C(C02797_aCO c02797_aCO) {
        this.color = c02797_aCO;
        return this;
    }

    public C02660_Zl eB(boolean bl) {
        this.aSt = bl;
        return this;
    }

    public C02660_Zl L(C07049_cx<C02797_aCO> c07049_cx) {
        this.Pk = c07049_cx;
        return this;
    }

    public C02797_aCO getColor() {
        return this.color;
    }

    public boolean aoQ() {
        return this.aSt;
    }

    public C07049_cx<C02797_aCO> aoJ() {
        return this.Pk;
    }
}

