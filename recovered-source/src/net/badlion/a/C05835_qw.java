/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05832_qt;

class C05835_qw
implements C01343_At.N02094_a {
    final /* synthetic */ C05832_qt LB;

    C05835_qw(C05832_qt c05832_qt) {
        this.LB = c05832_qt;
    }

    @Override
    public void onClick() {
        try {
            int n = C05832_qt.b(this.LB).getIndex();
            String string = (String)C05832_qt.c(this.LB).get(n);
            if (string != null && !string.isEmpty()) {
                C05125_db.minecraft.dI(string);
            }
        }
        catch (Exception exception) {
            C05832_qt.qI().catching((Throwable)exception);
        }
    }
}

