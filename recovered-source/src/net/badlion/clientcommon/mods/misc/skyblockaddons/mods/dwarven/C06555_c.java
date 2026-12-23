/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06553_a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06556_d;

class C06555_c
implements Runnable {
    final /* synthetic */ C06553_a bRb;

    C06555_c(C06553_a c06553_a) {
        this.bRb = c06553_a;
    }

    @Override
    public void run() {
        C05125_db.minecraft.q(new C06556_d(this));
    }
}

