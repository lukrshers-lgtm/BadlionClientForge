/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05820_qh;
import net.badlion.a.C06241_ye;

class C05822_qj
implements Runnable {
    final /* synthetic */ C06241_ye Lm;
    final /* synthetic */ C05820_qh Ll;

    C05822_qj(C05820_qh c05820_qh, C06241_ye c06241_ye) {
        this.Ll = c05820_qh;
        this.Lm = c06241_ye;
    }

    @Override
    public void run() {
        try {
            String string = this.Lm.bC("altmainmenu");
            if (string != null && !string.isEmpty()) {
                C05125_db.minecraft.dI(string);
            }
        }
        catch (Exception exception) {
            C05820_qh.eR().catching((Throwable)exception);
        }
    }
}

