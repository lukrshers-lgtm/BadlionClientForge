/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02392_Ui;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03710_abr;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

final class C02211_RM
implements C02392_Ui<Boolean> {
    C02211_RM() {
    }

    public void q(@Nullable Boolean bl) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym != null) {
            C03710_abr c03710_abr = c02608_Ym.getPackTweaks();
            c03710_abr.art().setValue(bl);
        }
        C05125_db.getInstance().fK().k("ofCustomSky", (boolean)bl);
        if (bl.booleanValue()) {
            C05125_db.minecraft.Vh();
            C05125_db.jp.b(C05125_db.jz::SD, 1L);
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.q((Boolean)object);
    }
}

