/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01514_EE;
import net.badlion.clientcommon.util.C07049_cx;

class C01515_EF
implements C07049_cx<String> {
    final /* synthetic */ C07049_cx aeU;
    final /* synthetic */ C01514_EE aeV;

    C01515_EF(C01514_EE c01514_EE, C07049_cx c07049_cx) {
        this.aeV = c01514_EE;
        this.aeU = c07049_cx;
    }

    public void av(String string) {
        if (string.length() > 0) {
            try {
                float f = Float.parseFloat(string);
                if (f < C01514_EE.a(this.aeV)) {
                    f = C01514_EE.a(this.aeV);
                    C01514_EE.b(this.aeV).cf(String.valueOf(f));
                }
                if (f > C01514_EE.c(this.aeV)) {
                    f = C01514_EE.c(this.aeV);
                    C01514_EE.b(this.aeV).cf(String.valueOf(f));
                }
                this.aeU.update(String.valueOf(f));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

