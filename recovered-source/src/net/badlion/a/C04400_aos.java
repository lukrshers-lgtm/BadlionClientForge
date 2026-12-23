/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04399_aor;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04400_aos
extends C04399_aor {
    private static final C02797_aCO bEb = new C02797_aCO(-65536);
    private static final C02797_aCO bEc = new C02797_aCO(-1996554240);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient C02367_UJ bEd;

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Killer Spring Highlight", new Object[0]), this.enabled);
    }

    @C04049_aiL(aDU=5)
    private void update() {
        if (this.bEd != null) {
            return;
        }
        this.P(3.0, 3.0, 3.0).forEach(c02367_UJ -> {
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR());
            if (string.startsWith("BOOM ")) {
                this.bEd = c02367_UJ;
            }
        });
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        if (this.bEd == null || this.bEd.isDead()) {
            this.bEd = null;
            return;
        }
        C07034_ci.a(this.bEd, 1.0, -5.0, bEc, 3.0f, true, true, c05228_fY.lY());
        C07034_ci.a(this.bEd, 1.0, -5.0, bEb, 3.0f, false, true, c05228_fY.lY());
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

