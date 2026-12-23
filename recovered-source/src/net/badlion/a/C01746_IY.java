/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01740_IS;

class C01746_IY
implements Runnable {
    final /* synthetic */ String FN;
    final /* synthetic */ C01740_IS ame;

    C01746_IY(C01740_IS c01740_IS, String string) {
        this.ame = c01740_IS;
        this.FN = string;
    }

    @Override
    public void run() {
        File file = new File(C01740_IS.c(this.ame), this.FN + ".json");
        if (file.exists()) {
            if (file.delete()) {
                C01740_IS.qI().info("Deleted menu style: " + file.getName());
            } else {
                C01740_IS.qI().warn("Failed to delete menu style: " + file.getName());
            }
        }
    }
}

