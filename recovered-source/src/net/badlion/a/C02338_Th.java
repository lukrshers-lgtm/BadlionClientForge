/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02395_Ul;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C03410_aNs;
import net.badlion.a.C05125_db;

class C02338_Th
implements C02395_Ul {
    final /* synthetic */ C03330_aMR aJK;
    final /* synthetic */ C02508_Ws aHK;
    final /* synthetic */ C03410_aNs aJR;
    final /* synthetic */ C02277_SZ aJL;

    C02338_Th(C02277_SZ c02277_SZ, C03330_aMR c03330_aMR, C02508_Ws c02508_Ws, C03410_aNs c03410_aNs) {
        this.aJL = c02277_SZ;
        this.aJK = c03330_aMR;
        this.aHK = c02508_Ws;
        this.aJR = c03410_aNs;
    }

    @Override
    public void onResize(C02107_PO c02107_PO, int n, int n2) {
        C05125_db.minecraft.k((C02508_Ws)null);
        new C02277_SZ(this.aJK, this.aHK, this.aJR, C02277_SZ.a(this.aJL));
    }
}

