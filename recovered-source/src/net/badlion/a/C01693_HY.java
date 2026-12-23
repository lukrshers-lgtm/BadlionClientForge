/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01692_HX;
import net.badlion.a.C01694_HZ;
import net.badlion.a.C05125_db;

class C01693_HY
implements Runnable {
    final /* synthetic */ C01692_HX akb;

    C01693_HY(C01692_HX c01692_HX) {
        this.akb = c01692_HX;
    }

    @Override
    public void run() {
        C05125_db.minecraft.q(new C01694_HZ(this));
    }
}

