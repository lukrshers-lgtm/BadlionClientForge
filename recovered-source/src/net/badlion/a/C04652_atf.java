/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04651_ate;
import net.badlion.clientcommon.util.C07049_cx;

class C04652_atf
implements C07049_cx<String> {
    final /* synthetic */ C04651_ate bYx;

    C04652_atf(C04651_ate c04651_ate) {
        this.bYx = c04651_ate;
    }

    public void av(String string) {
        if (string.isEmpty()) {
            return;
        }
        try {
            int n = Integer.parseInt(string);
            if (n <= 0) {
                return;
            }
            this.bYx.bYt.gP(n);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

