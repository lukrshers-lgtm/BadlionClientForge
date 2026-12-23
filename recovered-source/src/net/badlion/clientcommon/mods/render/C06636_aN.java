/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06634_aL;

class C06636_aN
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06634_aL cbC;

    C06636_aN(C06634_aL c06634_aL) {
        this.cbC = c06634_aL;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
            C06634_aL c06634_aL = this.cbC;
            C06634_aL.a(c06634_aL, C06634_aL.c(c06634_aL) ^ true);
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

