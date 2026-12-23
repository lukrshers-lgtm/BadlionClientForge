/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01740_IS;
import net.badlion.a.C01743_IV;
import net.badlion.a.C05125_db;

class C01742_IU
implements Runnable {
    final /* synthetic */ C01740_IS ame;

    C01742_IU(C01740_IS c01740_IS) {
        this.ame = c01740_IS;
    }

    @Override
    public void run() {
        C05125_db.minecraft.q(new C01743_IV(this));
    }
}

