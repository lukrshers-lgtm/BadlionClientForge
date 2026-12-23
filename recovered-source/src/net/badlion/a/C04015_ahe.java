/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C04018_ahh;
import net.badlion.a.C04036_ahz;

public final class C04015_ahe
implements C04018_ahh {
    private final C04036_ahz bfg;
    private final C03997_ahM bfh;
    private boolean bfi;

    public static C04015_ahe a(C04036_ahz c04036_ahz, C03997_ahM c03997_ahM) {
        return new C04015_ahe(c04036_ahz, c03997_ahM);
    }

    C04015_ahe(C04036_ahz c04036_ahz, C03997_ahM c03997_ahM) {
        this.bfg = c04036_ahz;
        this.bfh = c03997_ahM;
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        this.bfg.f(this.bfh);
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        this.bfg.g(this.bfh);
        this.bfi = false;
    }
}

