/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;
import org.jetbrains.annotations.Nullable;

class C02162_QQ
implements C02392_Ui<Float> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02194_Qw aHN;

    C02162_QQ(C02194_Qw c02194_Qw, C04963_azY c04963_azY) {
        this.aHN = c02194_Qw;
        this.aHG = c04963_azY;
    }

    public void d(@Nullable Float f) {
        this.aHG.k("ofCloudsHeight", Float.valueOf(f.floatValue() / 100.0f));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.d((Float)object);
    }
}

