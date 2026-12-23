/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02055_OP;

public class C02054_OO {
    private C02055_OP aEk = null;

    public void c(C02055_OP c02055_OP) {
        if (c02055_OP == null && this.aEk != null && this.aEk.getProgram() != -1) {
            this.aEk.disable();
        }
        this.aEk = c02055_OP;
        if (this.aEk != null && c02055_OP.getProgram() != -1) {
            this.aEk.enable();
        }
    }

    public void RE() {
        this.c(null);
    }
}

