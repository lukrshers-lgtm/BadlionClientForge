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

final class C02295_Sr
implements C02392_Ui<Integer> {
    C02295_Sr() {
    }

    public void j(@Nullable Integer n) {
        if (C05125_db.getInstance().fK().C("ofClouds", 0) == 0) {
            C05125_db.minecraft.getGameSettings().dy(n == 0 ? 1 : 2);
            C05125_db.minecraft.getGameSettings().ahu();
        }
        C05125_db.minecraft.getGameSettings().dA(n);
        C05125_db.minecraft.Vh();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}

