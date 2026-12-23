/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04399_aor;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04397_aop
extends C04399_aor {
    private static final C02797_aCO bDZ = new C02797_aCO(0x77FF0000);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient C02367_UJ bEa;

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Blood Ichor Highlight", new Object[0]), this.enabled);
    }

    @C04049_aiL(aDU=5)
    private void update() {
        if (this.bEa == null) {
            this.aRr();
            return;
        }
        if (this.bEa.isDead()) {
            this.bEa = null;
        }
    }

    private void aRr() {
        this.Q(4.0, 3.0, 1.0).forEach(c02367_UJ -> {
            if (this.bEa != null) {
                return;
            }
            if (!c02367_UJ.WP() || c02367_UJ.WQ() || c02367_UJ.XF() == null || c02367_UJ.XF().isEmpty()) {
                return;
            }
            C02444_Vh c02444_Vh = c02367_UJ.XF();
            String string = C04569_asB.ah(c02444_Vh).orElse(null);
            if (string == null) {
                return;
            }
            if (string.endsWith("/492f08c1294829d471a8e0109a06fb6ae717e5faf3e0808408a66d889227dac7")) {
                this.bEa = c02367_UJ;
            }
        });
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        if (this.bEa == null) {
            return;
        }
        C07034_ci.a(this.bEa.lO() - 0.5, this.bEa.lP(), this.bEa.lQ() - 0.5, bDZ, true, c05228_fY.lY());
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

