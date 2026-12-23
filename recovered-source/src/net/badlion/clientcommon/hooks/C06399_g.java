/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.C02108_PP;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C05125_db;

final class C06399_g
implements Runnable {
    C06399_g() {
    }

    @Override
    public void run() {
        C02108_PP.aGB.UB();
        if (C03210_aKD.bEz()) {
            C05125_db.jV.reload();
        }
        if (C05125_db.jz != null) {
            C05125_db.jz.SD();
        }
    }
}

