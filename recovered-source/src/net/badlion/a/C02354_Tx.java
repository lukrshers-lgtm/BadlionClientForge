/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02354_Tx
implements C02392_Ui<String> {
    final /* synthetic */ C02348_Tr aKl;

    C02354_Tx(C02348_Tr c02348_Tr) {
        this.aKl = c02348_Tr;
    }

    public void dx(@Nullable String string) {
        C05125_db.minecraft.k(new File(C05125_db.minecraft.UF(), "shaderpacks"));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

