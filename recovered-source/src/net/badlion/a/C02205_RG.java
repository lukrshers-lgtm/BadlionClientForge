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

final class C02205_RG
implements C02392_Ui<Boolean> {
    C02205_RG() {
    }

    public void q(@Nullable Boolean bl) {
        C05125_db.getInstance().fK().k("ofCustomColors", bl);
        C05125_db.jU.update(false);
        C05125_db.minecraft.Vh();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.q((Boolean)object);
    }
}

