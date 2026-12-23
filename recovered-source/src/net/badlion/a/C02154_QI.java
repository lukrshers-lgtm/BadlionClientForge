/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02154_QI
implements C02396_Um<Float> {
    final /* synthetic */ String aHT;
    final /* synthetic */ String aHU;
    final /* synthetic */ C02194_Qw aHN;

    C02154_QI(C02194_Qw c02194_Qw, String string, String string2) {
        this.aHN = c02194_Qw;
        this.aHT = string;
        this.aHU = string2;
    }

    public String b(@Nullable Float f) {
        String string = "" + f.intValue();
        if (f.floatValue() == 0.0f) {
            string = this.aHT;
        }
        return this.aHU + ": " + string;
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

