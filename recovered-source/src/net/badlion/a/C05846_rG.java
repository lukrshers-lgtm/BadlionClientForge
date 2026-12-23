/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05184_eh;
import net.badlion.a.C05844_rE;

class C05846_rG
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05184_eh Mw;
    final /* synthetic */ C05844_rE Mv;

    C05846_rG(C05844_rE c05844_rE, C05184_eh c05184_eh) {
        this.Mv = c05844_rE;
        this.Mw = c05184_eh;
    }

    public Boolean d(Boolean bl) {
        this.Mw.jQ().setEnabled(bl);
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

