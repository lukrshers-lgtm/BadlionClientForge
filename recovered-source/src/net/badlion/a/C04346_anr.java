/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03544_aQT;
import net.badlion.a.C04083_ait;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;

public class C04346_anr
implements C03544_aQT {
    @Override
    public double getPrice(String string) {
        C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(string);
        if (n07862_a == null) {
            return 0.0;
        }
        return n07862_a.lowestBin;
    }
}

