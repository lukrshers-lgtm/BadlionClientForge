/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C04740_avN;
import net.badlion.a.C05125_db;

class C04741_avO
implements Function<Boolean, Boolean> {
    final /* synthetic */ C04740_avN ciT;

    C04741_avO(C04740_avN c04740_avN) {
        this.ciT = c04740_avN;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
            return C04740_avN.a(this.ciT);
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

