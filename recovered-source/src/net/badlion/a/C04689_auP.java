/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C04685_auL;
import net.badlion.a.C04696_auW;

class C04689_auP
implements Function<Boolean, Boolean> {
    final /* synthetic */ C04696_auW cig;
    final /* synthetic */ C04685_auL cih;

    C04689_auP(C04685_auL c04685_auL, C04696_auW c04696_auW) {
        this.cih = c04685_auL;
        this.cig = c04696_auW;
    }

    public Boolean d(Boolean bl) {
        this.cig.getGraphicModeSettings().jg().setEnabled(bl);
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

