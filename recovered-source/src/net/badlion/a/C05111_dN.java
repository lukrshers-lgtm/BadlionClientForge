/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05110_dM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05401_im;

class C05111_dN
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05110_dM oF;

    C05111_dN(C05110_dM c05110_dM) {
        this.oF = c05110_dM;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && !C05125_db.getInstance().fC().ayw()) {
            C05125_db.getInstance().fI().h(C05401_im.class);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

