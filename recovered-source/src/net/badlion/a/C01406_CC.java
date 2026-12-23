/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01404_CA;

class C01406_CC
implements C01343_At.N02094_a {
    final /* synthetic */ C01404_CA abi;

    C01406_CC(C01404_CA c01404_CA) {
        this.abi = c01404_CA;
    }

    @Override
    public void onClick() {
        C01404_CA.e(this.abi).rE();
        C01404_CA.f(this.abi).getElements().remove(C01404_CA.e(this.abi));
        C01404_CA.a(this.abi, null);
    }
}

