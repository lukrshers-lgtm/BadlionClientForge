/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

final class C02206_RH
implements C02392_Ui<Integer> {
    C02206_RH() {
    }

    public void j(@Nullable Integer n) {
        C05125_db.getInstance().fK().k("ofConnectedTextures", n);
        C05125_db.jY.update(n);
        C05125_db.minecraft.Vh();
        C05125_db.jY.clearCache();
        C05125_db.jY.bFw();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}

