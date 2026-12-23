/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C04685_auL;
import net.badlion.a.C04696_auW;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06937_aW;
import net.badlion.clientcommon.util.C07049_cx;

class C04687_auN
implements C07049_cx<String> {
    final /* synthetic */ C04696_auW cig;
    final /* synthetic */ C04685_auL cih;

    C04687_auN(C04685_auL c04685_auL, C04696_auW c04696_auW) {
        this.cih = c04685_auL;
        this.cig = c04696_auW;
    }

    public void av(String string) {
        try {
            if (C05125_db.getInstance().fr().is1_12AndUp()) {
                return;
            }
            int n = Integer.parseInt(string);
            this.cig.hl(n);
            String string2 = this.cig.BB().aaG().replace("minecraft:", "");
            C02444_Vh c02444_Vh = C06937_aW.H(string2, n);
            if (!c02444_Vh.isEmpty()) {
                this.cig.x(c02444_Vh);
                this.cig.setName(c02444_Vh.getDisplayName());
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

