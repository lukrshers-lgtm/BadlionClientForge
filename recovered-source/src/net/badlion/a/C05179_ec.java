/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.a.C05178_eb;
import net.badlion.a.C05656_nc;

class C05179_ec
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05178_eb oI;

    C05179_ec(C05178_eb c05178_eb) {
        this.oI = c05178_eb;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && !C05125_db.getInstance().fC().ayw()) {
            C05125_db.getInstance().fI().h(C05656_nc.rb());
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

