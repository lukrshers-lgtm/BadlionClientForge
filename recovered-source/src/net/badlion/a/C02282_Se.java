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

final class C02282_Se
implements C02392_Ui<Boolean> {
    C02282_Se() {
    }

    public void q(@Nullable Boolean bl) {
        C05125_db.getInstance().fK().k("ofRandomEntities", bl);
        C05125_db.jT.update(bl);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.q((Boolean)object);
    }
}

