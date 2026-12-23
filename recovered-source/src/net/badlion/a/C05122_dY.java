/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05121_dX;
import net.badlion.a.C05125_db;
import net.badlion.a.C06067_vP;

class C05122_dY
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05121_dX oH;

    C05122_dY(C05121_dX c05121_dX) {
        this.oH = c05121_dX;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && !C05125_db.getInstance().fC().ayw()) {
            C05125_db.getInstance().fI().h(C06067_vP.class);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

