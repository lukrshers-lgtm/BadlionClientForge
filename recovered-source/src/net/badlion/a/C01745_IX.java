/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;

class C01745_IX
implements Runnable {
    final /* synthetic */ C01739_IR Si;
    final /* synthetic */ C01740_IS ame;

    C01745_IX(C01740_IS c01740_IS, C01739_IR c01739_IR) {
        this.ame = c01740_IS;
        this.Si = c01739_IR;
    }

    @Override
    public void run() {
        File file = new File(C01740_IS.c(this.ame), this.Si.getName() + ".json");
        if (C01740_IS.a(this.ame, this.Si, file)) {
            C01740_IS.qI().info("Saved menu style: " + file.getName());
        } else {
            C01740_IS.qI().warn("Failed to save menu style: " + file.getName());
        }
    }
}

