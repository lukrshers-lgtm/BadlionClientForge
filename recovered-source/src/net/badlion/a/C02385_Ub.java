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

final class C02385_Ub
implements C02392_Ui<Integer> {
    C02385_Ub() {
    }

    public void j(@Nullable Integer n) {
        if (n != null && n != -1) {
            C05125_db.getInstance().fK().k("ofChatBackground", n);
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}

