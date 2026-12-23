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

class C02217_RS
implements C02392_Ui<Float> {
    final /* synthetic */ C02201_RC aIO;

    C02217_RS(C02201_RC c02201_RC) {
        this.aIO = c02201_RC;
    }

    public void d(@Nullable Float f) {
        C05125_db.minecraft.Vi();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.d((Float)object);
    }
}

