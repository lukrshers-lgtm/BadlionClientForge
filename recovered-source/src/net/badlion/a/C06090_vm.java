/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C06018_uT;

class C06090_vm
implements C01428_CY.N02183_a {
    final /* synthetic */ C06018_uT PZ;

    C06090_vm(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    @Override
    public boolean onMove(C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        C06018_uT.a(this.PZ, c01483_Da, c01483_Da2, c01428_CY);
        C06018_uT.e(this.PZ);
        return true;
    }
}

