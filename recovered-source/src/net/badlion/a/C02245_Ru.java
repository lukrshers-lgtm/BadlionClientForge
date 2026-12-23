/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02241_Rq;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C03416_aNy;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02245_Ru
implements C02392_Ui<String> {
    final /* synthetic */ String aHO;
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02241_Rq aIo;

    C02245_Ru(C02241_Rq c02241_Rq, String string, C04963_azY c04963_azY) {
        this.aIo = c02241_Rq;
        this.aHO = string;
        this.aHG = c04963_azY;
    }

    public void dx(@Nullable String string) {
        boolean bl = this.aHO.equals(string);
        this.aHG.k(C02241_Rq.N03095_a.access$000(C02241_Rq.N03095_a.SMART_ANIMATIONS), bl);
        C03416_aNy.update(bl);
        C05125_db.minecraft.Vh();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

