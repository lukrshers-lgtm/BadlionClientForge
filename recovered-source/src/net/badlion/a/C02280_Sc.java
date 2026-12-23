/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

final class C02280_Sc
implements C02392_Ui<Float> {
    C02280_Sc() {
    }

    public void d(@Nullable Float f) {
        ArrayList<Float> arrayList = new ArrayList<Float>(Arrays.asList(Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), Float.valueOf(6.0f), Float.valueOf(8.0f), Float.valueOf(12.0f), Float.valueOf(16.0f)));
        int n = arrayList.indexOf(f);
        if (n == -1) {
            n = 0;
        }
        C05125_db.getInstance().fK().k("ofAaLevel", n);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.d((Float)object);
    }
}

