/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03651_aal;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03652_aam
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03651_aal aSY;

    C03652_aam(C03651_aal c03651_aal) {
        this.aSY = c03651_aal;
    }

    public void g(MutableBoolean mutableBoolean) {
        C03651_aal.access$000(this.aSY).setValue(mutableBoolean.getValue());
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

