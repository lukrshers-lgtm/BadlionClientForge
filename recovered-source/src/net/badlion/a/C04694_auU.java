/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04681_auH;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04694_auU
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04681_auH cif;

    C04694_auU(C04681_auH c04681_auH) {
        this.cif = c04681_auH;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (mutableBoolean.booleanValue()) {
            this.cif.lock();
        } else {
            this.cif.unlock();
        }
        this.cif.gF(false);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

