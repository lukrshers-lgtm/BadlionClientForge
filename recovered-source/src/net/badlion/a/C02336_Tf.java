/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02277_SZ;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C03410_aNs;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02336_Tf
implements C02392_Ui<String> {
    final /* synthetic */ C03330_aMR aJK;
    final /* synthetic */ C02508_Ws aHK;
    final /* synthetic */ C03410_aNs aJR;
    final /* synthetic */ C02277_SZ aJL;

    C02336_Tf(C02277_SZ c02277_SZ, C03330_aMR c03330_aMR, C02508_Ws c02508_Ws, C03410_aNs c03410_aNs) {
        this.aJL = c02277_SZ;
        this.aJK = c03330_aMR;
        this.aHK = c02508_Ws;
        this.aJR = c03410_aNs;
    }

    public void dx(@Nullable String string) {
        this.aJK.bGI();
        C05125_db.minecraft.k((C02508_Ws)null);
        new C02277_SZ(this.aJK, this.aHK, this.aJR, C02277_SZ.a(this.aJL));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

