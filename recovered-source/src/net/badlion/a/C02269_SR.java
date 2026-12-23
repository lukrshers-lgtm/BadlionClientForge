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

final class C02269_SR
implements C02392_Ui<Float> {
    C02269_SR() {
    }

    public void d(@Nullable Float f) {
        C05125_db.getInstance().fK().k("ofAoLevel", Float.valueOf(f.floatValue() / 100.0f));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.d((Float)object);
    }
}

