/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02662_Zn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C02661_Zm
extends C02584_YO<C02661_Zm, Float> {
    @Nullable
    private final C01764_Iq.N02551_a aSu;
    private final float value;
    private final float aSv;
    private final float aSw;
    private final float aSx;
    private MutableBoolean aSo;
    private C01343_At.N02094_a aSy;
    private C07049_cx<Boolean> ago;

    public C02661_Zm(@NotNull String string, @Nullable String string2, @Nullable C01764_Iq.N02551_a n02551_a, float f2, float f3, float f4, float f5) {
        super(string, string2);
        this.aSv = f3;
        this.aSw = f4;
        this.aSx = f5;
        this.value = f2;
        this.aSu = n02551_a;
    }

    public C02661_Zm(String string, @Nullable C01764_Iq.N02551_a n02551_a, float f2, float f3, float f4, float f5) {
        this(string, null, n02551_a, f2, f3, f4, f5);
    }

    public C02661_Zm(String string, MutableFloat mutableFloat, float f2, float f3, float f4) {
        this(string, new N03562_b(mutableFloat, null), mutableFloat.floatValue(), f2, f3, f4);
    }

    public C02661_Zm(String string, MutableDouble mutableDouble, float f2, float f3) {
        this(string, new N03561_a(mutableDouble, null), mutableDouble.floatValue(), f2, f3, -1.0f);
    }

    public C02661_Zm(String string, MutableDouble mutableDouble, float f2, float f3, float f4) {
        this(string, new N03561_a(mutableDouble, null), mutableDouble.floatValue(), f2, f3, f4);
    }

    public C02661_Zm(String string, String string2, MutableDouble mutableDouble, float f2, float f3, float f4) {
        this(string, string2, new N03561_a(mutableDouble, null), mutableDouble.floatValue(), f2, f3, f4);
    }

    public C02661_Zm(String string, String string2, MutableFloat mutableFloat, float f2, float f3, float f4) {
        this(string, string2, new N03562_b(mutableFloat, null), mutableFloat.floatValue(), f2, f3, f4);
    }

    public C02661_Zm q(C01343_At.N02094_a n02094_a) {
        this.aSy = n02094_a;
        return this;
    }

    public C02661_Zm P(MutableBoolean mutableBoolean) {
        this.aSo = mutableBoolean;
        return this;
    }

    public C01343_At.N02094_a aoR() {
        return this.aSy;
    }

    @Nullable
    public C01764_Iq.N02551_a aoS() {
        return this.aSu;
    }

    public float getMinimum() {
        return this.aSv;
    }

    public float getMaximum() {
        return this.aSw;
    }

    public float aoT() {
        return this.aSx;
    }

    public float getValue() {
        return this.value;
    }

    public MutableBoolean aoD() {
        return this.aSo;
    }

    public C07049_cx<Boolean> aoP() {
        return this.ago;
    }

    public C02661_Zm M(C07049_cx<Boolean> c07049_cx) {
        this.ago = c07049_cx;
        return this;
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    private static class N03561_a
    implements C01764_Iq.N02551_a {
        private final MutableDouble aSz;

        private N03561_a(MutableDouble mutableDouble) {
            this.aSz = mutableDouble;
        }

        @Override
        public void slide(C01764_Iq<?> c01764_Iq, float f2) {
            this.aSz.setValue((double)f2);
        }

        /* synthetic */ N03561_a(MutableDouble mutableDouble, C02662_Zn c02662_Zn) {
            this(mutableDouble);
        }
    }

    private static class N03562_b
    implements C01764_Iq.N02551_a {
        private final MutableFloat aSA;

        private N03562_b(MutableFloat mutableFloat) {
            this.aSA = mutableFloat;
        }

        @Override
        public void slide(C01764_Iq<?> c01764_Iq, float f2) {
            this.aSA.setValue(f2);
        }

        /* synthetic */ N03562_b(MutableFloat mutableFloat, C02662_Zn c02662_Zn) {
            this(mutableFloat);
        }
    }
}

