/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04399_aor;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04402_aou
extends C04399_aor {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient long blZ;

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Twinclaws Alert", new Object[0]), this.enabled);
    }

    @C04049_aiL(aDU=5)
    private void update() {
        if (System.currentTimeMillis() - this.blZ < 5000L) {
            return;
        }
        this.aRs().forEach(string -> {
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
            if (string2.contains("TWINCLAWS")) {
                C04083_ait.bhb.a(C06479_u.N07949_b.TWINCLAWS, System.currentTimeMillis());
                C04083_ait.bhb.gV("Use Holy Ice!");
                C04083_ait.bhb.F(C02489_WZ.AQUA.getModColor());
                this.blZ = System.currentTimeMillis();
            }
        });
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

