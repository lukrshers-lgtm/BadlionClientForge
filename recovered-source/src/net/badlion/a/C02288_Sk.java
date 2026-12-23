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

final class C02288_Sk
implements C02392_Ui<Float> {
    C02288_Sk() {
    }

    public void d(@Nullable Float f) {
        int n = f.intValue();
        if (n < 10) {
            C05125_db.minecraft.getGameSettings().el(true);
            return;
        }
        C05125_db.minecraft.getGameSettings().el(false);
        n = (int)((float)n / 10.0f) * 10;
        C05125_db.minecraft.getGameSettings().ds(n);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.d((Float)object);
    }
}

