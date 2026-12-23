/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06405_m;

final class C07019_bz
implements Runnable {
    C07019_bz() {
    }

    @Override
    public void run() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd != null) {
            for (C02367_UJ c02367_UJ : c02599_Yd.getEntities()) {
                C06405_m.a(c02367_UJ);
            }
        }
    }
}

