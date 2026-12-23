/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01538_Ec;
import net.badlion.a.C01539_Ed;
import net.badlion.a.C05538_lQ;

class C01540_Ee
implements Runnable {
    final /* synthetic */ C01539_Ed adt;

    C01540_Ee(C01539_Ed c01539_Ed) {
        this.adt = c01539_Ed;
    }

    @Override
    public void run() {
        try {
            C05538_lQ.a(C01538_Ec.a(this.adt.ads), C01538_Ec.b(this.adt.ads).zs());
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

