/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02241_Rq;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;
import org.jetbrains.annotations.Nullable;

class C02250_Rz
implements C02392_Ui<String> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ String aHO;
    final /* synthetic */ C02241_Rq aIo;

    C02250_Rz(C02241_Rq c02241_Rq, C04963_azY c04963_azY, String string) {
        this.aIo = c02241_Rq;
        this.aHG = c04963_azY;
        this.aHO = string;
    }

    public void dx(@Nullable String string) {
        this.aHG.k(C02241_Rq.N03095_a.access$000(C02241_Rq.N03095_a.DYNAMIC_UPDATES), this.aHO.equals(string));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

