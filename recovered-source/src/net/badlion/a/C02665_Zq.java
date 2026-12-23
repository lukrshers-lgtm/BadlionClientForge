/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05295_gm;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C02665_Zq
extends C02584_YO<C02665_Zq, C05295_gm> {
    private final C05295_gm aSC;
    @Nullable
    private final C07049_cx<C05295_gm> Pk;
    private MutableBoolean aSo;

    public C02665_Zq(String string, @NotNull C05295_gm c05295_gm) {
        this(string, c05295_gm, null);
    }

    public C02665_Zq(String string, @NotNull C05295_gm c05295_gm, @Nullable C07049_cx<C05295_gm> c07049_cx) {
        super(string);
        this.aSC = c05295_gm;
        this.Pk = c07049_cx;
    }

    public C02665_Zq(String string, String string2, @NotNull C05295_gm c05295_gm, @Nullable C07049_cx<C05295_gm> c07049_cx) {
        super(string, string2);
        this.aSC = c05295_gm;
        this.Pk = c07049_cx;
    }

    public C02665_Zq(String string, String string2, @NotNull C05295_gm c05295_gm) {
        this(string, string2, c05295_gm, null);
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    public C05295_gm aoV() {
        return this.aSC;
    }

    @Nullable
    public C07049_cx<C05295_gm> aoJ() {
        return this.Pk;
    }

    public C02665_Zq Q(MutableBoolean mutableBoolean) {
        this.aSo = mutableBoolean;
        return this;
    }

    public MutableBoolean aoD() {
        return this.aSo;
    }
}

