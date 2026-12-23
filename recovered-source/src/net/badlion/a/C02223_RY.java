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

final class C02223_RY
implements C02392_Ui<C02201_RC.N03054_a> {
    C02223_RY() {
    }

    public void a(@Nullable C02201_RC.N03054_a n03054_a) {
        C05125_db.getInstance().fK().k("ofMipmapType", n03054_a.ordinal());
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.a((C02201_RC.N03054_a)((Object)object));
    }
}

