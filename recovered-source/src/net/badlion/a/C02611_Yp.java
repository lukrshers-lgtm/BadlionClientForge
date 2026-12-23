/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 */
package net.badlion.a;

import com.google.common.base.Supplier;
import net.badlion.a.C02610_Yo;
import net.badlion.a.C02626_ZD;
import net.badlion.a.C04643_atW;

class C02611_Yp
implements Supplier<C04643_atW> {
    final /* synthetic */ C02610_Yo aRf;

    C02611_Yp(C02610_Yo c02610_Yo) {
        this.aRf = c02610_Yo;
    }

    public C04643_atW dq() {
        return new C04643_atW(C02626_ZD.class);
    }

    public /* synthetic */ Object get() {
        return this.dq();
    }
}

