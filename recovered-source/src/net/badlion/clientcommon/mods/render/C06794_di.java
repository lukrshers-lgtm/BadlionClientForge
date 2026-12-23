/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.a.C05772_pm;
import net.badlion.clientcommon.mods.render.C06793_dh;

class C06794_di
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06793_dh cfg;

    C06794_di(C06793_dh c06793_dh) {
        this.cfg = c06793_dh;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && this.cfg.isEnabled()) {
            C05125_db.getInstance().fI().k(C05772_pm.class);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

