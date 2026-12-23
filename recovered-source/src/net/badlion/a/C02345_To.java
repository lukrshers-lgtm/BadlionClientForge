/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02342_Tl;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C03333_aMU;
import org.jetbrains.annotations.Nullable;

class C02345_To
implements C02392_Ui<String> {
    final /* synthetic */ C03333_aMU aJX;
    final /* synthetic */ C02342_Tl aJW;

    C02345_To(C02342_Tl c02342_Tl, C03333_aMU c03333_aMU) {
        this.aJW = c02342_Tl;
        this.aJX = c03333_aMU;
    }

    public void dx(@Nullable String string) {
        this.aJX.ni(string);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

