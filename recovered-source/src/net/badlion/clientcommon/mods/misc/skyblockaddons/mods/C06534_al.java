/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06534_al
extends C04054_aiQ {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showBankBalance = new MutableBoolean(false);
    private transient String bKp;

    public C06534_al() {
        super(C04053_aiP.OTHER_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Show Bank Balance In Sidebar", new Object[0]), this.showBankBalance);
    }

    @C04049_aiL(aDU=5)
    public void aUH() {
        C04083_ait.bhB.iA("Profile").flatMap(c04447_apm -> c04447_apm.iF("Bank")).ifPresent(string -> {
            this.bKp = "Bank: " + (Object)((Object)C02489_WZ.GOLD) + string;
        });
    }

    public Optional<String> aUI() {
        if (!this.isEnabled()) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.bKp);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.showBankBalance.isTrue();
    }
}

