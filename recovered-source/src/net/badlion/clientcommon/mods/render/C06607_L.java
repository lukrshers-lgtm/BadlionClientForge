/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06606_K;

class C06607_L
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06606_K caG;

    C06607_L(C06606_K c06606_K) {
        this.caG = c06606_K;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
            C06606_K.a(this.caG).setValue(!C06606_K.a(this.caG).booleanValue());
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

