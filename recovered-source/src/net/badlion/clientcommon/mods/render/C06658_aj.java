/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C04709_auj;
import net.badlion.clientcommon.mods.render.C06621_Z;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06658_aj
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06621_Z cbb;

    C06658_aj(C06621_Z c06621_Z) {
        this.cbb = c06621_Z;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (mutableBoolean.isTrue()) {
            C06621_Z.a(this.cbb, C04709_auj.HORIZONTAL);
        } else {
            C06621_Z.a(this.cbb, C04709_auj.VERTICAL);
        }
        C06621_Z.e(this.cbb).update(null);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

