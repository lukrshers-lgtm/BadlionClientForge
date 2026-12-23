/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 */
package net.badlion.a;

import com.google.common.base.Supplier;
import net.badlion.a.C03206_aK;
import net.badlion.a.C03608_aV;
import net.badlion.a.C04643_atW;

class C03259_aL
implements Supplier<C04643_atW> {
    final /* synthetic */ C03206_aK eY;

    C03259_aL(C03206_aK c03206_aK) {
        this.eY = c03206_aK;
    }

    public C04643_atW dq() {
        return new C04643_atW(C03608_aV.class);
    }

    public /* synthetic */ Object get() {
        return this.dq();
    }
}

