/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03710_abr;
import net.badlion.a.C05125_db;

class C03713_abu
implements Runnable {
    final /* synthetic */ C03710_abr aUU;

    C03713_abu(C03710_abr c03710_abr) {
        this.aUU = c03710_abr;
    }

    @Override
    public void run() {
        float f = (float)C05125_db.minecraft.UI() / 1920.0f * 2.5f;
        C05125_db.iW.ci(C03710_abr.e(this.aUU).floatValue() * f);
    }
}

