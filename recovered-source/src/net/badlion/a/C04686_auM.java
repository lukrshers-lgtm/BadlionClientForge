/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04685_auL;
import net.badlion.a.C04696_auW;
import net.badlion.clientcommon.util.C06937_aW;
import net.badlion.clientcommon.util.C07049_cx;

class C04686_auM
implements C07049_cx<String> {
    final /* synthetic */ C04696_auW cig;
    final /* synthetic */ C04685_auL cih;

    C04686_auM(C04685_auL c04685_auL, C04696_auW c04696_auW) {
        this.cih = c04685_auL;
        this.cig = c04696_auW;
    }

    public void av(String string) {
        try {
            if (this.cig.aaG().equals(string)) {
                return;
            }
            C02444_Vh c02444_Vh = C06937_aW.H(string.toLowerCase(Locale.ROOT), 0);
            if (!c02444_Vh.isEmpty()) {
                this.cig.x(c02444_Vh);
                this.cig.setName(c02444_Vh.getDisplayName());
                this.cig.gG(C06937_aW.mv(c02444_Vh.aaG()));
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

