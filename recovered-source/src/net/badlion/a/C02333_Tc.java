/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02333_Tc
implements C02392_Ui<String> {
    final /* synthetic */ C03331_aMS aJM;
    final /* synthetic */ AtomicReference aJN;
    final /* synthetic */ C02277_SZ aJL;

    C02333_Tc(C02277_SZ c02277_SZ, C03331_aMS c03331_aMS, AtomicReference atomicReference) {
        this.aJL = c02277_SZ;
        this.aJM = c03331_aMS;
        this.aJN = atomicReference;
    }

    public void dx(@Nullable String string) {
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RSHIFT)) {
            string = this.aJM.defaultValue;
            ((C02175_Qd)this.aJN.get()).s(string);
        }
        this.aJM.setValue(string);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

