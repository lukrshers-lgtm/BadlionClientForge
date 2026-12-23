/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02201_RC;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02218_RT
implements C02392_Ui<C02201_RC.N03054_a> {
    final /* synthetic */ C02201_RC aIO;

    C02218_RT(C02201_RC c02201_RC) {
        this.aIO = c02201_RC;
    }

    public void a(@Nullable C02201_RC.N03054_a n03054_a) {
        C05125_db.minecraft.Vi();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.a((C02201_RC.N03054_a)((Object)object));
    }
}

