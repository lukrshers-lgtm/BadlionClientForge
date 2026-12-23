/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02307_TC
implements C02392_Ui<V> {
    final /* synthetic */ Object aKo;
    final /* synthetic */ AtomicReference aKp;
    final /* synthetic */ C02392_Ui aJP;
    final /* synthetic */ C02348_Tr aKl;

    C02307_TC(C02348_Tr c02348_Tr, Object object, AtomicReference atomicReference, C02392_Ui c02392_Ui) {
        this.aKl = c02348_Tr;
        this.aKo = object;
        this.aKp = atomicReference;
        this.aJP = c02392_Ui;
    }

    @Override
    public void onChange(@Nullable V object) {
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RSHIFT)) {
            object = this.aKo;
            ((C02175_Qd)this.aKp.get()).s(object);
        }
        this.aJP.onChange(object);
    }
}

