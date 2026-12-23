/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02050_OK;
import net.badlion.a.C05125_db;

final class C02051_OL
implements Runnable {
    final /* synthetic */ Runnable aEc;

    C02051_OL(Runnable runnable) {
        this.aEc = runnable;
    }

    @Override
    public void run() {
        if (!C02050_OK.RD().tryLock()) {
            return;
        }
        try {
            C05125_db.minecraft.Va().acI();
            C05125_db.minecraft.q(this.aEc);
            C02050_OK.RD().unlock();
        }
        finally {
            C02050_OK.RD().unlock();
        }
    }
}

