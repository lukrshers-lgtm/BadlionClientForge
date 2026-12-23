/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02395_Ul;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;

class C02305_TA
implements C02395_Ul {
    final /* synthetic */ C02508_Ws aHK;
    final /* synthetic */ C02348_Tr aKl;

    C02305_TA(C02348_Tr c02348_Tr, C02508_Ws c02508_Ws) {
        this.aKl = c02348_Tr;
        this.aHK = c02508_Ws;
    }

    @Override
    public void onResize(C02107_PO c02107_PO, int n, int n2) {
        C05125_db.minecraft.k((C02508_Ws)null);
        new C02348_Tr(this.aHK);
    }
}

