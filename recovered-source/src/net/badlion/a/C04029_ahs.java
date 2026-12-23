/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03989_ahE;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C04036_ahz;

public class C04029_ahs
implements C03992_ahH {
    private final C03989_ahE bfv;
    private final C03989_ahE bfw;
    private C04036_ahz bfg;

    @Override
    public C03989_ahE aBc() {
        return this.bfv;
    }

    @Override
    public C03989_ahE aBd() {
        return this.bfw;
    }

    @Override
    public C04036_ahz aBe() {
        return this.bfg;
    }

    public C04029_ahs(C03989_ahE c03989_ahE, C03989_ahE c03989_ahE2) {
        this.bfv = c03989_ahE;
        this.bfw = c03989_ahE2;
    }

    public C04029_ahs(C03989_ahE c03989_ahE, C03989_ahE c03989_ahE2, C04036_ahz c04036_ahz) {
        this(c03989_ahE, c03989_ahE2);
        this.b(c04036_ahz);
    }

    @Override
    public void b(C04036_ahz c04036_ahz) {
        if (this.bfg != null) {
            this.bfg.d(this);
        }
        this.bfg = c04036_ahz;
        if (this.bfg != null) {
            this.bfg.c(this);
        }
    }
}

