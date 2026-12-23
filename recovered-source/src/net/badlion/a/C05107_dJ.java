/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05516_kv;

class C05107_dJ
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05106_dI oD;

    C05107_dJ(C05106_dI c05106_dI) {
        this.oD = c05106_dI;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && !C05125_db.getInstance().fC().ayw()) {
            C05125_db.getInstance().fI().h(C05516_kv.class);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

