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

final class C02281_Sd
implements C02392_Ui<Boolean> {
    C02281_Sd() {
    }

    public void q(@Nullable Boolean bl) {
        C05125_db.getInstance().fK().k("ofEmissiveTextures", bl);
        C05125_db.jW.update(bl);
        if (bl != null && bl.booleanValue()) {
            C05125_db.minecraft.Vi();
        } else {
            C05125_db.minecraft.Vh();
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.q((Boolean)object);
    }
}

