/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02169_QX;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02170_QY
implements C02396_Um<String> {
    final /* synthetic */ C02169_QX.N03018_a aIh;
    final /* synthetic */ C02169_QX aIi;

    C02170_QY(C02169_QX c02169_QX, C02169_QX.N03018_a n03018_a) {
        this.aIi = c02169_QX;
        this.aIh = n03018_a;
    }

    @Override
    public String format(@Nullable String string) {
        return (Object)((Object)this.aIh) + ": " + string;
    }
}

