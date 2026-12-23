/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05114_dQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05745_pL;

class C05115_dR
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05114_dQ oG;

    C05115_dR(C05114_dQ c05114_dQ) {
        this.oG = c05114_dQ;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && !C05125_db.getInstance().fC().ayw()) {
            C05125_db.getInstance().fI().h(C05745_pL.class);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

