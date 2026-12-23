/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

final class C02210_RL
implements C02392_Ui<Boolean> {
    C02210_RL() {
    }

    public void q(@Nullable Boolean bl) {
        C05125_db.getInstance().fK().k("ofCustomGuis", (boolean)bl);
        C05125_db.jR.bFB();
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.q((Boolean)object);
    }
}

