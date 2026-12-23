/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03704_abl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05629_nB;

class C03705_abm
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03704_abl aUI;

    C03705_abm(C03704_abl c03704_abl) {
        this.aUI = c03704_abl;
    }

    public Boolean d(Boolean bl) {
        if (!this.aUI.isEnabled()) {
            return false;
        }
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
            if (!C05125_db.getInstance().fI().p(C05629_nB.class)) {
                C03704_abl.a(this.aUI);
            } else {
                C05125_db.getInstance().fI().o(C05629_nB.class);
            }
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

