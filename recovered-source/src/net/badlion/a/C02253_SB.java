/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;

class C02253_SB
implements Runnable {
    final /* synthetic */ AtomicReference aJt;
    final /* synthetic */ C02283_Sf aJs;

    C02253_SB(C02283_Sf c02283_Sf, AtomicReference atomicReference) {
        this.aJs = c02283_Sf;
        this.aJt = atomicReference;
    }

    @Override
    public void run() {
        C05125_db.minecraft.VR();
        C02117_PY c02117_PY = (C02117_PY)this.aJt.get();
        C02508_Ws c02508_Ws = this.aJs.aJp.get();
        if (c02117_PY != null && c02508_Ws != null) {
            C02172_Qa c02172_Qa = c02117_PY.Tv();
            int n = (Integer)((C02175_Qd)this.aJt.get()).TL();
            if (n == 0) {
                Integer[] integerArray = C02283_Sf.Ug();
                n = integerArray[integerArray.length - 1];
            }
            int n2 = c02117_PY.getWidth();
            int n3 = c02117_PY.getHeight();
            int n4 = c02172_Qa.aL(n2, c02508_Ws.getWidth()) * n + (n2 - n3) * n;
            int n5 = c02172_Qa.aM(n3, c02508_Ws.getHeight()) * n + n3 / 2 * n;
            C05125_db.minecraft.setCursorPosition(n4, n5);
        }
    }
}

