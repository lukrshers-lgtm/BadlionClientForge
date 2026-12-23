/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04555_aro
extends C04054_aiQ {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    @C04045_aiH
    private final transient C04170_aka.N05315_a bMR = new C04170_aka.N05315_a().aHX().hq("> Your bottle of thunder has fully charged!").a((c04171_akb, matcher) -> C04083_ait.bhb.a(C06479_u.N07948_a.THUNDER_BOTTLE_FULL, System.currentTimeMillis()));

    public C04555_aro() {
        super(C04053_aiP.FISHING_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Full Thunder Bottle Alert", new Object[0]), this.enabled);
    }
}

