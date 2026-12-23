/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05685_oE;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C05686_oF
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C05685_oE Ig;

    C05686_oF(C05685_oE c05685_oE) {
        this.Ig = c05685_oE;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (!C05685_oE.a(this.Ig)) {
            return;
        }
        C05685_oE.a(this.Ig, System.currentTimeMillis());
        C05125_db.minecraft.UT().dp(50);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

