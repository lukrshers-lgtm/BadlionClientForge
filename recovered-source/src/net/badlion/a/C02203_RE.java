/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02392_Ui;
import net.badlion.a.C03213_aKG;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

final class C02203_RE
implements C02392_Ui<Integer> {
    C02203_RE() {
    }

    public void j(@Nullable Integer n) {
        C05125_db.getInstance().fK().k("ofBetterGrass", n);
        C03213_aKG.update(n);
        C03213_aKG.clearCache();
        C05125_db.minecraft.Vh();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}

