/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02355_Ty
implements C02392_Ui<String> {
    final /* synthetic */ C02348_Tr aKl;

    C02355_Ty(C02348_Tr c02348_Tr) {
        this.aKl = c02348_Tr;
    }

    public void dx(@Nullable String string) {
        C05125_db.minecraft.dI("http://optifine.net/shaderPacks");
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

