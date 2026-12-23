/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.clientcommon.mods.render.C06621_Z;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06659_ak
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06621_Z cbb;

    C06659_ak(C06621_Z c06621_Z) {
        this.cbb = c06621_Z;
    }

    public void g(MutableBoolean mutableBoolean) {
        C06621_Z.e(this.cbb).update(null);
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        if (c05656_nc != null) {
            c05656_nc.d(this.cbb);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

