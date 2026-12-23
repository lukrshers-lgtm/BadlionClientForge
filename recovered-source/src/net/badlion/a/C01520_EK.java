/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01519_EJ;
import net.badlion.clientcommon.util.C07049_cx;

class C01520_EK
implements C07049_cx<String> {
    final /* synthetic */ C07049_cx aeU;
    final /* synthetic */ C01519_EJ afb;

    C01520_EK(C01519_EJ c01519_EJ, C07049_cx c07049_cx) {
        this.afb = c01519_EJ;
        this.aeU = c07049_cx;
    }

    public void av(String string) {
        if (string.length() > 0) {
            try {
                int n = Integer.parseInt(string);
                if (C01519_EJ.a(this.afb) != null && n < C01519_EJ.a(this.afb)) {
                    return;
                }
                if (C01519_EJ.b(this.afb) != null && n > C01519_EJ.b(this.afb)) {
                    return;
                }
                if (this.aeU != null) {
                    this.aeU.update(n);
                }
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

