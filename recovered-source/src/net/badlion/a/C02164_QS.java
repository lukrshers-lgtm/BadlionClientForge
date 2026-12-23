/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02164_QS
implements C02392_Ui<Integer> {
    final /* synthetic */ C02194_Qw aHN;

    C02164_QS(C02194_Qw c02194_Qw) {
        this.aHN = c02194_Qw;
    }

    public void j(@Nullable Integer n) {
        C05125_db.getInstance().fK().k("ofTrees", n);
        C05125_db.jg.abI();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}

