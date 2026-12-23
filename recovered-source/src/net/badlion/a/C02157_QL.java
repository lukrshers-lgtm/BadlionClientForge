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

class C02157_QL
implements C02396_Um<Float> {
    final /* synthetic */ String aHX;
    final /* synthetic */ C02194_Qw aHN;

    C02157_QL(C02194_Qw c02194_Qw, String string) {
        this.aHN = c02194_Qw;
        this.aHX = string;
    }

    public String b(@Nullable Float f) {
        return this.aHX + ": " + f.intValue() + "%";
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

