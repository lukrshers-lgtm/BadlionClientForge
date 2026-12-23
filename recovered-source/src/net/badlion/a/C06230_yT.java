/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06227_yQ;

class C06230_yT
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06227_yQ UT;

    C06230_yT(C06227_yQ c06227_yQ) {
        this.UT = c06227_yQ;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            this.UT.zJ();
        }
        return true;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

