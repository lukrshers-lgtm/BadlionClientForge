/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02352_Tv
implements C02392_Ui<String> {
    final /* synthetic */ AtomicReference aKm;
    final /* synthetic */ C02348_Tr aKl;

    C02352_Tv(C02348_Tr c02348_Tr, AtomicReference atomicReference) {
        this.aKl = c02348_Tr;
        this.aKm = atomicReference;
    }

    public void dx(@Nullable String string) {
        C02348_Tr.a(this.aKl).d(null);
        new C02277_SZ(C05125_db.jV.bGA(), ((C02107_PO)this.aKm.get()).dd());
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

