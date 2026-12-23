/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;

final class C02301_Sx
implements C02392_Ui<Boolean> {
    C02301_Sx() {
    }

    public void q(Boolean bl) {
        C05125_db.getInstance().fK().k("ofDynamicFov", bl);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.q((Boolean)object);
    }
}

