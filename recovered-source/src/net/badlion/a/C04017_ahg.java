/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04018_ahh;

public final class C04017_ahg
implements C04018_ahh {
    private boolean bfi;

    public static C04017_ahg aAU() {
        return new C04017_ahg();
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        c03993_ahI.aBf();
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        c03993_ahI.getPaths().remove(c03993_ahI.getPaths().size() - 1);
        this.bfi = false;
    }
}

