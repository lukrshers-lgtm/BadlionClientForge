/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06750_cV;

class C06753_cY
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06750_cV ceL;

    C06753_cY(C06750_cV c06750_cV) {
        this.ceL = c06750_cV;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
            C06750_cV.a(this.ceL, 0.0);
            C06750_cV.b(this.ceL, 0.0);
            C06750_cV.a(this.ceL, "0 m/s");
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

