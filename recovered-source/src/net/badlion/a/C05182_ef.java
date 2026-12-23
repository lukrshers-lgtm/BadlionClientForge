/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.a.C05180_ed;
import net.badlion.a.C05519_ky;

class C05182_ef
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05180_ed oJ;

    C05182_ef(C05180_ed c05180_ed) {
        this.oJ = c05180_ed;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && !C05125_db.getInstance().fC().ayw()) {
            C05125_db.getInstance().fI().h(C05519_ky.class);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

