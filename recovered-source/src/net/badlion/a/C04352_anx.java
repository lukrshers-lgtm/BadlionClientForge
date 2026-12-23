/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04305_anC;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.Pair;

public class C04352_anx
extends C04054_aiQ {
    private transient C04305_anC<?> bBq;

    public void a(C04305_anC<?> c04305_anC) {
        this.bBq = c04305_anC;
    }

    @C04045_aiH
    public void c(C05228_fY c05228_fY) {
        HashSet hashSet = new HashSet();
        this.bBq.aQa().limit(1000L).forEach(c04304_anB -> {
            C07034_ci.a((double)c04304_anB.getX(), (double)c04304_anB.getY(), (double)c04304_anB.getZ(), 1.0, 1.0, 1.0, new C02797_aCO(-16711936), false, true, c05228_fY.lY());
            c04304_anB.aPZ().forEach(c04304_anB2 -> {
                if (!hashSet.add(Pair.of(c04304_anB, c04304_anB2))) {
                    return;
                }
                C07034_ci.a((double)c04304_anB.getX() + 0.5, (double)c04304_anB.getY() + 0.5, (double)c04304_anB.getZ() + 0.5, (double)c04304_anB2.getX() + 0.5, (double)c04304_anB2.getY() + 0.5, (double)c04304_anB2.getZ() + 0.5, new C02797_aCO(0x55FF0000), 1.0f, false, c05228_fY.lY());
            });
        });
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.bBq != null;
    }
}

