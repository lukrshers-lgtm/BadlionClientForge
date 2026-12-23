/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06920_aF;

final class C06923_aI
implements C06920_aF.N08490_b {
    final /* synthetic */ String cGk;
    final /* synthetic */ boolean cdk;

    C06923_aI(String string, boolean bl) {
        this.cGk = string;
        this.cdk = bl;
    }

    @Override
    public void close() {
        C06920_aF.glPopMatrix(this.cGk, this.cdk);
    }
}

