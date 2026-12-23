/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C05624_mx;

class C05625_my
implements C01428_CY.N02183_a {
    final /* synthetic */ C05624_mx FK;

    C05625_my(C05624_mx c05624_mx) {
        this.FK = c05624_mx;
    }

    @Override
    public boolean onMove(C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        boolean bl = this.FK.b(c01483_Da, c01483_Da2);
        if (bl) {
            this.FK.sa();
        }
        return bl;
    }
}

