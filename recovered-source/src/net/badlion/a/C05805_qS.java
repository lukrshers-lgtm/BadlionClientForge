/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05823_qk;
import net.badlion.clientcommon.util.C07049_cx;

public class C05805_qS
extends C05823_qk {
    public C05805_qS(C02613_Yr c02613_Yr) {
        this(c02613_Yr, null);
    }

    public C05805_qS(C02613_Yr c02613_Yr, C07049_cx<Boolean> c07049_cx) {
        super(C01883_LC.b("Reset Mod", new Object[0]), C01883_LC.b("Are you sure you want to reset {0}", c02613_Yr.getDisplayName()), C01883_LC.b("Reset", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, bl -> {
            if (bl.booleanValue()) {
                c02613_Yr.reset();
            }
            if (c07049_cx != null) {
                c07049_cx.update((Boolean)bl);
            }
        });
    }
}

