/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02299_Sv;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C03282_aLW;
import net.badlion.a.C05125_db;

final class C02298_Su
implements C02392_Ui<Integer> {
    C02298_Su() {
    }

    public void j(Integer n) {
        C05125_db.getInstance().fK().k("ofDynamicLights", n);
        C03282_aLW.update(n);
        C05125_db.jp.b(new C02299_Sv(this), 20L);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.j((Integer)object);
    }
}

