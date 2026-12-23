/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02169_QX;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;
import org.jetbrains.annotations.Nullable;

class C02240_Rp
implements C02392_Ui<String> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02169_QX.N03018_a aIh;
    final /* synthetic */ String aHO;
    final /* synthetic */ C02169_QX aIi;

    C02240_Rp(C02169_QX c02169_QX, C04963_azY c04963_azY, C02169_QX.N03018_a n03018_a, String string) {
        this.aIi = c02169_QX;
        this.aHG = c04963_azY;
        this.aIh = n03018_a;
        this.aHO = string;
    }

    public void dx(@Nullable String string) {
        this.aHG.k(C02169_QX.N03018_a.access$000(this.aIh), this.aHO.equals(string));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

