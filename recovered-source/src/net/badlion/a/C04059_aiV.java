/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02584_YO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C05223_fT;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04059_aiV
extends C04054_aiQ {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean anotherExampleSetting = new MutableBoolean(false);

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return null;
    }

    @C04045_aiH(aDR=C04045_aiH.N05172_a.LOW, aDS=true)
    private void c(C05223_fT c05223_fT) {
    }

    @Override
    public boolean isEnabled() {
        return this.anotherExampleSetting.isTrue() && super.isEnabled();
    }
}

