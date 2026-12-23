/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02392_Ui;
import net.badlion.a.C03340_aMb;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

final class C02207_RI
implements C02392_Ui<Boolean> {
    C02207_RI() {
    }

    public void q(@Nullable Boolean bl) {
        C05125_db.getInstance().fK().k("ofNaturalTextures", bl);
        C03340_aMb.update(bl);
        C03340_aMb.clearCache();
        C05125_db.minecraft.Vh();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.q((Boolean)object);
    }
}

