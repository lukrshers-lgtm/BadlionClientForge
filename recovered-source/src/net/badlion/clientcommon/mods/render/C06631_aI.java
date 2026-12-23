/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02392_Ui;
import net.badlion.clientcommon.mods.render.C06624_aB;
import org.jetbrains.annotations.Nullable;

class C06631_aI
implements C02392_Ui<String> {
    final /* synthetic */ C02108_PP aJA;
    final /* synthetic */ C06624_aB cbz;

    C06631_aI(C06624_aB c06624_aB, C02108_PP c02108_PP) {
        this.cbz = c06624_aB;
        this.aJA = c02108_PP;
    }

    public void dx(@Nullable String string) {
        this.aJA.d(null);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

