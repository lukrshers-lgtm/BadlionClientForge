/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04018_ahh;
import net.badlion.a.C04036_ahz;

public final class C04023_ahm
implements C04018_ahh {
    private final C03992_ahH bfo;
    private final C04036_ahz bfg;
    private C04036_ahz bfp;
    private boolean bfi;

    public static C04023_ahm b(C03992_ahH c03992_ahH, C04036_ahz c04036_ahz) {
        return new C04023_ahm(c03992_ahH, c04036_ahz);
    }

    C04023_ahm(C03992_ahH c03992_ahH, C04036_ahz c04036_ahz) {
        this.bfo = c03992_ahH;
        this.bfg = c04036_ahz;
    }

    @Override
    public void a(C03993_ahI c03993_ahI) {
        Preconditions.checkState((!this.bfi ? 1 : 0) != 0, (Object)"Already applied!");
        this.bfp = this.bfo.aBe();
        this.bfo.b(this.bfg);
        this.bfi = true;
    }

    @Override
    public void b(C03993_ahI c03993_ahI) {
        Preconditions.checkState((boolean)this.bfi, (Object)"Not yet applied!");
        this.bfo.b(this.bfp);
        this.bfi = false;
    }
}

