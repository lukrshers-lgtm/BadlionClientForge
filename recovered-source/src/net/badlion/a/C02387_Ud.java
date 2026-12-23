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

final class C02387_Ud
implements C02392_Ui<Boolean> {
    C02387_Ud() {
    }

    public void q(@Nullable Boolean bl) {
        if (bl != null) {
            C05125_db.getInstance().fK().k("ofChatShadow", bl);
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.q((Boolean)object);
    }
}

