/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04018_ahh;

public final class C04022_ahl
implements C04018_ahh {
    private final int bfj;
    private volatile C03990_ahF bfn;
    private boolean bfi;

    public static C04022_ahl b(C03990_ahF c03990_ahF) {
        return new C04022_ahl(c03990_ahF.aAX().getPaths().indexOf(c03990_ahF));
    }

    C04022_ahl(int n) {
        this.bfj = n;
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        this.bfn = c03993_ahI.getPaths().remove(this.bfj);
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        c03993_ahI.getPaths().add(this.bfj, this.bfn);
        this.bfi = false;
    }
}

