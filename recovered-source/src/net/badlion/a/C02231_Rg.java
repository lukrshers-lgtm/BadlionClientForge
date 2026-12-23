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

final class C02231_Rg
implements C02392_Ui<String> {
    C02231_Rg() {
    }

    public void dx(@Nullable String string) {
        if ("Current".equals(string) || "Unknown".equals(string)) {
            C05125_db.minecraft.dL(null);
        } else {
            C05125_db.minecraft.dL(string);
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

