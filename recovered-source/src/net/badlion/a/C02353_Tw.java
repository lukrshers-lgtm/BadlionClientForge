/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02175_Qd;
import net.badlion.a.C02183_Ql;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02353_Tw
implements C02392_Ui<C02183_Ql> {
    final /* synthetic */ C02175_Qd aKn;
    final /* synthetic */ C02348_Tr aKl;

    C02353_Tw(C02348_Tr c02348_Tr, C02175_Qd c02175_Qd) {
        this.aKl = c02348_Tr;
        this.aKn = c02175_Qd;
    }

    public void d(@Nullable C02183_Ql c02183_Ql) {
        if (c02183_Ql.getDisplayName().equals(C05125_db.jV.bGA().cRx)) {
            return;
        }
        C05125_db.jV.bGA().bGH();
        C05125_db.jV.nb(c02183_Ql.getDisplayName());
        C02348_Tr.a(this.aKl, this.aKn);
        try {
            C05125_db.jV.bGA().bGG();
        }
        catch (Exception exception) {
            C02348_Tr.LC().error("Error while reloading {}", (Object)C05125_db.jV.bGA().cRx, (Object)exception);
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.d((C02183_Ql)object);
    }
}

