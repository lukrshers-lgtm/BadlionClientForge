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

final class C02291_Sn
implements C02392_Ui<Integer> {
    C02291_Sn() {
    }

    public void j(@Nullable Integer n) {
        C05125_db.minecraft.getGameSettings().dD(n);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}

