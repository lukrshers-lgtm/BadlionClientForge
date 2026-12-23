/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06787_db;

class C06789_dd
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06787_db ceP;

    C06789_dd(C06787_db c06787_db) {
        this.ceP = c06787_db;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
            C06787_db.a(this.ceP).setValue(C06787_db.a(this.ceP).getValue() == false);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

