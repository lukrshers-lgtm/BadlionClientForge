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

public class C04401_aot
extends C04399_aor {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Steak Stake Alert", new Object[0]), this.enabled);
    }

    @C04049_aiL(aDU=5)
    private void update() {
        this.aRs().forEach(string -> {
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
            if (string2.contains("Bloodfiend") && string2.contains("\u0489")) {
                C04083_ait.bhb.a(C06479_u.N07948_a.STEAK_STAKE, System.currentTimeMillis());
                C04083_ait.bhb.E(C02489_WZ.DARK_BLUE.getModColor());
            }
        });
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

