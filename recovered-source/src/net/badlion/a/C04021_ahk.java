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
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04018_ahh;
import net.badlion.a.C04036_ahz;

public final class C04021_ahk
implements C04018_ahh {
    private final int bfj;
    private final int index;
    private volatile C03989_ahE bfl;
    private volatile C04036_ahz bfm;
    private boolean bfi;

    public static C04021_ahk c(C03990_ahF c03990_ahF, C03989_ahE c03989_ahE) {
        return new C04021_ahk(c03990_ahF.aAX().getPaths().indexOf(c03990_ahF), Iterables.indexOf(c03990_ahF.aAY(), (Predicate)Predicates.equalTo((Object)c03989_ahE)));
    }

    C04021_ahk(int n, int n2) {
        this.bfj = n;
        this.index = n2;
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        C03990_ahF c03990_ahF = c03993_ahI.getPaths().get(this.bfj);
        if (!c03990_ahF.aAZ().isEmpty()) {
            this.bfm = this.index == c03990_ahF.aAZ().size() ? ((C03992_ahH)Iterables.get(c03990_ahF.aAZ(), (int)(this.index - 1))).aBe() : ((C03992_ahH)Iterables.get(c03990_ahF.aAZ(), (int)this.index)).aBe();
        }
        this.bfl = (C03989_ahE)Iterables.get(c03990_ahF.aAY(), (int)this.index);
        c03990_ahF.a(this.bfl, true);
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        C03990_ahF c03990_ahF = c03993_ahI.getPaths().get(this.bfj);
        c03990_ahF.b(this.bfl);
        if (this.bfm != null) {
            if (this.index == c03990_ahF.aAZ().size()) {
                ((C03992_ahH)Iterables.get(c03990_ahF.aAZ(), (int)(this.index - 1))).b(this.bfm);
            } else {
                ((C03992_ahH)Iterables.get(c03990_ahF.aAZ(), (int)this.index)).b(this.bfm);
            }
        }
        this.bfi = false;
    }

    public int getIndex() {
        return this.index;
    }
}

