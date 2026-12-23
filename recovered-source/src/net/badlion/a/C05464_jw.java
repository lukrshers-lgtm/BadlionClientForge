/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03373_aNH;
import net.badlion.a.C05455_jn;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C05464_jw
implements C07049_cx<Boolean> {
    final /* synthetic */ MutableBoolean BV;
    final /* synthetic */ C05455_jn BR;

    C05464_jw(C05455_jn c05455_jn, MutableBoolean mutableBoolean) {
        this.BR = c05455_jn;
        this.BV = mutableBoolean;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            if (this.BR.BL == C03373_aNH.SPRAYS) {
                this.BV.setValue(false);
            } else {
                this.BV.setValue(true);
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

