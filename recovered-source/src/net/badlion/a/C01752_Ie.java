/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01751_Id;
import net.badlion.clientcommon.util.C07049_cx;

class C01752_Ie
implements C07049_cx<Boolean> {
    final /* synthetic */ C01751_Id akn;

    C01752_Ie(C01751_Id c01751_Id) {
        this.akn = c01751_Id;
    }

    public void f(Boolean bl) {
        if (!bl.booleanValue()) {
            return;
        }
        this.akn.akh.a(this.akn.akf, true);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

