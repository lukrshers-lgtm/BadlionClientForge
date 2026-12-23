/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.base.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C01342_As
implements Function<Boolean, Boolean> {
    final /* synthetic */ MutableBoolean Yh;

    C01342_As(MutableBoolean mutableBoolean) {
        this.Yh = mutableBoolean;
    }

    public Boolean d(Boolean bl) {
        this.Yh.setValue(bl);
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

