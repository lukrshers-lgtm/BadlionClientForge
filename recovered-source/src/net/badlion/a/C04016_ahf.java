/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Iterables
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04018_ahh;

public final class C04016_ahf
implements C04018_ahh {
    private final int bfj;
    private final long time;
    private int index;
    private boolean bfi;

    public static C04016_ahf d(C03990_ahF c03990_ahF, long l) {
        return new C04016_ahf(c03990_ahF.aAX().getPaths().indexOf(c03990_ahF), l);
    }

    C04016_ahf(int n, long l) {
        this.bfj = n;
        this.time = l;
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        C03990_ahF c03990_ahF = c03993_ahI.getPaths().get(this.bfj);
        C03989_ahE c03989_ahE = c03990_ahF.A(this.time);
        this.index = Iterables.indexOf(c03990_ahF.aAY(), (Predicate)Predicates.equalTo((Object)c03989_ahE));
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        C03990_ahF c03990_ahF = c03993_ahI.getPaths().get(this.bfj);
        c03990_ahF.a((C03989_ahE)Iterables.get(c03990_ahF.aAY(), (int)this.index), true);
        this.bfi = false;
    }
}

