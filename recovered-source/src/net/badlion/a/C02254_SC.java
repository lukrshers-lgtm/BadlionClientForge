/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02283_Sf;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02254_SC
implements C02392_Ui<Integer> {
    final /* synthetic */ Runnable aJu;
    final /* synthetic */ C02283_Sf aJs;

    C02254_SC(C02283_Sf c02283_Sf, Runnable runnable) {
        this.aJs = c02283_Sf;
        this.aJu = runnable;
    }

    public void j(@Nullable Integer n) {
        C05125_db.minecraft.getGameSettings().dw(n);
        C05125_db.jp.b(this.aJu, 1L);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}

