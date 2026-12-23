/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;

class C02158_QM
implements C02392_Ui<Float> {
    final /* synthetic */ C02194_Qw aHN;

    C02158_QM(C02194_Qw c02194_Qw) {
        this.aHN = c02194_Qw;
    }

    public void d(Float f) {
        double d = f.floatValue() / 100.0f;
        C05125_db.minecraft.getGameSettings().r(d);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.d((Float)object);
    }
}

