/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01931_Ly$N02739_a;

class C01881_LA
implements Runnable {
    final /* synthetic */ C01931_Ly$N02739_a arX;

    C01881_LA(C01931_Ly$N02739_a n02739_a) {
        this.arX = n02739_a;
    }

    @Override
    public void run() {
        C01931_Ly$N02739_a c01931_Ly$N02739_a = this.arX;
        try {
            C01931_Ly$N02739_a.a(c01931_Ly$N02739_a, C01931_Ly$N02739_a.a(c01931_Ly$N02739_a).call());
        }
        catch (Throwable throwable) {
            C01931_Ly$N02739_a.a(c01931_Ly$N02739_a, throwable);
        }
    }
}

