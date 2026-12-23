/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05295_gm;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C02669_Zu
extends C02584_YO<C02669_Zu, C05295_gm> {
    private final C02468_WE aSE;
    @Nullable
    private final C07049_cx<Integer> Pk;

    public C02669_Zu(String string, @NotNull C02468_WE c02468_WE, @Nullable C07049_cx<Integer> c07049_cx) {
        super(string);
        this.aSE = c02468_WE;
        this.Pk = c07049_cx;
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    public C02468_WE aoY() {
        return this.aSE;
    }

    @Nullable
    public C07049_cx<Integer> aoJ() {
        return this.Pk;
    }
}

