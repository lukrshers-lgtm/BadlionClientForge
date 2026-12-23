/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.clientcommon.mods.render.C06838_z;

class C06596_B
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06838_z cab;

    C06596_B(C06838_z c06838_z) {
        this.cab = c06838_z;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && this.cab.isEnabled()) {
            C06838_z.bZY = 0;
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

