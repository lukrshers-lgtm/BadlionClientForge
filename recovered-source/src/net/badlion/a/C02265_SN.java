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

final class C02265_SN
implements C02392_Ui<Float> {
    C02265_SN() {
    }

    public void d(@Nullable Float f) {
        C05125_db.minecraft.getGameSettings().dt(f.intValue());
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.d((Float)object);
    }
}

