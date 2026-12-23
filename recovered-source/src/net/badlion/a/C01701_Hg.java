/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01883_LC;

class C01701_Hg
implements Function<String, String> {
    C01701_Hg() {
    }

    public String apply(String string) {
        return string.isEmpty() ? C01883_LC.b("Default", new Object[0]) : string;
    }
}

