/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;

class C02156_QK
implements C02392_Ui<Integer> {
    final /* synthetic */ C02194_Qw aHN;

    C02156_QK(C02194_Qw c02194_Qw) {
        this.aHN = c02194_Qw;
    }

    public void j(Integer n) {
        C05125_db.getInstance().fK().k("ofVignette", n);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.j((Integer)object);
    }
}

