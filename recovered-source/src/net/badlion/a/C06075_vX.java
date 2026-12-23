/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C04805_awZ;
import net.badlion.a.C06067_vP;
import net.badlion.a.C06067_vP$N07457_a;

class C06075_vX
implements Runnable {
    final /* synthetic */ List QD;
    final /* synthetic */ C06067_vP QB;

    C06075_vX(C06067_vP c06067_vP, List list) {
        this.QB = c06067_vP;
        this.QD = list;
    }

    @Override
    public void run() {
        for (C06067_vP$N07457_a c06067_vP$N07457_a : this.QD) {
            if (C06067_vP$N07457_a.b(c06067_vP$N07457_a) || !C06067_vP$N07457_a.c(c06067_vP$N07457_a)) continue;
            C06067_vP$N07457_a.a(c06067_vP$N07457_a, C04805_awZ.u(C06067_vP$N07457_a.a(c06067_vP$N07457_a)));
            C06067_vP$N07457_a.a(c06067_vP$N07457_a, false);
        }
    }
}

