/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06227_yQ;

class C06228_yR
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06227_yQ UT;

    C06228_yR(C06227_yQ c06227_yQ) {
        this.UT = c06227_yQ;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && !C05125_db.getInstance().fC().ayw()) {
            return this.UT.h(C05367_iE.class);
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

