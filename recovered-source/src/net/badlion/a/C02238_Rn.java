/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02169_QX;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02238_Rn
implements C02392_Ui<String> {
    final /* synthetic */ String aHO;
    final /* synthetic */ C02169_QX aIi;

    C02238_Rn(C02169_QX c02169_QX, String string) {
        this.aIi = c02169_QX;
        this.aHO = string;
    }

    public void dx(@Nullable String string) {
        C05125_db.minecraft.getGameSettings().setFullscreen(this.aHO.equals(string));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

