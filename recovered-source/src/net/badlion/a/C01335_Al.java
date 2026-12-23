/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02423_VM;

class C01335_Al
implements Function<C02423_VM, String> {
    C01335_Al() {
    }

    public String c(C02423_VM c02423_VM) {
        return c02423_VM.getUsername();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.c((C02423_VM)object);
    }
}

